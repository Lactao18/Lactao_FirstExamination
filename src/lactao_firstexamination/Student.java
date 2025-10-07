
package lactao_firstexamination;

import java.util.Scanner;
import java.util.ArrayList;

public class Student {
    Scanner scr = new Scanner (System.in);
    static ArrayList<Student> list = new ArrayList<>();
    
    private String fullname;
    private String address;
    private int gradeLevel;
    private String gender;
    private float GWA;
    private String remarks;
    
    public Student(String fullname, String address, int gradeLevel, String gender, 
        float GWA) {
        this.fullname = fullname;
        this.address = address;
        this.gradeLevel = gradeLevel;
        this.gender = gender;
        this.GWA = GWA;
        if(GWA>=75) {
            this.remarks = "PASSED";
        } else {
            this.remarks = "FAILED";
        }   
    }
    
    public Student() {}
    
    public String getName() {
        return fullname;
    }
    
    public String getAddress() {
        return address;
    }
    
    public int getGradeLevel() {
        return gradeLevel;
    }
    
    public String getGender() {
        return gender;
    }
    
    public float getGWA() {
        return GWA;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void inputData() {
        try {
            System.out.print("Full name: ");
            fullname = scr.nextLine();

            System.out.print("Address: ");
            address = scr.nextLine();

            do{
            System.out.print("Grade Level (7 - 10): ");
            gradeLevel = scr.nextInt();
            scr.nextLine();
            } while (gradeLevel > 10 || gradeLevel < 7);

            do{
            System.out.print("Gender (M/F): ");
            gender = scr.nextLine().trim().toUpperCase();
            } while (!gender.equals("M") && !gender.equals("F"));   

            do{
            System.out.print("GWA: ");
            GWA = scr.nextFloat();
            scr.nextLine();
            } while (GWA>100 || GWA<0);

            Student student = new Student (fullname, address, gradeLevel, gender, GWA);
            list.add(student);  
            
            System.out.println("\nStudent added successfully!\n");   
            
        } catch (Exception e) {
            System.out.println("\nPlease enter a valid input");
            scr.nextLine();
        }      
    }
    
    public void removeData() {
        if (list.isEmpty()) {
        System.out.println("\nNo students currently enrolled.\n");
        return;
        }

        System.out.print("Enter the full name of the student to remove: ");
        String nameToRemove = scr.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            if (s.getName().equalsIgnoreCase(nameToRemove)) {
                list.remove(i);
                System.out.println("\nStudent '" + nameToRemove + "' removed successfully!\n");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo student found with the name '" + nameToRemove + "'.\n");
        }
    }
    
    public void updateData() {
        if (list.isEmpty()) {
        System.out.println("\nNo students currently enrolled.\n");
        return;
        }

        System.out.print("Enter the full name of the student to update: ");
        String nameToUpdate = scr.nextLine().trim();

        boolean found = false;
        for (Student s : list) {
            if (s.getName().equalsIgnoreCase(nameToUpdate)) {
                found = true;
                System.out.println("\nUpdating record for: " + s.getName());

                System.out.print("New Full Name (press Enter to keep '" + s.getName() + "'): ");
                String newName = scr.nextLine().trim();
                if (!newName.isEmpty()) s.fullname = newName;

                System.out.print("New Address (press Enter to keep '" + s.getAddress() + "'): ");
                String newAddress = scr.nextLine().trim();
                if (!newAddress.isEmpty()) s.address = newAddress;

                int newGrade;
                do {
                    System.out.print("New Grade Level (7 - 10) [current: " + s.getGradeLevel() + "]: ");
                    String gradeInput = scr.nextLine().trim();
                    if (gradeInput.isEmpty()) break;
                    newGrade = Integer.parseInt(gradeInput);
                    if (newGrade >= 7 && newGrade <= 10) {
                        s.gradeLevel = newGrade;
                        break;
                    } else {
                        System.out.println("Invalid grade level. Please enter between 7–10.");
                    }
                } while (true);

                do {
                    System.out.print("New Gender (M/F) [current: " + s.getGender() + "]: ");
                    String newGender = scr.nextLine().trim().toUpperCase();
                    if (newGender.isEmpty()) break;
                    if (newGender.equals("M") || newGender.equals("F")) {
                        s.gender = newGender;
                        break;
                    } else {
                        System.out.println("Invalid input. Please enter 'M' or 'F'.");
                    }
                } while (true);

                do {
                    System.out.print("New GWA (0–100) [current: " + s.getGWA() + "]: ");
                    String gwaInput = scr.nextLine().trim();
                    if (gwaInput.isEmpty()) break;
                    float newGwa = Float.parseFloat(gwaInput);
                    if (newGwa >= 0 && newGwa <= 100) {
                        s.GWA = newGwa;
                        s.remarks = (newGwa >= 75) ? "PASSED" : "FAILED";
                        break;
                    } else {
                        System.out.println("Invalid GWA. Must be between 0–100.");
                    }
                } while (true);

                System.out.println("\nStudent record updated successfully!\n");
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo student found with the name '" + nameToUpdate + "'.\n");
        }
    }
    
    public void displayData() {
        if(list.isEmpty()){
            System.out.println("\nNo students currently enrolled\n");
        } else {
            System.out.println("\n--- Student list ---");
            for (Student s : list) {
                System.out.println("Full Name: " + s.getName());
                System.out.println("Address: " + s.getAddress());
                System.out.println("Grade Level: " + s.getGradeLevel());
                System.out.println("Gender: " + s.getGender());
                System.out.println("GWA: " + s.getGWA() + "%");
                System.out.println("Remarks: " + s.getRemarks());
                System.out.println("\n----------------------------------");
            }
        }
    }
}