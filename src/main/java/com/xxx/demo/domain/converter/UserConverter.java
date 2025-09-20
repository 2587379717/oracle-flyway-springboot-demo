package com.xxx.demo.domain.converter;

import com.xxx.demo.domain.entity.User;
import com.xxx.demo.domain.vo.UserVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface UserConverter {

    @Mapping(target = "roles", ignore = true)
    UserVO convertToUserVO(User user);

}
