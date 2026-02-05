package com.sofzenix.apmsofzenix.repository;

import com.sofzenix.apmsofzenix.entity.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {

    List<Timesheet> findByWorkDateBetween(LocalDate start, LocalDate end);
}
