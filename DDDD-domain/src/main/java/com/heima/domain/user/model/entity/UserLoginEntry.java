package com.heima.domain.user.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginEntry {
    private Long id;

    private String userName;

    private String name;
    //用户是否登录成功
    private Boolean loginStatus;
    //如果失败，返回错误信息
    private String Message;

}
