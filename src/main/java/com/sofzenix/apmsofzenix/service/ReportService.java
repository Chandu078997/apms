package com.sofzenix.apmsofzenix.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sofzenix.apmsofzenix.entity.ProjectReportDTO;
import com.sofzenix.apmsofzenix.repository.ReportRepository;



@Service
public class ReportService {

    @Autowired
    private ReportRepository repo;   // ⭐ THIS WAS MISSING

    public List<ProjectReportDTO> getProjectSummary(){

        List<Object[]> rows = repo.projectSummary();

        List<ProjectReportDTO> list = new ArrayList<>();

        for(Object[] r : rows){

            ProjectReportDTO d = new ProjectReportDTO();

            d.setId(((Number)r[0]).longValue());
            d.setName((String) r[1]);
            d.setTotalTasks(((Number)r[2]).longValue());
            d.setCompleted(((Number)r[3]).longValue());
            d.setPending(((Number)r[4]).longValue());
            d.setTotalHours(((Number)r[5]).doubleValue());

            list.add(d);
        }

        return list;
    }
}
