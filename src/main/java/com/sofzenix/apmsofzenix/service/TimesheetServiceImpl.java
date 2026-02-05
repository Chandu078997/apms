package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Timesheet;
import com.sofzenix.apmsofzenix.repository.TimesheetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class TimesheetServiceImpl implements TimesheetService {

    @Autowired
    private TimesheetRepository repo;

    public Timesheet save(Timesheet t) {
        return repo.save(t);
    }

    public List<Timesheet> getAll() {
        return repo.findAll();
    }

    public Timesheet getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Timesheet> between(LocalDate s, LocalDate e) {
        return repo.findByWorkDateBetween(s, e);
    }

    public double totalHours(LocalDate s, LocalDate e) {
        return between(s, e).stream().mapToDouble(Timesheet::getHours).sum();
    }
}
