package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Subject;

public class SubjectDao extends Dao {

    public List<Subject> filter(String schoolCd) throws Exception {

        List<Subject> list = new ArrayList<>();

        Connection con = getConnection();

        String sql = "SELECT CD, NAME FROM SUBJECT WHERE SCHOOL_CD = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, schoolCd);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Subject subject = new Subject();

            subject.setCd(rs.getString("CD"));
            subject.setName(rs.getString("NAME"));

            list.add(subject);
        }

        ps.close();
        con.close();

        return list;
    }
}