package com.example.KeuanganMandiri.service;

import com.example.KeuanganMandiri.model.Transaction;
import com.example.KeuanganMandiri.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    // Gunakan constructor injection (lebih disarankan oleh Spring dibanding @Autowired di field)
    private final TransactionRepository transactionRepo;

    public TransactionService(TransactionRepository transactionRepo) {
        this.transactionRepo = transactionRepo;
    }

    // Fungsi menyimpan transaksi
    public Transaction saveTransaction(Transaction t) {
        return transactionRepo.save(t);
    }

    // Fungsi mengambil semua transaksi
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }
    
    // Fungsi mengambil transaksi berdasarkan User ID (Penting untuk Fitur AI)
    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepo.findByUserId(userId);
    }

    // Fungsi menghapus transaksi
    public void deleteTransaction(Long id) {
        transactionRepo.deleteById(id);
    }
}