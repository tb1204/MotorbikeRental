package com.example.motorbikerentalapp;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class EmailMessageProducer {
    private final static String QUEUE_NAME = "email_queue";

    public static void sendEmailMessage(String jsonMessage) {
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setHost("localhost");
            try (Connection connection = factory.newConnection();
                 Channel channel = connection.createChannel()) {

                channel.queueDeclare(QUEUE_NAME, false, false, false, null);
                channel.basicPublish("", QUEUE_NAME, null, jsonMessage.getBytes("UTF-8"));
                System.out.println("Gửi message đến queue thành công!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
