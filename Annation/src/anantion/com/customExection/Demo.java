package anantion.com.customExection;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class Demo {
	@Retention(RetentionPolicy.RUNTIME)
	public @interface validate{
		String message();
	}

}
