package com.ollama.webapplication.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ollama.webapplication.repo.ChatMessageRepo;
import com.ollama.webapplication.service.OllamaChatService;

import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class OllamaChatController {

	@Autowired
	private OllamaChatService chatService;

	@Autowired
	private ChatMessageRepo repo;

	// Show chatbot page
	@GetMapping("/chatbot")
	public String chatbotPage(Model model, HttpSession session, ServletResponse response) {

		if (session.getAttribute("user") == null) {
			return "redirect:/login";
		}

		model.addAttribute("chatHistory", repo.findAll());
		return "chatbot";
	}

	// Send message
	@PostMapping("/sendMessage")
	public String sendMessage(@RequestParam String message) {
		chatService.chat(message);
		return "redirect:/chatbot";
	}

	// Clear history
	@GetMapping("/clearHistory")
	public String clearHistory(HttpSession session) {

		if (session.getAttribute("user") == null) {
			return "redirect:/login";
		}

		repo.deleteAll();
		return "redirect:/chatbot";
	}
}
