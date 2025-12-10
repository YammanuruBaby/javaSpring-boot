package anantion.com.customExection;

import anantion.com.customExection.Demo.validate;

@validate(message="this method is used for validation purposes")
public class sampling {
	int age;
	void validateAge(int age) {
		System.out.println("Age is "+age);
	}

}
