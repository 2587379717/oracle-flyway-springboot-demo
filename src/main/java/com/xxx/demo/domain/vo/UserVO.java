package com.xxx.demo.domain.vo;

import lombok.Data;

import java.util.List;

@Data
public class UserVO {

    private String id;

    private String username;

    private List<RoleVO> roles;

}
