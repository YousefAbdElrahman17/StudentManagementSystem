import data.*;
import static helper.HelperMethods.*;

import java.util.Scanner;

public class  Main{

    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        int studentNumber;

        do{
            studentNumber = readInt(in, "Enter number of students: ");

            if(studentNumber <= 0){
                System.out.println("Number must be positive.");
            }

        }while(studentNumber <= 0);

        Student[] students = new Student[studentNumber];
        registerStudents(students, in);

        menu: while(true){
                System.out.print("""
                        ==== Student management system ====
                        1. Display all
                        2. Search by ID
                        3. Update grades
                        4. Highest average
                        5. Display passed students
                        6. Pass/fail totals
                        7. Display students sorted by average
                        0. Exit
                        ===================================
                        """);
                System.out.print("Choose an option: ");
                int choice = readInt(in, "Choose an option: ");;
                switch(choice){
                    case 1 -> displayAll(students);
                    case 2 -> searchById(students,in);
                    case 3 -> updateGrades(students,in);
                    case 4 -> displayHighestAverage(students);
                    case 5 -> displayPassedStudents(students);
                    case 6 -> displayPassFailTotals(students);
                    case 7 -> displayStudentsSortedByAverage(students);
                    case 0 -> {
                        System.out.println("Goodbye.");
                        break menu;
                    }
                    default -> System.out.println("Invalid option.");
                }
        }
    }
}