package com.huddleup.Service;

import com.huddleup.Model.User;

import java.util.UUID;

public interface UserService {

    User getById(UUID id);

    User getByEmail(String email);

}