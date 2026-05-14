package com.Redis.Implement.Model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;





@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserModel implements Serializable {
    private String userId;
    private String name;
    private String email;
    private String phone;
}
