package com.example.demo.service;

import com.example.demo.model.ChatLieuDay;
import com.example.demo.repository.ChatLieuDayRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatLieuDayService {

    @Autowired
    private ChatLieuDayRepository chatLieuDayRepository;

    public List<ChatLieuDay> getAllChatLieuDayWithDetails() {
        List<ChatLieuDay> result = chatLieuDayRepository.findAll();
        return result;
    }

    public Optional<ChatLieuDay> getChatLieuDayByMaChiTiet(String maChiTiet) {
        Optional<ChatLieuDay> chatLieuDayOptional = chatLieuDayRepository.findByMa(maChiTiet);
        if (chatLieuDayOptional.isPresent()) {
            ChatLieuDay chatLieuDay = chatLieuDayOptional.get();
            ChatLieuDay dto = new ChatLieuDay();
            dto.setId(chatLieuDay.getId());
            dto.setMa(chatLieuDay.getMa());
            dto.setTen(chatLieuDay.getTen());
            return Optional.of(dto);
        }
        return Optional.empty();
    }
    @Transactional
    public Optional<ChatLieuDay> addChatLieuDay(ChatLieuDay chatLieuDay) {
        // Kiểm tra trùng tên
        Optional<ChatLieuDay> existingChatLieuDay = chatLieuDayRepository.findByTen(chatLieuDay.getTen());
        if (existingChatLieuDay.isPresent()) {
            throw new IllegalArgumentException("Tên chất liệu dây đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới chất liệu dây
        ChatLieuDay dto = new ChatLieuDay();
        dto.setMa(chatLieuDay.getMa());
        dto.setTen(chatLieuDay.getTen());
        ChatLieuDay chatLieuDayReturn = chatLieuDayRepository.save(dto);
        return Optional.of(chatLieuDayReturn);
    }

    @Transactional
    public Optional<ChatLieuDay> updateChatLieuDay(ChatLieuDay chatLieuDay) {
        return chatLieuDayRepository.findById(chatLieuDay.getId())
                .map(existingChatLieuDay -> {
                    // Kiểm tra trùng tên với các chất liệu dây khác
                    Optional<ChatLieuDay> existingByName = chatLieuDayRepository.findByTen(chatLieuDay.getTen());
                    if (existingByName.isPresent() && !existingByName.get().getId().equals(existingChatLieuDay.getId())) {
                        // Nếu tên đã tồn tại và không phải của chính đối tượng này
                        throw new IllegalArgumentException("Tên chất liệu dây đã tồn tại, không thể cập nhật!");
                    }

                    // Cập nhật tên và lưu lại
                    existingChatLieuDay.setTen(chatLieuDay.getTen());
                    return chatLieuDayRepository.save(existingChatLieuDay);
                });
    }

}
