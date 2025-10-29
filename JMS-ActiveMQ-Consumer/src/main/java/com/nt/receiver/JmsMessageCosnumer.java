package com.nt.receiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.nt.model.ActorInfo;

@Component
public class JmsMessageCosnumer {
	
//	@JmsListener(destination = "testmq1")
//	public void readMessage(String text) {
//		System.out.println("Received message:: " + text);
//	}
	
	@JmsListener(destination = "ObjectTest1")
	public void readMessage(ActorInfo actorInfo) {
		System.out.println("Received Object:: " + actorInfo.toString());
	}

}
