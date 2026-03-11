package com.huddleup.Service;

import com.huddleup.Model.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
    List<User> findAllUsers();
}