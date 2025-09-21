package Dispatcher;

import Collections.StudentList;
import java.util.Scanner;
import Utilities.Menu;
import Collections.MountainList;
import Collections.StudentList;
import Model.Student;
import java.util.ArrayList;


public class Main {

    private static ArrayList<Student> students;

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        StudentList.readFromFile();
        MountainList.readFromFile();
        int choice;
//StudentList.readFromFile();
//MountainList.readFromFile();

//boolean running = true;
//while(running){
//       
//            Menu.print("*****Customer Management*****|"
//                    +"1.New Registration|2.Update Information|"
//                    +"3.Display Registration|4.Delete Registration Information|"
//                    +"5.Search Participants by Name|6.Filter Data by Campus|"
//                    +"7.Statistics of Registration Numbers by Location|8.Save Datato File|"
//                    +"9.Exit the Program."
//            );
//            int choice = Menu.choice();
//            switch (choice){
//nhan, xy li, ko nhap xuat
        do {
            Menu.printMenu();
            System.out.println("\n");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Menu.campusMenu();
                    StudentList.addNewStudent();
                    System.out.println("Your information has been registered.");
                    break;

                case 2:
                    StudentList.update();
                    break;

                case 3:
                    StudentList.showAll(students);
                    break;

                case 4:
                    StudentList.delete();
                    break;

                case 5:
                    StudentList.searchByName();
                    break;

                case 6:
                    StudentList.filterByCampusCode();
                    break;

                case 7:
                    StudentList.statisticByMountainPeak();
                    break;

                case 8:
                    StudentList.saveToFile();
                    break;

                case 9:
                    System.out.println("Exiting program...");
                    StudentList.exitProgram();
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
                    break;
            }
        }while(choice != 9);
    }
}
