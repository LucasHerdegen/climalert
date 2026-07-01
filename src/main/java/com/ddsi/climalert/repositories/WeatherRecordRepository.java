package com.ddsi.climalert.repositories;

import com.ddsi.climalert.domain.WeatherRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WeatherRecordRepository extends JpaRepository<WeatherRecord, Long>
{
  Optional<WeatherRecord> findTopByOrderByTimestampDesc();
}
