package com.example.demo.controller;

import com.example.demo.model.ChatLieuDay;
import com.example.demo.service.ChatLieuDayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/chat-lieu-day")
public class ChatLieuDayController {

    @Autowired
    private ChatLieuDayService chatLieuDayService;

    @GetMapping("/all")
    public ResponseEntity<List<ChatLieuDay>> getAllChatLieuDayWithDetails() {
        List<ChatLieuDay> chatLieuDayList = chatLieuDayService.getAllChatLieuDayWithDetails();
        return ResponseEntity.ok(chatLieuDayList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<ChatLieuDay> getChatLieuDayByMaChiTiet(@RequestParam String maChiTiet) {
        Optional<ChatLieuDay> chatLieuDayOptional = chatLieuDayService.getChatLieuDayByMaChiTiet(maChiTiet);
        return chatLieuDayOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<ChatLieuDay> addChatLieuDay(@RequestBody ChatLieuDay chatLieuDay) {
        Optional<ChatLieuDay> chatLieuDayOptional = chatLieuDayService.addChatLieuDay(chatLieuDay);
        return chatLieuDayOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<ChatLieuDay> updateChatLieuDay(@RequestBody ChatLieuDay chatLieuDay) {
        Optional<ChatLieuDay> chatLieuDayOptional = chatLieuDayService.updateChatLieuDay(chatLieuDay);
        return chatLieuDayOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
