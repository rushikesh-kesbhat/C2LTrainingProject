package com.c2lbiz.dataobjects;

public class NoSuchRecordFoundException extends Exception {
	private static final long serialVersionUID = 1L; // Ensures serialization compatibility

    public NoSuchRecordFoundException() {
        super("No record found for the given agent sequence."+ " PLEASE TRY AGAIN!");
    }

    public NoSuchRecordFoundException(String message) {
        super(message);
    }

}
