package com.mathrecap.repository;

import com.mathrecap.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {

    List<Test> findByCategoryOrderByNameAsc(String category);

    List<Test> findByCategoryAndDifficultyOrderByNameAsc(String category, Test.Difficulty difficulty);
}
