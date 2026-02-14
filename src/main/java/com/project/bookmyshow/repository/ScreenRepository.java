package com.project.bookmyshow.repository;

import com.project.bookmyshow.model.Payment;
import com.project.bookmyshow.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScreenRepository extends JpaRepository<Screen,Long> {
   List<Screen> findByTheaterId(Long theaterId);
}
