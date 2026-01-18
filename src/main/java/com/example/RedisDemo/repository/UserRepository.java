package com.example.RedisDemo.repository;

import com.example.RedisDemo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserRepository {
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    private static final String KEY = "USER";

    public User saveUser(User user){
        // saving in redis in form of hash
        redisTemplate.opsForHash().put(KEY,user.getUserId(),user);
        return user;
    }

    public User getUser(String userId){
        return (User)redisTemplate.opsForHash().get(KEY,userId);
    }

    public Map<Object,Object> findAll(){
        return redisTemplate.opsForHash().entries(KEY);
    }

    public void delete(String userId){
        redisTemplate.opsForHash().delete(KEY,userId);
    }




}
