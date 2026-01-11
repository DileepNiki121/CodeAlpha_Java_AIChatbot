package codealpha.com.model;

/*
 * Chatbot class
 * Uses NLPService to respond
 */

import codealpha.com.service.NLPService;

public class Chatbot {
	
	public String respond ( String input) {
		
		return NLPService.reply(input);
	}

}
