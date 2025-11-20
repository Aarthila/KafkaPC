package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ProducerConfiguration {
	@Autowired
	KafkaTemplate<String,String> kt;
	
	@Value("search")
	private String topic;
	
	public void sendMsg(String msg)
	{
		kt.send(topic,msg);
	}

}
