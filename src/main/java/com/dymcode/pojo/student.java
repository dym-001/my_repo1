package com.dymcode.pojo;

public class student {
    private int id ;
    private  String name ;
    private  String gender;
    private  String classID;
    private  double advanced_mathematics_grade ;
    private  double java_grade;

    public student() {
    }

    public student(int id, String name, String gender, String classID, double advanced_mathematics_grade, double java_grade) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.classID = classID;
        this.advanced_mathematics_grade = advanced_mathematics_grade;
        this.java_grade = java_grade;
    }

    /**
     * 获取
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return classID
     */
    public String getClassID() {
        return classID;
    }

    /**
     * 设置
     * @param classID
     */
    public void setClassID(String classID) {
        this.classID = classID;
    }

    /**
     * 获取
     * @return advanced_mathematics_grade
     */
    public double getAdvanced_mathematics_grade() {
        return advanced_mathematics_grade;
    }

    /**
     * 设置
     * @param advanced_mathematics_grade
     */
    public void setAdvanced_mathematics_grade(double advanced_mathematics_grade) {
        this.advanced_mathematics_grade = advanced_mathematics_grade;
    }

    /**
     * 获取
     * @return java_grade
     */
    public double getJava_grade() {
        return java_grade;
    }

    /**
     * 设置
     * @param java_grade
     */
    public void setJava_grade(double java_grade) {
        this.java_grade = java_grade;
    }

    public String toString() {
        return "student{id = " + id + ", name = " + name + ", gender = " + gender + ", classID = " + classID + ", advanced_mathematics_grade = " + advanced_mathematics_grade + ", java_grade = " + java_grade + "}";
    }
}
