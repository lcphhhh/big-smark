package com.heima.infrastructure.persistent.repository;

import api.dto.LoginRequestDTO;
import api.dto.UserRegisterRequestDTO;
import com.heima.domain.user.model.entity.UserLoginEntry;
import com.heima.domain.user.repository.IUserrepository;
import com.heima.infrastructure.persistent.dao.UserDAO;
import com.heima.infrastructure.persistent.po.User;
import com.heima.types.common.Constants;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
@Component
public class UserpositoryImp implements IUserrepository {

    @Resource
    private UserDAO userDAO;

    /**
     * 用户登录校验
     * @param loginRequestDTO
     * @return
     */
    @Override
    public UserLoginEntry login(LoginRequestDTO loginRequestDTO) {
        User user= userDAO.queryUser(loginRequestDTO.getUsername());
        if(user==null){
            return UserLoginEntry.builder()
                    .loginStatus(false)
                    .Message(Constants.MessageConstant.ACCOUNT_NOT_FOUND)
                    .build();
        }
        //进行密码校验
        if(loginRequestDTO.getPassword().equals(user.getPassword())){
            return UserLoginEntry.builder()
                    .loginStatus(true)
                    .id(user.getUserid())
                    .userName(user.getUsername())
                    .name(user.getName())
                    .build();
        }
        return UserLoginEntry.builder()
                .loginStatus(false)
                .Message(Constants.MessageConstant.PASSWORD_ERROR)
                .build();
    }

    /**
     * 用户注册
     * @param userRegisterRequestDTO
     */
    @Override
    public void Adduser(UserRegisterRequestDTO userRegisterRequestDTO) {
        User user=User.builder()
                .username(userRegisterRequestDTO.getUsername())
                .password(userRegisterRequestDTO.getPassword())
                .sore(0)
                .UserRaffletimes(0)
                .build();
        userDAO.insert(user);
    }
}
