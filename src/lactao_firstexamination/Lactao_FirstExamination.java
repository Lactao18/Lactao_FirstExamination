package lactao_firstexamination;

import java.util.ArrayList;
import java.util.Scanner;

public class Lactao_FirstExamination {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        Student student = new Student();    
   
        boolean run = true;
        try {
        while(run){
            
                System.out.println("--- Student Enrollment System ---\n");
                System.out.println("[1] Add Student Data");
                System.out.println("[2] View Student List");
                System.out.println("[3] Remove Student Data");
                System.out.println("[4] Update Student Data");
                System.out.println("[5] Exit");
                System.out.print("Enter choice: ");
                byte choice = scr.nextByte();
                scr.nextLine();

                switch(choice) {

                    case 1 -> student.inputData();
                    case 2 -> student.displayData();
                    case 3 -> student.removeData();
                    case 4 -> student.updateData();
                    case 5-> {
                        System.out.println("\nExited program");
                        run = false; 
                    }

                    default -> System.out.println("\nPlease enter a valid choice\n");
                }
           
        } 
        } catch (Exception e) {
                        System.out.println("\nPlease enter a valid input");
            }
        
    }   
}
