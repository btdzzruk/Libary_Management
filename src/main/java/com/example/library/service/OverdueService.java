package com.example.library.service;

public interface OverdueService {

    void sendAllOverdue();

    void sendOverdueByCccd(String cccd);
}
