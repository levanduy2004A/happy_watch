package com.example.demo.repository;

import com.example.demo.model.ChatLieuVo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatLieuVoRepository extends JpaRepository<ChatLieuVo, Long> {
    @Query("SELECT clv FROM ChatLieuVo clv")
    List<ChatLieuVo> findAll();

    Optional<ChatLieuVo> findByMa(String ma);
    Optional<ChatLieuVo> findByTen(String ten);

}
