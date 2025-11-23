package com.christianzambrano.solace_example;

import com.solacesystems.jms.SolConnectionFactory;
import com.solacesystems.jms.SolJmsUtility;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.fail;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class SolaceExampleApplicationTests {

    @Autowired
    SolaceConfigProperties solaceConfigProperties;

    @Autowired
    ActiveMQConfigProperties activeMQConfigProperties;

	@Test
	void sendMessageToSolaceUsingJms1Api() throws Exception {
        SolConnectionFactory connectionFactory = SolJmsUtility.createConnectionFactory();
        connectionFactory.setHost(solaceConfigProperties.getHostUrl());
        connectionFactory.setUsername(solaceConfigProperties.getUserName());
        connectionFactory.setPassword(solaceConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms1Api("Message using JMS API v1.1");
	}

    @Test
    void sendMessageToSolaceUsingJms2Api() throws Exception {
        SolConnectionFactory connectionFactory = SolJmsUtility.createConnectionFactory();
        connectionFactory.setHost(solaceConfigProperties.getHostUrl());
        connectionFactory.setUsername(solaceConfigProperties.getUserName());
        connectionFactory.setPassword(solaceConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms2Api("Message using JMS API v2");
    }

    @Test
    void sendMessageToActiveMqUsingJms1Api() throws Exception {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(activeMQConfigProperties.getUserName(), activeMQConfigProperties.getPassword(), activeMQConfigProperties.getHostUrl());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms1Api("Message using JMS API v1.1");
    }

    @Test
    void sendMessageToActiveMqUsingJms2Api() throws Exception {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(activeMQConfigProperties.getUserName(), activeMQConfigProperties.getPassword(), activeMQConfigProperties.getHostUrl());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms2Api("Message using JMS API v2");
    }





}
