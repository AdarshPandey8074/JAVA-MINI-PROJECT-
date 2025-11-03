package com.sms.service;

public interface FeeService {
    void payFee(int studentId, double amount);
    void refundFee(int studentId, double amount);
}
