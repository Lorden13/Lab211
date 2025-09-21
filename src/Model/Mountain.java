/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Model;

import java.io.Serializable;

public class Mountain implements Serializable{
    
private String moutainCode;
private String mountain;
private String province;
private String description;


////Constructer
    public Mountain() {
    }

    public Mountain(String moutainId, String mountainName, String location, String description) {
        setMountainCode(moutainCode);
        this.mountain = mountain;
        this.province = province;
        this.description = description;
    }

    /////getter & setter
    public String getMountainCode() {
        return moutainCode;
    }

    public void setMountainCode(String moutainCode) {
        this.moutainCode = moutainCode;
    }

    public String getMountain() {
        return mountain;
    }

    public void setMountainName(String mountainName) {
        this.mountain = mountain;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province= province;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    //// toString
    @Override
    public String toString() {
        return "Moutain{" + '}';
    }
    
    
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
