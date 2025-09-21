package Collections;

import DataObjects.StudentTextDAO; //lỗi
import java.util.ArrayList;
import java.text.DecimalFormat;
import java.util.Scanner;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import Model.StatistiticalInfo;
import Tools.Inputter;
import Model.Student;
import Tools.Acceptable;
import Utilities.Menu;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;

public class StudentList {

    private static final String REG_PATH = "registrationis.txt";
    private static final StudentTextDAO STORE = new StudentTextDAO(REG_PATH); 
    
    private static ArrayList<Student> students = new ArrayList<>();
    private static boolean isSaved = true;

    public static void addNewStudent() {

        String studentID = Inputter.getStudentID();
        String name = Inputter.inputName();
        String phoneNumber = Inputter.inputPhoneNumber();
        String email = Inputter.inputEmail();
        String mountainCode = Inputter.mountainCode();
        double tuitionFee = Inputter.tuitionFee(phoneNumber);

        Student student = new Student(studentID, name, phoneNumber, email,
                mountainCode, tuitionFee);
        students.add(student);
        isSaved = false;
        saveToFile();
    }

    public static void update() {
        Scanner sc = new Scanner(System.in);
        Student student;
        //ID
        while (true) {
            System.out.println("Enter your ID to update: ");
            String findStudentID = sc.nextLine();
            student = searchById(findStudentID);
            if (student != null) {
                System.out.println("Enter new information.");
                break;
            } else {
                System.out.println("Student not found. Pls try again!");
            }
        }
        //name
        while (true) {
            System.out.println("Enter your name to update: ");
            String newName = sc.nextLine();
            if (newName.isEmpty()) {
                System.out.println("Name is existed!");
                break;
            } else if (Inputter.isValid(newName, Tools.Acceptable.NAME_VALID)) {
                student.setName(newName);
                System.out.println("New Name has been updated.");
                break;
            } else {
                System.out.println("Invalid name! Please enter again your name.");
            }
        }

        //phone
        while (true) {
            System.out.println("Enter new phone number: ");
            String newPhone = sc.nextLine();
            if (newPhone.isEmpty()) {
                System.out.println("No change! Keeping phone number.");
                break;
            } else if (Inputter.isValid(newPhone, Tools.Acceptable.PHONE_VALID)) {
                student.setPhone(newPhone);
                System.out.println("New phone number has been udated.");
                break;
            } else {
                System.out.println("Invalid phone number!");
            }
        }
        //moutainCode
        while (true) {
            System.out.println("Enter new mountain code: ");
            String newMountain = sc.nextLine();
            if (newMountain.isEmpty()) {
                System.out.println("No change! Keeping phone number.");
                break;
            } else if (MountainList.isValidMountainCode(newMountain)) {
                student.setMountainCode("MT" + newMountain);
                System.out.println("New moutain code has been udated.");
                break;
            } else {
                System.out.println("Invalid mountain code!");
            }
        }
        isSaved = false;
        System.out.println("Successfully updated!");
    }

    public static void delete() {
        String answer;
        //nhap ten
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student ID to delete: ");
        String findStudentID = sc.nextLine();
        Student student = searchById(findStudentID);
        if (student != null) {
            showDetails(student);
            System.out.println("Are you want to delete this registration (Y/N)");
            answer = sc.nextLine();
            if (students.remove(student)) {
                isSaved = false;
                System.out.println("Delete successfully!!");
            } else {
                System.out.println("Delete process was cancelled!");
            }
        } else {
            System.out.println("Invalid student!!");
        }

    }

    public static Student searchById(String id) {
        for (Student student : students) {
            if (student.getStudentID().equalsIgnoreCase(id)) { ///looix
                return student;
            }
        }

        return null;
    }

