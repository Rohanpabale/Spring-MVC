package com.controller;

public class AgeInvalidException extends RuntimeException {
	public AgeInvalidException(String msg) {
		super(msg);
	}
}
