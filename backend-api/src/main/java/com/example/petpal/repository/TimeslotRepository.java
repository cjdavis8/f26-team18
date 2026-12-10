package com.example.petpal.repository;

import com.example.petpal.entity.Timeslot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TimeslotRepository extends JpaRepository<Timeslot, Long> {
    List<Timeslot> findAllByProviderIdOrderByStartTime(Long providerId);

    @Query("select timeslot from Timeslot timeslot "
            + "where timeslot.provider.id = :providerId "
            + "and timeslot.isAvailable = true "
            + "and timeslot.startTime > :now "
            + "order by timeslot.startTime")
    List<Timeslot> findAvailableForProvider(@Param("providerId") Long providerId,
                                            @Param("now") LocalDateTime now);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select timeslot from Timeslot timeslot where timeslot.id = :id")
    Optional<Timeslot> findByIdForUpdate(@Param("id") Long id);
}
