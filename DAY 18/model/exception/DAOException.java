package com.irfan.model.exception;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

// Our own exception. DAO methods throw this instead of SQLException,
// so the rest of the program never needs to know that JDBC is used underneath.
public class DAOException extends Exception {

    private static final long serialVersionUID = 1L;

    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }

    // Used inside the DAO implementations: turns a SQLException into one of our exceptions
    public static DAOException from(String message, SQLException e) {
        if (e instanceof SQLIntegrityConstraintViolationException) {
            return new ConstraintException(message, e);
        }
        return new DAOException(message, e);
    }
}
