package com.simplekafka.broker;

/**
 * Holds information about a Broker in the SimpleKafka cluster
 */
public class BrokerInfo {
    /*
    Store the three pieces of information about a broker
    - id \ a unique number to identify the broker
    - host \ the machine address it runs on
    - port \ the door it listens on
     */
    /*
    "private final" means they cant be changed after the object has been created
     */
    private final int id;
    private final String host;
    private final int port;

    /*
    Constructor
     */
    public BrokerInfo(int id, String host, int port) {
        this.id = id;
        this.host = host;
        this.port = port;
    }

    /*
    Getters
     */
    public int getId() {
        return id;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    /*
    toString() - Controls how the object print
     */
    @Override
    public String toString() {
        return "BrokerInfo{id=" + id + ", host='" + host + "', port = " + port + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj ==  null || getClass() != obj.getClass()) return false;

        BrokerInfo other = (BrokerInfo) obj;
        return id == other.id;

    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

}
