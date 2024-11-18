package com.heima.trigger.http;

import api.dto.LoginRequestDTO;
import api.dto.LoginResponseDTO;
import api.dto.UserRegisterRequestDTO;
import com.heima.domain.user.model.aggregate.JwtUtil;
import com.heima.domain.user.model.entity.UserLoginEntry;
import com.heima.domain.user.repository.IUserrepository;
import com.heima.types.common.Constants;
import com.heima.types.model.Responce;
import com.heima.types.properties.JwtProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@CrossOrigin("${app.config.cross-origin}")
@RequestMapping("/api/${app.config.api-version}/user/")
public class UserService {
    @Resource
    private IUserrepository repository;
    @Resource
    private JwtProperties jwtProperties;

    @PostMapping("login")
    public Responce<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        UserLoginEntry userlogin= repository.login(loginRequestDTO);
        if(userlogin.getLoginStatus()==false){
            log.info("{}用户登录失败:{}",loginRequestDTO.getUsername(),userlogin.getMessage());
            return Responce.error(userlogin.getMessage());
        }
        log.info("{}用户登录成功",loginRequestDTO.getUsername());
        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.JWTKey.USER_ID,userlogin.getId());
        String token = JwtUtil.createJWT(jwtProperties.getUserSecretKey(), jwtProperties.getUserTtl(), claims);
        LoginResponseDTO loginResponseDTO = LoginResponseDTO.builder()
                .id(userlogin.getId())
                .name(userlogin.getName())
                .userName(userlogin.getUserName())
                .token(token)
                .build();
        return Responce.success(loginResponseDTO);
    }

    @PostMapping("register")
    public Responce addUser(@RequestBody UserRegisterRequestDTO userRegisterRequestDTO){
        repository.Adduser(userRegisterRequestDTO);
        log.info("{}用户注册成功",userRegisterRequestDTO.getUsername());
        return Responce.success();
    }
}
