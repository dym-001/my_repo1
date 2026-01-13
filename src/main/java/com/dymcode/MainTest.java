package com.dymcode;


import com.dymcode.pojo.student;
import com.dymcode.pojo.studentManager;

import java.util.Map;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainTest {
    public static void main(String[] args) throws Exception {
        studentManager manager = new studentManager();
        student student = new student(241110132,"张三","男","2403班",80.5,70);
        System.out.println("----------添加学生---------------");
        if(manager.addStudent(student)){
            System.out.println("添加成功~");
        }else {
            System.out.println("添加失败,该学号已被添加");
        }
        System.out.println("--------------根据id查询学生-----------");
        System.out.println(manager.IDQuery(241110135));
        System.out.println("--------------计算各科平均分-----------------");
        Set<Map.Entry<String, Double>> entries = manager.getAver().entrySet();
        for (Map.Entry<String, Double> entry : entries) {
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
        System.out.println("----------计算学生各科平均分---------------");
        for (student student1 : manager.getAllStudent()) {
            System.out.println(student1);
        }

    }
    }