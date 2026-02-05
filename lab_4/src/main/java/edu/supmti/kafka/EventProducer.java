package edu.supmti.kafka;

import java.util.Properties;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

public class EventProducer {
    public static void main(String[] args) throws Exception{

        // Check that the topic is provided as an argument
        if(args.length == 0){
            System.out.println("Please enter the topic name");
            return;
        }

        String topicName = args[0].toString(); // Read the topic name provided as parameter
        Properties props = new Properties(); // Access the producer configurations

        props.put("bootstrap.servers", "localhost:9092"); // Specify the Kafka server
        // Define acknowledgment for producer requests
        props.put("acks", "all");
        // If the request fails, the producer can retry automatically
        props.put("retries", 0);
        // Specify the buffer size in the config
        props.put("batch.size", 16384);
        // Control the total memory space available to the producer for buffering
        props.put("buffer.memory", 33554432);
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");

        props.put("value.serializer","org.apache.kafka.common.serialization.StringSerializer");
        Producer<String, String> producer = new KafkaProducer<String,String>(props);
        for(int i = 0; i < 10; i++) {
            producer.send(new ProducerRecord<String, String>(topicName,
                    Integer.toString(i), Integer.toString(i)));
            System.out.println("Message sent successfully");
        }
        producer.close();
    }
}