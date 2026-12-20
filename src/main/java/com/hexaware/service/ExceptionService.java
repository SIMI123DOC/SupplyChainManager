package com.hexaware.service;

import com.hexaware.model.ExceptionCase;
import java.sql.SQLException;
import java.util.List;

public interface ExceptionService {
    void addException(ExceptionCase exceptionCase) throws SQLException;
    void resolveException(int exceptionId) throws SQLException;
    List<ExceptionCase> getAllExceptions() throws SQLException;
    void checkDelayedShipments() throws SQLException;
}