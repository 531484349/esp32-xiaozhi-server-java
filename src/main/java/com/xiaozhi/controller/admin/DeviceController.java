package com.xiaozhi.controller.admin;

import com.github.pagehelper.PageInfo;
import com.xiaozhi.common.web.PageFilter;
import com.xiaozhi.common.web.ResultMessage;
import com.xiaozhi.client.connection.common.ChatSession;
import com.xiaozhi.client.connection.common.SessionManager;
import com.xiaozhi.entity.SysDevice;
import com.xiaozhi.service.SysDeviceService;
import com.xiaozhi.utils.CmsUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 设备管理
 * 
 * @author Oscar
 * 
 */

@RestController
@RequestMapping("/api/device")
@Tag(name = "设备管理", description = "设备相关操作")
public class DeviceController extends BaseController {

    @Resource
    private SysDeviceService deviceService;

    @Resource
    private SessionManager sessionManager;

    @Value("${xiaozhi.communication.protocol:both}")
    private String communicationProtocol;

    /**
     * 设备查询
     * 
     * @param device
     * @return deviceList
     */
    @GetMapping("/query")
    @ResponseBody
    @Operation(summary = "根据条件查询设备", description = "返回设备信息列表")
    public ResultMessage query(SysDevice device, HttpServletRequest request) {
        try {
            PageFilter pageFilter = initPageFilter(request);
            device.setUserId(CmsUtils.getUserId());
            List<SysDevice> deviceList = deviceService.query(device, pageFilter);
            ResultMessage result = ResultMessage.success();
            result.put("data", new PageInfo<>(deviceList));
            return result;
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ResultMessage.error();
        }
    }

    /**
     * 添加设备
     * 
     * @param code
     */
    @PostMapping("/add")
    @ResponseBody
    @Operation(summary = "添加设备", description = "返回添加结果")
    public ResultMessage add(@Parameter(description = "设备验证码") String code) {
        try {
            SysDevice device = new SysDevice();
            device.setCode(code);
            SysDevice query = deviceService.queryVerifyCode(device);
            if (query == null) {
                return ResultMessage.error("无效验证码");
            }

            device.setUserId(CmsUtils.getUserId());
            device.setDeviceName(query.getType()!= null && !query.getType().isEmpty() ? query.getType() : "小智");
            device.setType(query.getType());
            device.setDeviceId(query.getDeviceId());
            int row = deviceService.add(device);
            if (row > 0) {
                String deviceId = device.getDeviceId();
                ChatSession session = sessionManager.getSessionByDeviceId(deviceId);
                if (session != null) {
                    sessionManager.closeSession(session);
                }

                return ResultMessage.success();
            } else {
                return ResultMessage.error();
            }
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            if (e.getMessage() != null && e.getMessage().contains("没有配置角色")) {
                return ResultMessage.error(e.getMessage());
            }
            return ResultMessage.error();
        }
    }

    /**
     * 设备信息更新
     * 
     * @param device
     * @return
     */
    @PostMapping("/update")
    @ResponseBody
    @Operation(summary = "更新设备信息", description = "返回更新结果")
    public ResultMessage update(SysDevice device) {
        try {
            device.setUserId(CmsUtils.getUserId());
            deviceService.update(device);
            return ResultMessage.success();
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ResultMessage.error();
        }
    }

    /**
     * 删除设备
     * 
     * @param device
     * @return
     */
    @PostMapping("/delete")
    @ResponseBody
    @Operation(summary = "删除设备", description = "返回删除结果")
    public ResultMessage delete(SysDevice device) {
        try {
            device.setUserId(CmsUtils.getUserId());
            // 删除设备
            int rows = deviceService.delete(device);

            if (rows > 0) {
                // 如果设备有会话，清除会话
                String deviceId = device.getDeviceId();
                ChatSession session = sessionManager.getSessionByDeviceId(deviceId);
                if (session != null) {
                    sessionManager.closeSession(session);
                }
                return ResultMessage.success("删除成功");
            } else {
                return ResultMessage.error("删除失败");
            }
        } catch (Exception e) {
            logger.error("删除设备时发生错误", e);
            return ResultMessage.error("删除设备时发生错误");
        }
    }

}