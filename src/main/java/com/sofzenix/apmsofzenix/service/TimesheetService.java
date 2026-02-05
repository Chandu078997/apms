package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Timesheet;
import java.time.LocalDate;
import java.util.List;

public interface TimesheetService {

    Timesheet save(Timesheet t);

    List<Timesheet> getAll();

    Timesheet getById(Long id);

    void delete(Long id);

    List<Timesheet> between(LocalDate s, LocalDate e);

    double totalHours(LocalDate s, LocalDate e);
}
