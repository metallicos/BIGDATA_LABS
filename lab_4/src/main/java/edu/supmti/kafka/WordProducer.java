package edu.supmti.kafka;

import org.apache.kafka.clients.producer.*;
import java.util.Properties;
import java.util.Scanner;

public class WordProducer {
    public static void main(String[] args) {
        Properties props = new Properties();
        // Connecting to our multi-broker Kafka cluster
        props.put("bootstrap.servers", "localhost:9092,localhost:9093,localhost:9094");
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

        Producer<String, String> producer = new KafkaProducer<>(props);
        Scanner scanner = new Scanner(System.in);
        String topic = "WordCount-Topic";

        System.out.println("Type words (type 'exit' to quit):");
        while (true) {
            String line = scanner.nextLine();
            if ("exit".equalsIgnoreCase(line)) break;
            
            // Send each word as its own message
            for (String word : line.split("\\s+")) {
                producer.send(new ProducerRecord<>(topic, word, word));
            }
        }
        producer.close();
        scanner.close();
    }
}