package com.Optional;

import java.util.Optional;

public class UseOptional {

	public static void main(String[] args) {
		Optional<String> name = Optional.of("Steve");
		System.out.println(name);
		System.out.println(name.get());
		System.out.println(name.isPresent());
		
		Optional<String> empty = Optional.empty();
		System.out.println(empty.isPresent());
		System.out.println(empty.isEmpty());
		
		String city = null;
		Optional<String> cityOptional = Optional.ofNullable(city);
		System.out.println(cityOptional);
//		System.out.println(cityOptional.get());
		System.out.println(cityOptional.orElse("City N/A"));
	}
	
}
