package Model;

import java.io.Serializable;

public class Student implements Serializable {

    private String studentID;
    private String id;
    private String name;
    private String phone;
    private String email;
    private String mountainCode;
    private double tuitionFee;

    public Student() {
    }

    public Student(String id, String name, String phoneNumber,
            String email, String mountainCode, double tuitionFee) {
        this.studentID = studentID;
        setName(name);
        setPhone(phoneNumber);
        setEmail(email);
        setMountainCode(mountainCode);
        setTuitionFee(tuitionFee);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phoneNumber) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }

    public double getTuition() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    
    @Override
    public String toString() {
        return String.format("%-8s | %-15s | %-10s | %-20s | %-6s | %.0f",
                id, name, phone, email, mountainCode, tuitionFee);
    }

   

}