    public static void searchByName() {
        ArrayList<Student> searchedName = new ArrayList<>();
        System.out.println("Enter name to search: ");
        String name = Inputter.inputName().toLowerCase();
        
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(name)) {
                searchedName.add(student);
            }
        }

        if (searchedName.isEmpty()) {
            System.out.println("Invalid student!");
        } else {
            System.out.println("Matching students: ");
            showAll(searchedName);
        }
    }

    public static void showAll(ArrayList<Student> students) {
     // readFromFile();
        if (students == null ||students.isEmpty()) {
            System.out.println("List is empty!");
            
        } else {
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("| Student ID  | Name               | Phone        | Mountain Code | Tuition Fee |");
            System.out.println("---------------------------------------------------------------------------------");
            for (Student student : students) {
//                String fee = formatTuitionFee(Inputter.tuitionFee(student.getPhone()));
//                student.setTuitionFee(fee);
                System.out.println(student);
            }
            System.out.println("---------------------------------------------------------------------------------");
        }
    }

    public static void readFromFile() {
            try {
            students = new java.util.ArrayList<>(STORE.readAll());
            isSaved = true;
            System.out.println("Loaded " + students.size() + " registrations from registrations.txt.");
        } catch (Exception e) {
            e.printStackTrace();
            students = new ArrayList<>();
           // students.clear();
        }
    }

    public static void saveToFile() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to save Registration? (Y/N)");
        String message = sc.nextLine();
        if (message.equalsIgnoreCase("Y")) {
            writeToFile();
            isSaved = true;
            System.out.println("Registration data has been successfully saved to `registrations.dat`.");
        } else {
            System.out.println("Saving process is cancelled.");
        }
    }

    public static void writeToFile() {
                try {
            STORE.writeAll(students);
            isSaved = true;
            System.out.println("Saved to registrations.txt (" + students.size() + " records).");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void filterByCampusCode() {
        ArrayList<Student> filtedByCampus = new ArrayList<>();
        System.out.println("Choose campus to filter: ");
        Menu.campusMenu();
        String campus = Inputter.inputCampus();
        
        for (Student student : students) {
            String campusName = student.getStudentID().substring(0,2);
            if (campusName.equals(campus)) {
                filtedByCampus.add(student);
            }
        }
        if (!filtedByCampus.isEmpty()) {
            System.out.println("Registered student under "+ campus +":");
            showAll(filtedByCampus);
        }else{
            System.out.println("No students have registered under thus");
        }
    }

    public static void statisticByMountainPeak() {
    }

    public void showCurrent(Student student) {
         System.out.println("---------------------------------------------------------------------------------");
        System.out.println("| Student ID  | Name               | Phone        | Mountain Code | Tuition Fee |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println(student);
        System.out.println("---------------------------------------------------------------------------------");
    }

    public static void showDetails(Student student) {
        System.out.println("Student Details:");
        System.out.println("--------------------------------------------------");
        System.out.println("Student ID: " + student.getStudentID());
        System.out.println("Name      : " + student.getName());
        System.out.println("Phone     : " + student.getPhone());
        System.out.println("Mountain  : " + student.getMountainCode());
        System.out.println("Fee       : " + formatTuitionFee(student.getTuition()));
        System.out.println("--------------------------------------------------");
    
    }

    public static String formatTuitionFee(double tuitionFee) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###");
        String finalTuitionFee = decimalFormat.format(tuitionFee);
        return finalTuitionFee;
    }

//    public void saveData() {
//         Scanner sc = new Scanner(System.in);
//        System.out.println("Do you want to save Registration? (Y/N)");
//        String message = sc.nextLine();
//        if (message.equalsIgnoreCase("Y")) {
//            writeToFile();
//            isSaved = true;
//            System.out.println("Registration data has been successfully saved to `registrations.dat`.");
//        } else {
//            System.out.println("Saving process is cancelled.");
//        }
//    }

    public static void exitProgram() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            if (isSaved == false) {
                System.out.println("Do you want to save the changes before exiting? (Y/N)");
                String exit = sc.nextLine();
                if (exit.equalsIgnoreCase("y")) {
                    writeToFile();
                    break;
                } else if (exit.equalsIgnoreCase("n")) {
                    System.out.println("Exit program without save successfully!");
                    break;
                } else {
                    System.out.println("Invalid input. TRY AGAIN!!!");
                }
            } else {
                break;
            }
        }
    }
}
