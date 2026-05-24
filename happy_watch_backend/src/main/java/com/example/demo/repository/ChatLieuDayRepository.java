package com.example.demo.repository;

import com.example.demo.model.ChatLieuDay;
import com.example.demo.model.HinhDang;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatLieuDayRepository extends JpaRepository<ChatLieuDay, Long> {
    @Query("SELECT cld FROM ChatLieuDay cld")
    List<ChatLieuDay> findAll();

    Optional<ChatLieuDay> findByMa(String ma);
    Optional<ChatLieuDay> findByTen(String ten);

}