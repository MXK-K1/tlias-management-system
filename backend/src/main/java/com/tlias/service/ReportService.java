package com.tlias.service;


import com.tlias.pojo.JobOption;
import com.tlias.pojo.StudentCountOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    StudentCountOption getStudentCountData();

    List<Map<String, Object>> countStudentDegreeData();
}
