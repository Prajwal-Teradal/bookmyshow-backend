package com.project.bookmyshow.repository;

import com.project.bookmyshow.model.ShowSeat;
import com.project.bookmyshow.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheaterRepository extends JpaRepository<Theater,Long> {
   List<Theater> findByCity(String city);


}
