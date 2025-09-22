package com.c2lbiz.dataobjects;

public class FutureDateException extends Exception {
	private static final long serialVersionUID = 1L;

	public FutureDateException() {
		super(
				"You have entered a date into the future! Please enter a proper date.");
	}
}
