package com.course.enrollerment.system.exception;

public class RecordNotPresentException extends RuntimeException
{
	@Override
	public String getMessage()
	{
		return "RecordNotPresentException";
	}
}
