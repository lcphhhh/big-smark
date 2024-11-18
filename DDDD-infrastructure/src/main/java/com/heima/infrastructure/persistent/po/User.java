package com.heima.infrastructure.persistent.po;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class User {
    private Long userid;
    private String username;
    private String password;
    private Integer UserRaffletimes;
    private Integer sore;
    private String name;

}
