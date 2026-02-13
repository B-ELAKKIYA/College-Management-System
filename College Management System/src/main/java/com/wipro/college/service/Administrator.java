package com.wipro.college.service;

import java.util.Date;
import java.util.List;

import com.wipro.college.bean.CollegeBean;
import com.wipro.college.dao.CollegeDAO;

public class Administrator {

    private CollegeDAO dao = new CollegeDAO();

    public String addRecord(CollegeBean bean) {

        if (dao.recordExists(bean.getStudentName(), bean.getAdmissionDate()))
            return "FAIL";

        String recordId = dao.generateRecordID(
                bean.getStudentName(),
                bean.getAdmissionDate());

        bean.setRecordId(recordId);

        return dao.createRecord(bean);
    }

    public CollegeBean viewRecord(String name, Date date) {
        return dao.fetchRecord(name, date);
    }

    public List<CollegeBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}
