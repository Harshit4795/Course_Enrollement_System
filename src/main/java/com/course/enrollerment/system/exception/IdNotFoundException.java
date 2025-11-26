package com.course.enrollerment.system.exception;

public class IdNotFoundException extends RuntimeException
{
	
	
	 @Override
    public String getMessage() {
        return "IdNotFoundException";  
    }
}
