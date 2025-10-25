// ============================================
// 1. UserService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.UserDto;
import com.polstat.himadastis.dto.ChangePasswordDto;

public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
    UserDto updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
    boolean changePassword(Long userId, ChangePasswordDto changePasswordDto);
}