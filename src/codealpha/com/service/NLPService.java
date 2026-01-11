package codealpha.com.service;

/*
 * NLPService class
 * Simple keyword-based NLP logic
 */

public class NLPService {
	
	public static String reply(String msg) {
		
		msg = msg.toLowerCase();
		
		if(msg.contains("hi") || msg.contains("hello"))  
			  return " Hello ! how can I help yo ?";
		if(msg.contains("java"))
			return "Java is an object-oriented programming language.";
		
		if(msg.contains("internship"))
			return  "CodeAlpha provides Java internship programs.";
		
		if(msg.contains("bye"))
			return   "Goodbye! Have a great day.";
			
		return "Sorry, I didn't understand that.";
		 
		
	}

}
