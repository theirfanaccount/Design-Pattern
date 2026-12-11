package com.irfan.model.exception;

// A database rule rejected the data (for example a foreign key to a row that doesn't exist,
// or deleting a row that other rows still depend on).
public class ConstraintException extends DAOException {

    private static final long serialVersionUID = 1L;

    public ConstraintException(String message, Throwable cause) {
        super(message, cause);
    }
}
