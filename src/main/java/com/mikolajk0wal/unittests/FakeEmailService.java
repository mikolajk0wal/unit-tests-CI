package com.mikolajk0wal.unittests;

import org.springframework.stereotype.Component;

@Component
class FakeEmailService implements EmailService {
    @Override
    public void sendEmail(String address, String message) {
        System.out.println("sending email");
    }
}
