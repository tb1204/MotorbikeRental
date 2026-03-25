package com.example.motorbikerentalapp;

import com.rabbitmq.client.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import org.json.JSONObject;

import java.util.Properties;
import com.rabbitmq.client.DeliverCallback;

public class EmailConsumer {
    private static final String QUEUE_NAME = "email_queue";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println("Đang đợi message ...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println("Nhận message: " + message);

            JSONObject json = new JSONObject(message);
            String to = json.getString("email");
            String subject = "Thông báo thuê xe thành công";
            String content = String.format("""
                    Chào %s,
                            
                    Bạn đã thuê xe thành công!
                    Mã phiếu: %s
                    Mã xe: %s
                    Ngày nhận: %s
                    Ngày trả: %s
                    Giá thuê: %s VND
                    Tiền cọc: %s VND

                    Cảm ơn bạn đã sử dụng dịch vụ!
                    """,
                    json.optString("fullname", "khách hàng"),
                    json.getString("receipt_id"),
                    json.getString("vehicle_id"),
                    json.getString("receive_date"),
                    json.getString("return_date"),
                    json.getString("rental_price"),
                    json.getString("prepayment")
            );

            sendEmail(to, subject, content);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }

    public static void sendEmail(String toEmail, String subject, String content) {
        final String username = "bangb2204922@student.ctu.edu.vn";
        //final String password = "ebernvcdimjxmrpz";
        final String password = "wyzs fxvs blyy mfym";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setText(content);

            Transport.send(message);
            System.out.println("Email đã gửi tới " + toEmail);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
