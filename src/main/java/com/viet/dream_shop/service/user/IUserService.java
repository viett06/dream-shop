package com.viet.dream_shop.service.user;

import com.viet.dream_shop.dto.UserDto;
import com.viet.dream_shop.model.User;
import com.viet.dream_shop.request.CreateUserRequest;
import com.viet.dream_shop.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);
}