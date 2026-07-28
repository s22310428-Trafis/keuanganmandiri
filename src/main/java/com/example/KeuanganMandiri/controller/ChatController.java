package com.example.KeuanganMandiri.controller;

import com.example.KeuanganMandiri.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins ="*")
public class ChatController {

    @Autowired
    private ChatService chatService; // Pastikan nama variabel dan class benar

    @GetMapping("/tanya")
    public String tanya(@RequestParam Long userId, @RequestParam String pesan) {
        return chatService.tanyaAI(userId, pesan);
    }
}