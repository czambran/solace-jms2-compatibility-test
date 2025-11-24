package com.christianzambrano.solace_example;

import jakarta.jms.CompletionListener;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;

public class SampleCompletionListener implements CompletionListener {

    private static final Logger logger = LoggerFactory.getLogger(SampleCompletionListener.class);
    private final CountDownLatch latch;

    public SampleCompletionListener(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void onCompletion(Message message) {
        try {
            logger.info("✅ Successfully sent message with ID: {}", message.getJMSMessageID());
        } catch (JMSException e) {
            logger.error("Error getting message ID from completed message", e);
        } finally {
            latch.countDown();
        }
    }

    @Override
    public void onException(Message message, Exception exception) {
        // The exception is the root cause of the failure.
        // The message object may be null if the provider was unable to create a message.
        logger.error("❌ Asynchronous send failed", exception);
        latch.countDown();
    }
}