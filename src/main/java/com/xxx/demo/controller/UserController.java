package com.xxx.demo.controller;

import com.xxx.demo.domain.vo.UserVO;
import com.xxx.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/{id}")
    public UserVO findUserDetailById(@PathVariable Long id) {
        return userService.findUserDetailById(id);
    }

}
