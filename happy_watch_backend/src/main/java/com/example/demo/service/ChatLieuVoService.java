package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.ChatLieuVo;
import com.example.demo.repository.ChatLieuVoRepository;

@Service
public class ChatLieuVoService {

    @Autowired
    private ChatLieuVoRepository chatLieuVoRepository;

    public List<ChatLieuVo> getAllChatLieuVoWithDetails() {
        List<ChatLieuVo> result = chatLieuVoRepository.findAll();
        return result;
    }

    public Optional<ChatLieuVo> getChatLieuVoById(Long id) {
        Optional<ChatLieuVo> chatLieuVoOptional = chatLieuVoRepository.findById(id);
        if (chatLieuVoOptional.isPresent()) {
            ChatLieuVo chatLieuVo = chatLieuVoOptional.get();
            ChatLieuVo dto = new ChatLieuVo();
            dto.setId(chatLieuVo.getId());
            dto.setMa(chatLieuVo.getMa());
            dto.setTen(chatLieuVo.getTen());
            return Optional.of(dto);
        }
        return Optional.empty();
    }

    @Transactional
    public Optional<ChatLieuVo> addChatLieuVo(ChatLieuVo chatLieuVo) {
        // Kiểm tra trùng tên
        Optional<ChatLieuVo> existingChatLieuVo = chatLieuVoRepository.findByTen(chatLieuVo.getTen());
        if (existingChatLieuVo.isPresent()) {
            throw new IllegalArgumentException("Tên vật liệu vỏ đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới vật liệu vỏ
        ChatLieuVo dto = new ChatLieuVo();
        dto.setMa(chatLieuVo.getMa());
        dto.setTen(chatLieuVo.getTen());
        ChatLieuVo chatLieuVoReturn = chatLieuVoRepository.save(dto);
        return Optional.of(chatLieuVoReturn);
    }


    @Transactional
    public Optional<ChatLieuVo> updateChatLieuVo(ChatLieuVo chatLieuVo) {
        return chatLieuVoRepository.findById(chatLieuVo.getId())
                .map(existingChatLieuVo -> {
                    // Kiểm tra trùng tên với các vật liệu vỏ khác
                    Optional<ChatLieuVo> existingByName = chatLieuVoRepository.findByTen(chatLieuVo.getTen());
                    if (existingByName.isPresent() && !existingByName.get().getId().equals(existingChatLieuVo.getId())) {
                        // Nếu tên đã tồn tại và không phải của chính đối tượng này
                        throw new IllegalArgumentException("Tên vật liệu vỏ đã tồn tại, không thể cập nhật!");
                    }

                    // Cập nhật tên và lưu lại
                    existingChatLieuVo.setTen(chatLieuVo.getTen());
                    return chatLieuVoRepository.save(existingChatLieuVo);
                });
    }

}
