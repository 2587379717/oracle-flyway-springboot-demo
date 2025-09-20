package com.xxx.demo.service;

import com.xxx.demo.domain.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxx.demo.domain.vo.UserVO;

public interface UserService extends IService<User> {

    UserVO findUserDetailById(Long id);

}
