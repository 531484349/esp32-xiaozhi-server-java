package com.xiaozhi.service;

import com.xiaozhi.common.web.PageFilter;
import com.xiaozhi.entity.SysDeviceRole;

import java.util.List;

/**
 * 角色查询/更新
 * 
 * @author Oscar
 * 
 */
public interface SysDeviceRoleService {

  /**
   * 添加角色
   * 
   * @param role
   * @return
   */
  int add(SysDeviceRole role);

  /**
   * 查询角色信息
   * 指定分页信息
   * @param role
   * @param pageFilter
   * @return
   */
  List<SysDeviceRole> query(SysDeviceRole role, PageFilter pageFilter);

  /**
   * 更新角色信息
   * 
   * @param role
   * @return
   */
  int update(SysDeviceRole role);

  SysDeviceRole selectRoleById(Integer roleId);

}