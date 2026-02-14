package com.project.bookmyshow.repository;

import com.project.bookmyshow.model.Payment;
import com.project.bookmyshow.model.Screen;
import com.project.bookmyshow.model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
   List<ShowSeat> findByShowId(Long movieId);
   List<ShowSeat> findByShowIdAndStatus(Long showId,String status);
}
