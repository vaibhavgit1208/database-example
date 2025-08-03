package com.spring_example.database_example.repository;
import com.spring_example.database_example.models.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CollegeRepository extends JpaRepository<College, Long> {
    // You can define custom query methods here if needed
}