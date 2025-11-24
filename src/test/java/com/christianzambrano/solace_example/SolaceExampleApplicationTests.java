package com.christianzambrano.solace_example;

import com.solacesystems.jms.SolConnectionFactory;
import com.solacesystems.jms.SolJmsUtility;
import org.apache.activemq.artemis.jms.client.ActiveMQConnectionFactory;
import org.apache.qpid.jms.JmsConnectionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class SolaceExampleApplicationTests {

    @Autowired
    SolaceConfigProperties solaceConfigProperties;

    @Autowired
    ActiveMQConfigProperties activeMQConfigProperties;

    @Autowired
    AmqpConfigProperties amqpConfigProperties;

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
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(activeMQConfigProperties.getHostUrl(), activeMQConfigProperties.getUserName(), activeMQConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms1Api("Message using JMS API v1.1");
    }

    @Test
    void sendMessageToActiveMqUsingJms2Api() {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(activeMQConfigProperties.getHostUrl(), activeMQConfigProperties.getUserName(), activeMQConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms2Api("Message using JMS API v2");
    }

    @Test
    void sendAsyncMessageToActiveMqUsingJms2Api() throws Exception {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(activeMQConfigProperties.getHostUrl(), activeMQConfigProperties.getUserName(), activeMQConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(connectionFactory);
        jmsPublisher.publishMessageUsingJms2AsyncProducer("ActiveMQ: Async Message using JMS API v2");
    }

    @Test
    void sendMessageToSolaceUsingJms1ApiQpid() throws Exception {
        JmsConnectionFactory qpidJmsConnectionFactory = new JmsConnectionFactory();
        qpidJmsConnectionFactory.setRemoteURI(amqpConfigProperties.getHostUrl());
        qpidJmsConnectionFactory.setUsername(amqpConfigProperties.getUserName());
        qpidJmsConnectionFactory.setPassword(amqpConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(qpidJmsConnectionFactory);
        jmsPublisher.publishMessageUsingJms1Api("Message using Qpid JMS API v1.1 over AMQP");
    }

    @Test
    void sendMessageToSolaceUsingJms2ApiQpid() {
        JmsConnectionFactory qpidJmsConnectionFactory = new JmsConnectionFactory();
        qpidJmsConnectionFactory.setRemoteURI(amqpConfigProperties.getHostUrl());
        qpidJmsConnectionFactory.setUsername(amqpConfigProperties.getUserName());
        qpidJmsConnectionFactory.setPassword(amqpConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(qpidJmsConnectionFactory);
        jmsPublisher.publishMessageUsingJms2Api("Message using Qpid JMS API v2 over AMQP");
    }

    @Test
    void sendAsyncMessageToSolaceUsingJms2ApiQpid() throws Exception {
        JmsConnectionFactory qpidJmsConnectionFactory = new JmsConnectionFactory();
        qpidJmsConnectionFactory.setRemoteURI(amqpConfigProperties.getHostUrl());
        qpidJmsConnectionFactory.setUsername(amqpConfigProperties.getUserName());
        qpidJmsConnectionFactory.setPassword(amqpConfigProperties.getPassword());
        jmsPublisher jmsPublisher = new jmsPublisher(qpidJmsConnectionFactory);
        jmsPublisher.publishMessageUsingJms2AsyncProducer("Solace: Async Message using Qpid JMS API v2 over AMQP");
    }





}
