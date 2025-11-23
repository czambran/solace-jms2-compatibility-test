package com.christianzambrano.solace_example;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ConfigurationProperties(prefix = "solace")
public class SolaceConfigProperties {
    private String hostUrl;
    private String vpnName;
    private String userName;
    private String password;
    private String reconnectionAttempts;
    private String connectionRetriesPerHost;
    private String topicName;

    public String getHostUrl() {
        return hostUrl;
    }

    public String getVpnName() {
        return vpnName;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getReconnectionAttempts() {
        return reconnectionAttempts;
    }

    public String getConnectionRetriesPerHost() {
        return connectionRetriesPerHost;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setHostUrl(String hostUrl) {
        this.hostUrl = hostUrl;
    }

    public void setVpnName(String vpnName) {
        this.vpnName = vpnName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setReconnectionAttempts(String reconnectionAttempts) {
        this.reconnectionAttempts = reconnectionAttempts;
    }

    public void setConnectionRetriesPerHost(String connectionRetriesPerHost) {
        this.connectionRetriesPerHost = connectionRetriesPerHost;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }
}