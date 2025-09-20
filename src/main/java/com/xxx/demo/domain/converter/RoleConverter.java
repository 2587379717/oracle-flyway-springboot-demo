package com.xxx.demo.domain.converter;

import com.xxx.demo.domain.entity.Role;
import com.xxx.demo.domain.vo.RoleVO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoleConverter {

    RoleVO convertToRoleVO(Role role);

}
