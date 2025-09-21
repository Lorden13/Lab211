package Tools;

import java.util.UUID;
import java.util.Scanner;
import Collections.MountainList;

public class Inputter {

    Boolean check = false;
    int choice = 0;

    public static String inputCampus() {
        Scanner sc = new Scanner(System.in);
        int choice;
        String campus = "";
        do {
         
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    campus = "HE";
                    break;
                case 2:
                    campus = "SE";
                    break;
                case 3:
                    campus = "DE";
                    break;
                case 4:
                    campus = "QE";
                    break;
                case 5:
                    campus = "CE";
                    break;
                default:
                    System.out.println("Invalid choice! Please choose again!");
                    break;

            }

        } while (choice < 1 || choice > 5);
        return campus;
    }



    public static boolean isValid(String input, String regex) {
        return input.matches(regex);
    }
    
    public static String getStudentID() {
        String randomNumber = UUID.randomUUID().toString().replace("[^0-9]", "");
        String id = randomNumber.substring(0, 6);
        return inputCampus() + id;
    }
    public static String inputName() {
        Scanner sc = new Scanner(System.in);
        String name = "";
        while (true) {
            System.out.println("Enter Your name: ");
            name = sc.nextLine();
            if (isValid(name, Acceptable.NAME_VALID)) {
                break;
            } else {
                System.out.println("Your name is invalid. Please try again!");
            }
        }
        return name;
    }

    public static String inputPhoneNumber() {
        Scanner sc = new Scanner(System.in);
        String phone = "";
        while (true) {
            System.out.println("Enter your phone: ");
            phone = sc.nextLine();
            if (isValid(phone, Acceptable.PHONE_VALID)) {
                break;
            } else {
                System.out.println("Your phone is invalid. Please try again!");
            }
        }
        return phone;
    }

    public static String inputEmail() {
        Scanner sc = new Scanner(System.in);
        String email = "";
        while (true) {
            System.out.println("Enter your email: ");
            email = sc.nextLine();
            if (isValid(email, Acceptable.EMAIL_VALID)) {
                break;
            } else {
                System.out.println("Invalid. PLease enter your email again: ");
            }
        }
        return email;

    }

    public static double tuitionFee(String phoneNumber) {
        double tuition = 6000000;
        if (isValid(phoneNumber, Acceptable.VIETTEL_VALID)
                || isValid(phoneNumber, Acceptable.VNPT_VALID)) {
            tuition = 6000000 - 0.65;
        }
        return tuition;
    }

    public static String mountainCode() {
        Scanner sc = new Scanner(System.in);
        String mountainCode;
        while (true) {
            System.out.println("Choose mountain code: ");
            mountainCode = sc.nextLine();
            if (MountainList.isValidMountainCode(mountainCode)) {
                break;
            } else {
                System.out.println("Invalid mountain code. Please try again!");
            }
        }
        return "MT" + mountainCode;
    }

    public static String Captilize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder captilizeWords = new StringBuilder();
        String[] words = str.split("\\s+");
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            String captilizeWord = word.substring(0, 1).toUpperCase()+ word.
                    substring(1).toLowerCase();
            if (captilizeWords.length() > 0) {
                captilizeWords.append(" ");
            }
            captilizeWords.append(captilizeWord);
        }
        return captilizeWords.toString();
    }
}
