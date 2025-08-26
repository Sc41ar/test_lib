package org.example.repositories;


import org.example.model.entities.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {



}