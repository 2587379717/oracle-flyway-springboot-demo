package com.xxx.demo.domain.converter;

import com.xxx.demo.domain.entity.User;
import com.xxx.demo.domain.vo.RoleVO;
import com.xxx.demo.domain.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserAssembler {

    private final UserConverter userConverter;

    public UserVO assembleUserVO(User user, List<RoleVO> roleVOs) {
        if (user == null) {
            return null;
        }

        UserVO userVO = userConverter.convertToUserVO(user);
        userVO.setRoles(roleVOs == null ? List.of() : roleVOs);

        return userVO;
    }

}
