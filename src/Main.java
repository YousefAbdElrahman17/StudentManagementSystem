import data.*;
import helper.*;

import java.util.Scanner;

public class  Main{


    public static void main(){

        Scanner in = new Scanner(System.in);


        // ------------- menu ----------------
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
                System.out.print(": ");
                int choice = Integer.parseInt(in.nextLine());
                switch(choice){


//                  case 0 -> exit();
                    default -> System.out.println("Invalid option.");
                }
        }



        /*
           switch (choice) {
                case 1 -> displaySeats(seats, rowsNum, colsNum);
                case 2 -> bookSeat(seats, rowsNum, colsNum);
                case 3 -> cancelBooking(seats, rowsNum, colsNum);
                case 4 -> showAllMovies(moviesNames);
                case 5 -> showSeatsStatus(rowsNum, colsNum);
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> System.out.println("Invalid option.");
         */

    }


}