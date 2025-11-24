# Spring Boot project that shows Solace's incomplete implementation of JMS 2.0


This project uses Jakarta Messaging 3.0 which is API-equivalent to JMS 2.0

To prove that the code leverages the correct JMS/Jakarta Messaging APIs, 
it exercises the same functions using both the Solace Connection Factory 
and ActiveMQ Artemis Connection Factory.

There are also tests to use the Qpid JMS library that has better support for
JMS 2.0 to publish messages to Solace leveraging the AMQP wire protocol

## Prerequisites:
1. Solace broker running on the default ports
   1. To run a Solace broker running in a container do the following:
      1. Execute `git clone https://github.com/SolaceLabs/solace-single-docker-compose.git`
      2. Execute `docker compose -f solace-single-docker-compose/template/PubSubStandard_singleNode.yml up -d`
      3. Open the Solace Web UI by navigating to `http://localhost:8080/#/login` and use "admin" for both the username and password
      4. Create a Queue with the name "jms"
2. ActiveMQ Artemis running on the default ports
   1. To run an ActiveMQ Artemis broker in a container do the following:
      2. Execute `docker run --detach --name  activemq -p 61616:61616 -p 8161:8161 --rm apache/activemq-artemis:latest-alpine`

## How to Run:
* Clone the repo and `cd` into the projct folder
* Execute `mvn clean test`