package com.example.test.service;

import com.example.test.model.Order;
import com.example.test.model.User;

public interface IEmailService {

    public void sendSimpleMessage(
            String toEmail, String subject, String body
    );

    public void sendOrderConfirmEmail(
            User user, Order order
    );


}
