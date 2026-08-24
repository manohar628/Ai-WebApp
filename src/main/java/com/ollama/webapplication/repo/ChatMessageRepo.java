package com.ollama.webapplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ollama.webapplication.model.ChatMessage;

public interface ChatMessageRepo  extends JpaRepository<ChatMessage,Integer>{

}
