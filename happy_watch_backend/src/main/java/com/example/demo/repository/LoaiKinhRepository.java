package com.example.demo.repository;

import com.example.demo.model.LoaiKinh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoaiKinhRepository extends JpaRepository<LoaiKinh, Long> {
    Optional<LoaiKinh> findByTen(String ten);

}
