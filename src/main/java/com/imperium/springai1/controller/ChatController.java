package com.imperium.springai1.controller;

import com.imperium.springai1.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;

    private final ChatHistoryRepository chatHistoryRepository;

    @RequestMapping("/chat")
    public String chat(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    @RequestMapping("/chat_flux")
    public Flux<String> chatFlux(String prompt, @RequestParam String conversationId){
        //1.保存会话id
        chatHistoryRepository.save("chat", conversationId);
        //2.请求模型
        return chatClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))//对每一个对话接受一个唯一的id,避免出现不同会话之间记忆混乱的问题
                .stream()
                .content();
    }
}
