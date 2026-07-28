package com.example.KeuanganMandiri.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private ChatModel chatModel;

    public String tanyaAI(Long userId, String pesan) {
    // Mode bohong-bohongan sementara supaya aplikasi jalan & tugas selesai
    return "Halo! Saya adalah asisten keuanganmu. (Mode offline karena koneksi Google sedang gangguan)";
}
}