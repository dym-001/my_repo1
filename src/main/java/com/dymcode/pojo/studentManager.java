package com.dymcode.pojo;

import com.dymcode.Druid.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class studentManager {

    public studentManager(){
    }
    public boolean addStudent(student stu) throws Exception {
        String sql0 ="insert into students (ID,name,gender,class,advanced_mathematics_grade,java_grade) values(?,?,?,?,?,?)";
        String sql1="select*from students where ID=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ppst1 = conn.prepareStatement(sql1);
            ppst1.setInt(1,stu.getId());
            ResultSet rs = ppst1.executeQuery();
            if(rs.next()){
                return false;
            }else {
                PreparedStatement ppst0 = conn.prepareStatement(sql0);
                ppst0.setInt(1,stu.getId());
                ppst0.setString (2,stu.getName());
                ppst0.setString(3, stu.getGender());
                ppst0.setString(4,stu.getClassID());
                ppst0.setDouble(5,stu.getAdvanced_mathematics_grade());
                ppst0.setDouble(6,stu.getJava_grade());

                int i = ppst0.executeUpdate();
                return i>0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }


    public List<student> getAllStudent() throws Exception{
        List<student> stuList=new ArrayList<>();

        String sql="select*from students";
        try( Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ppst = conn.prepareStatement(sql);
             ResultSet rs = ppst.executeQuery())
        {

            while (rs.next()){
                student student = new student();
                student.setId(rs.getInt("ID"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClassID(rs.getString("class"));
                student.setAdvanced_mathematics_grade(rs.getDouble("advanced_mathematics_grade"));
                student.setJava_grade(rs.getDouble("java_grade"));
                stuList.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stuList;
    }


    public student IDQuery(int id) throws  Exception{
        String sql="select *from students where ID=?";
        try (            Connection conn = DatabaseConnection.getConnection();
                         PreparedStatement ppst = conn.prepareStatement(sql)) {

            ppst.setInt(1,id);

            try( ResultSet rs = ppst.executeQuery()){
                if(rs.next()){
                    student student = new student(rs.getInt("ID"),rs.getString("name"),rs.getString("gender"),rs.getString("class"),rs.getDouble("advanced_mathematics_grade"),rs.getDouble("java_grade"));
                    return student;

                }else {
                    System.out.println("该学号不存在!");
                    return null;
                }
            } catch (SQLException e) {
               e.printStackTrace();
               return null;
                               }
                                                          }



    }

    public Map<String,Double> getAver() throws Exception {
        Map<String ,Double> aver=new HashMap<>();
        String sql="select  round(avg(advanced_mathematics_grade),1) as '高数平均成绩',round(avg(java_grade),1) as 'java平均成绩'  from students where class='2403班'";
        try ( Connection conn = DatabaseConnection.getConnection();
              PreparedStatement ppst = conn.prepareStatement(sql);
              ResultSet rs = ppst.executeQuery()){
            if(rs.next()){
                aver.put("高数平均成绩",rs.getDouble("高数平均成绩"));
                aver.put("java平均成绩",rs.getDouble("java平均成绩"));
                return aver;
            }else
                return null;
        } catch (SQLException e) {
           e.printStackTrace();
           return null;
        }

    }















    }

