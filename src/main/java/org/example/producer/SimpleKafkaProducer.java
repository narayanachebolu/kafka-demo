package org.example.producer;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class SimpleKafkaProducer {
    public static void main(String[] args) {
        String bootStrapServers = "localhost:9092";
        String topic = "demo-topic";

        // producer config
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootStrapServers);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        // create producer
        KafkaProducer<String, String> kafkaProducer = new KafkaProducer<>(props);

        // create and send a message
        ProducerRecord<String, String> producerRecord = new ProducerRecord<>(topic, "key1", "Hello kafka from java..!");

        kafkaProducer.send(producerRecord, (metadata, exception) -> {
            if (exception == null) {
                System.out.println("Sent message to topic: " + metadata.topic() + ", offset: " + metadata.offset());
            } else {
                exception.printStackTrace();
            }
        });

        // flush and close
        kafkaProducer.flush();
        kafkaProducer.close();
    }
}
