package com.Weather.Repository;

import com.Weather.Entity.Weather;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    @Query("""
        SELECT w FROM Weather w
        WHERE w.datetime_utc BETWEEN :start AND :end
    """)
    List<Weather> findBetweenDates(LocalDateTime start,LocalDateTime end,Sort sort);
}