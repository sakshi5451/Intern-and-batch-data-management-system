package com.example.internmanagement.repository;

import com.example.internmanagement.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InternRepository extends JpaRepository<Intern, Long> {
    
    long countByJoiningDate(LocalDate joiningDate);
}
