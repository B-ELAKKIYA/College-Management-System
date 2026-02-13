package com.wipro.college.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.college.bean.CollegeBean;
import com.wipro.college.util.DBUtil;

public class CollegeDAO {

    public String createRecord(CollegeBean bean) {

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "INSERT INTO COLLEGE_TB VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getStudentName());
            ps.setString(3, bean.getDepartment());
            ps.setString(4, bean.getYear());
            ps.setDate(5, new java.sql.Date(bean.getAdmissionDate().getTime()));
            ps.setInt(6, bean.getAge());
            ps.setString(7, bean.getRemarks());

            int result = ps.executeUpdate();

            if (result > 0)
                return bean.getRecordId();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    public boolean recordExists(String name, java.util.Date date) {
        return fetchRecord(name, date) != null;
    }

    public CollegeBean fetchRecord(String name, java.util.Date date) {

        CollegeBean bean = null;

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "SELECT * FROM COLLEGE_TB WHERE STUDENTNAME=? AND ADMISSION_DATE=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDate(2, new java.sql.Date(date.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                bean = new CollegeBean();

                bean.setRecordId(rs.getString(1));
                bean.setStudentName(rs.getString(2));
                bean.setDepartment(rs.getString(3));
                bean.setYear(rs.getString(4));
                bean.setAdmissionDate(rs.getDate(5));
                bean.setAge(rs.getInt(6));
                bean.setRemarks(rs.getString(7));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    public List<CollegeBean> fetchAllRecords() {

        List<CollegeBean> list = new ArrayList<>();

        try (Connection con = DBUtil.getDBConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM COLLEGE_TB");

            while (rs.next()) {

                CollegeBean bean = new CollegeBean();

                bean.setRecordId(rs.getString(1));
                bean.setStudentName(rs.getString(2));
                bean.setDepartment(rs.getString(3));
                bean.setYear(rs.getString(4));
                bean.setAdmissionDate(rs.getDate(5));
                bean.setAge(rs.getInt(6));
                bean.setRemarks(rs.getString(7));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public String generateRecordID(String name, java.util.Date date) {

        String recordId = "";

        try (Connection con = DBUtil.getDBConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT COLLEGE_SEQ.NEXTVAL FROM DUAL");

            int seq = 0;
            if (rs.next())
                seq = rs.getInt(1);

            String datePart = new SimpleDateFormat("yyyyMMdd").format(date);
            String namePart = name.substring(0, 2).toUpperCase();

            recordId = datePart + namePart + String.format("%02d", seq);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recordId;
    }
}
