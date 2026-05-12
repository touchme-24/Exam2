package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.TestListStudent;

public class TestDao extends Dao {

    public List<TestListStudent> filter(
            String schoolCd,
            int entYear,
            String classNum,
            String subjectCd,
            int no
    ) throws Exception {

        List<TestListStudent> list = new ArrayList<>();

        Connection con = getConnection();

        String sql =
            "SELECT " +
            "s.ENT_YEAR, " +
            "s.CLASS_NUM, " +
            "s.NO, " +
            "s.NAME, " +
            "t.POINT " +
            "FROM STUDENT s " +
            "JOIN TEST t " +
            "ON s.NO = t.STUDENT_NO " +
            "WHERE s.SCHOOL_CD = ? " +
            "AND s.ENT_YEAR = ? " +
            "AND s.CLASS_NUM = ? " +
            "AND t.SUBJECT_CD = ? " +
            "AND t.NO = ?";

        PreparedStatement st = con.prepareStatement(sql);

        st.setString(1, schoolCd);
        st.setInt(2, entYear);
        st.setString(3, classNum);
        st.setString(4, subjectCd);
        st.setInt(5, no);

        ResultSet rs = st.executeQuery();

        while (rs.next()) {

            TestListStudent student = new TestListStudent();

            student.setEntYear(rs.getInt("ENT_YEAR"));
            student.setClassNum(rs.getString("CLASS_NUM"));
            student.setNo(rs.getString("NO"));
            student.setName(rs.getString("NAME"));
            student.setPoint(rs.getInt("POINT"));

            list.add(student);
        }

        rs.close();
        st.close();
        con.close();

        return list;
    }
}