package com.example.KeuanganMandiri.repository;

import com.example.KeuanganMandiri.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Pastikan 'UserId' (U besar) jika variabelnya 'userId'
    List<Transaction> findByUserId(Long userId); 
}