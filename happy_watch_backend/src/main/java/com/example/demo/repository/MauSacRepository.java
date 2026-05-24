package com.example.demo.repository;

import com.example.demo.model.MauSac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MauSacRepository extends JpaRepository<MauSac, Long> {
    @Query("SELECT ms FROM MauSac ms")
    List<MauSac> findAll();

    Optional<MauSac> findByMa(String ma);
    Optional<MauSac> findByTen(String ten);
}
