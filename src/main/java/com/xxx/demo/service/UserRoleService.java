package com.xxx.demo.service;

import com.xxx.demo.domain.entity.UserRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface UserRoleService extends IService<UserRole> {

    List<UserRole> listUserRoleByUserId(Long userId);

}
