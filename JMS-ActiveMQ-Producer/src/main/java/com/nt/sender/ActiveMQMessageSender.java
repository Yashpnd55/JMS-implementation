package com.nt.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.nt.model.ActorInfo;

@Component
public class ActiveMQMessageSender 
//implements CommandLineRunner 
{
	
	@Autowired
	private JmsTemplate template;

//	@Override
//	public void run(String... args) throws Exception {
//		this.template.send("testmq1", ses -> ses.createTextMessage("From sender at"+new Date()));
//		System.out.println("Message Sent!!");
//	}
	
//	@Scheduled(cron="*/10 * * * * *")
//	public void sendMessage() throws Exception {
//		this.template.send("testmq1", ses -> ses.createTextMessage("From sender at "+new Date()));
//		System.out.println("Message Sent!!");
//	}
	
	@Scheduled(cron="*/10 * * * * *")
	public void sendMessage() throws Exception {
		this.template.convertAndSend("ObjectTest1", new ActorInfo(1, "RDJ", "New York", 987541648.0));
		System.out.println("Message Sent!!");
	}

}
