package Model;

import java.io.Serializable;

public class StatistiticalInfo {

    private String mountainCode;
    private int numOfStudent;
    private double totalCost;

    public StatistiticalInfo() {
    }

    public StatistiticalInfo(String mountainCode, int numOfStudent, double totalCost) {
        this.mountainCode = mountainCode;
        this.numOfStudent = 0;
        this.totalCost = 0.0;
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }

    public int getNumOfStudent() {
        return numOfStudent;
    }

    public void setNumOfStudent(int numOfStudent) {
        this.numOfStudent = numOfStudent;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
    public void addParticipant(double fee){
    
    }

    @Override
    public String toString() {
        return "StatisticalInfo{" + '}';
    }
    
    
}
