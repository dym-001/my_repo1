import com.dymcode.pojo.student;
import com.dymcode.pojo.studentManager;

import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.SynchronousQueue;

public class Main {
    public static void main(String[] args) throws Exception {
        studentManager manager = new studentManager();
        System.out.println("-------------------------------");

        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("输入数字以使用功能");
            System.out.println("1.添加学生");
            System.out.println("2.学号查询学生");
            System.out.println("3.查询所有学生");
            System.out.println("4.查询各科平均分");
            System.out.println("5.退出");
            int i = Integer.parseInt(scanner.nextLine());
            switch (i){
                case 1:{
                    student student = new student();
                    Scanner sc = new Scanner(System.in);
                    System.out.print("学号:");
                    try {
                        student.setId(Integer.parseInt(sc.nextLine()));
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        System.out.println("请输入正确格式的学号");
                        break;

                    }
                    System.out.print("姓名:");
                    student.setName(sc.nextLine());
                    System.out.print("性别(男/女):");
                    student.setGender(sc.nextLine());
                    System.out.print("班级(240*班):");
                    student.setClassID(sc.nextLine());
                    System.out.print("高数成绩:");
                    student.setAdvanced_mathematics_grade(Double.parseDouble(sc.nextLine()));
                    System.out.print("Java成绩:");
                    student.setJava_grade(Double.parseDouble(sc.nextLine()));
                    if(manager.addStudent(student)){
                        System.out.println("添加成功！");
                    }else {
                        System.out.println("该学生已被添加！");                    }
                    break;
                }
                case 2:{
                    System.out.print("学号:");
                    Scanner sc = new Scanner(System.in);
                    try {
                        int j=Integer.parseInt(sc.nextLine());
                        System.out.println(manager.IDQuery(j));
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println("请输入正确格式的学号!");
                    }
                    break;
                }
                case 3:{
                    for (student student : manager.getAllStudent()) {
                        System.out.println(student);
                    }
                    break;
                }
                case 4:{
                    for (Map.Entry<String, Double> stringDoubleEntry : manager.getAver().entrySet()) {
                        System.out.println(stringDoubleEntry.getKey()+": "+stringDoubleEntry.getValue());
                    }
                    break;

                }
                case 5:
                    return;
            }
        }

    }
}
