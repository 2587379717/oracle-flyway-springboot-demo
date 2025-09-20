package com.xxx.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxx.demo.domain.entity.UserRole;
import com.xxx.demo.service.UserRoleService;
import com.xxx.demo.mapper.UserRoleMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole>
        implements UserRoleService {

    @Override
    public List<UserRole> listUserRoleByUserId(Long userId) {
        if (userId == null) {
            return List.of();
        }

        return this.baseMapper.selectList(
                new LambdaQueryWrapper<UserRole>()
                        .eq(UserRole::getUserId, userId)
        );
    }

}
