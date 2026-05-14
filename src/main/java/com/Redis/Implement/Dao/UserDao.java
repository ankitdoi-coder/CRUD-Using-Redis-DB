package com.Redis.Implement.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.Redis.Implement.Model.UserModel;
import java.util.Map;

@Repository
public class UserDao {
    
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    private static final String KEY="USER";

    //save User
    public UserModel save(UserModel user){
        redisTemplate.opsForHash().put(KEY,user.getUserId(),user);
        return user;
    }

    //getById
    public UserModel findById(String userId){
        return (UserModel) redisTemplate.opsForHash().get(KEY, userId);
        
    }

    //GetAll
    public Map<Object,Object>  findAll(){
        return redisTemplate.opsForHash().entries(KEY);
    }

    //Delete
    public void delete(String userId){
        redisTemplate.opsForHash().delete(KEY,userId);
    }

    //update
    public void update(UserModel user){
        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
    }
}
