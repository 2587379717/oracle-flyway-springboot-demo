package com.xxx.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxx.demo.domain.converter.RoleAssembler;
import com.xxx.demo.domain.converter.UserAssembler;
import com.xxx.demo.domain.entity.User;
import com.xxx.demo.domain.entity.UserRole;
import com.xxx.demo.domain.vo.RoleVO;
import com.xxx.demo.domain.vo.UserVO;
import com.xxx.demo.service.RoleService;
import com.xxx.demo.service.UserRoleService;
import com.xxx.demo.service.UserService;
import com.xxx.demo.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    private final UserMapper userMapper;

    private final UserRoleService userRoleService;

    private final RoleService roleService;

    private final UserAssembler userAssembler;

    private final RoleAssembler roleAssembler;

    @Override
    public UserVO findUserDetailById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id is null");
        }

        User user = userMapper.selectById(id);
        List<UserRole> userRoles = userRoleService.listUserRoleByUserId(id);
        List<Long> roleIds = userRoles.stream().map(UserRole::getRoleId).toList();
        List<RoleVO> roleVOs = roleIds.isEmpty()
                ? List.of()
                : roleAssembler.assembleRoleVOs(roleService.listByIds(roleIds));

        return userAssembler.assembleUserVO(user, roleVOs);
    }

}
