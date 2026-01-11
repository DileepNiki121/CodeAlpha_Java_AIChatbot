package codealpha.com.app;

import java.util.Scanner;


/*
 * Main application class
 * AI Chatbot
 */

import codealpha.com.model.Chatbot;

public class ChatbotApp {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Chatbot bot = new Chatbot();

		System.out.println("🤖 CodeAlpha AI Chatbot");
		System.out.println("Type 'bye' to exit");

		while (true) {

			System.out.println("\nYou :");
			String input = sc.nextLine();

			String response = bot.respond(input);
			 System.out.println("Bot: " + response);

			if (input.equalsIgnoreCase("bye"))
				break;

		}

		sc.close();
	}

}
