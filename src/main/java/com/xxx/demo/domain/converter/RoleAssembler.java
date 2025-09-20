package com.xxx.demo.domain.converter;

import com.xxx.demo.domain.entity.Role;
import com.xxx.demo.domain.vo.RoleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleAssembler {

    private final RoleConverter roleConverter;

    public List<RoleVO> assembleRoleVOs(List<Role> roles) {
        if (roles == null) {
            throw new IllegalArgumentException("roles is null");
        }

        return roles.stream().map(this::assembleRoleVO).toList();
    }

    public RoleVO assembleRoleVO(Role role) {
        if (role == null) {
            return null;
        }

        return roleConverter.convertToRoleVO(role);
    }

}
