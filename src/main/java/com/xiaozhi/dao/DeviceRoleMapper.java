package com.xiaozhi.dao;

import java.util.List;

import com.xiaozhi.entity.SysDeviceRole;

/**
 * 角色管理 数据层
 * 
 * @author Oscar
 * 
 */
public interface DeviceRoleMapper {
  List<SysDeviceRole> query(SysDeviceRole role);

  int update(SysDeviceRole role);

  int resetDefault(SysDeviceRole role);

  int add(SysDeviceRole role);

  SysDeviceRole selectRoleById(Integer roleId);
}