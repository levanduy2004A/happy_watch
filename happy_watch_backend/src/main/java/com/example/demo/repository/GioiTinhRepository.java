package com.example.demo.repository;

import com.example.demo.model.GioiTinh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GioiTinhRepository extends JpaRepository<GioiTinh, Long> {
    @Query("SELECT gt FROM GioiTinh gt")
    List<GioiTinh> findAll();

    Optional<GioiTinh> findByMa(String ma);
}
