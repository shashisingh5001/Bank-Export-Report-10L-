package com.aubanktransactions.repository;

import java.util.stream.Stream;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.aubanktransactions.entity.BankTransaction;

@Repository
public interface BankTransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    @Query("""
        SELECT t FROM BankTransaction t
        ORDER BY t.time, t.id
    """)
    Stream<BankTransaction> streamAllOrdered();
}
