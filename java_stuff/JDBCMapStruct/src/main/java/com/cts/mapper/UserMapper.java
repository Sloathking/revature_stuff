package com.cts.mapper;

import org.mapstruct.Mapper;

import com.cts.User;
import com.cts.UserDTO;

@Mapper
public interface UserMapper {
	
	UserDTO toDTO(User user);
	
	User toEntity(UserDTO udto);
}
