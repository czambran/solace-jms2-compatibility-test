package com.christianzambrano.solace_example;

import jakarta.jms.*;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
class jmsPublisher {
    private static final Logger logger = LoggerFactory.getLogger(jmsPublisher.class);

    private ConnectionFactory connectionFactory;

    public jmsPublisher(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }
    final private String destinationName = "jms";

    public void publishMessageUsingJms1Api(String message) throws JMSException {
        try {
            Connection connection = this.connectionFactory.createConnection();
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Queue topic = session.createQueue(destinationName);
            MessageProducer producer = session.createProducer(topic);
            TextMessage textMessage = session.createTextMessage(message);
            producer.send(textMessage);
            logger.info("Sent message using JMS API v1.1: \"{}\" to destination: {}" , message, destinationName);
        } catch (final RuntimeException runtimeException) {
            logger.error("Error encountered while publishing event using JMS v1 API, exception :", runtimeException);
            throw runtimeException;
        }
    }

    public void publishMessageUsingJms2Api(String message) {
        try {
            JMSContext context = connectionFactory.createContext();
            Queue topic = context.createQueue(destinationName);
            JMSProducer producer = context.createProducer();
            TextMessage textMessage = context.createTextMessage(message);
            producer.send(topic, textMessage);
            logger.info("Sent message using JMS API v2.0: \"{}\" to destination: {}" , message, destinationName);
        } catch (final RuntimeException runtimeException) {
            logger.error("Error encountered while publishing event using JMS v2 API, exception :", runtimeException);
            throw runtimeException;
        }
    }
}
