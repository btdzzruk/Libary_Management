package com.example.library.mail;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;

    public void sendOverdueEmail(String toEmail, String fullName, String bookName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("hantho1107@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Thông báo quá hạn trả sách !");
        message.setText(
                "Xin chào " + fullName + ",\n\n" +
                        "Bạn đã quá hạn trả sách: " + bookName + "\n" +
                        "Vui lòng trả sách sớm nhất !\n\n" +
                        "Thư viện sách !"
        );
        mailSender.send(message);
    }

    public void sendCustomEmail(String toEmail, String fullName, String content) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("hantho1107@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Thông báo mượn sách");

        message.setText(
                "Xin chào " + fullName + ",\n\n" +
                        content + "\n\n" +
                        "Vui lòng kiểm tra lại!\n" +
                        "Thư viện!"
        );

        mailSender.send(message);
    }
}
