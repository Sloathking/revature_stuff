package com.cts;

import org.mapstruct.factory.Mappers;

import com.cts.mapper.UserMapper;

public class UseMapStruct {

	public static void main(String[] args) {
		User user = new User(1, "Joseph", "Joestar", "jj@email.com");
		UserMapper mapper = Mappers.getMapper(UserMapper.class);
		
		UserDTO udto = mapper.toDTO(user);
		System.out.println(udto);
		
		User remapped = mapper.toEntity(udto);
		System.out.println(remapped);
		
	}
}
