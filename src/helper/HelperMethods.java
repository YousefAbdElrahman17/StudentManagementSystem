package helper;

import data.Student;

import java.util.Scanner;

public class HelperMethods {

    public static void displayAll(Student[] students){
        System.out.println("Number of registered students: "+Student.getStudentCount());
        for(int i=0; i<students.length; i++){
            students[i].displayInfo();
        }
    }

    public static void searchById(Student[] students, Scanner in){

        int id = readInt(in, "ID: ");

        Student student = findStudentById(students, id);

        if(student != null){
            student.displayInfo();
        }
        else{
            System.out.println("Student not found.");
        }
    }

    public static void updateGrades(Student[] students, Scanner in){

        int id = readInt(in, "ID: ");

        Student student = findStudentById(students, id);

        if(student == null){
            System.out.println("Student not found.");
            return;
        }

        double mathGrade = readGrade(in, "Math");
        double scienceGrade = readGrade(in, "Science");

        student.setMathGrade(mathGrade);
        student.setScienceGrade(scienceGrade);

        System.out.println("Grades updated successfully.");
    }

    public static void displayHighestAverage(Student[] students){

        Student highestStudent = students[0];

        for(int i = 1; i < students.length; i++){

            if(students[i].getAverage() > highestStudent.getAverage()){
                highestStudent = students[i];
            }
        }
        highestStudent.displayInfo();
    }

    public static void displayPassedStudents(Student[] students){
        int passedNum=0;
        for(int i=0; i<students.length; i++){
            if(students[i].getStatus().equalsIgnoreCase("Pass")){
                passedNum++;
                students[i].displayInfo();
            }
        }
        if(passedNum>0){
            System.out.println("Number of students passed: "+passedNum);
        }
        else{
            System.out.println("No student passed");
        }
    }

    public static void displayPassFailTotals(Student[] students){
        int passedNum=0;
        int failedNum=0;
        for(int i=0; i<students.length; i++){
            if(students[i].getStatus().equalsIgnoreCase("Pass")){
                passedNum++;
            }
            else{
                failedNum++;
            }
        }
        System.out.println("Number of students passed: "+passedNum);
        System.out.println("Number of students failed: "+failedNum);
    }

    public static void displayStudentsSortedByAverage(Student[] students){

        Student[] sorted = students.clone();

        mergeSort(sorted, 0, sorted.length - 1);

        for(Student student : sorted){
            student.displayInfo();
        }
    }

    public static void mergeSort(Student[] arr, int left, int right) {

        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(Student[] arr, int left, int mid, int right) {

        Student[] temp = new Student[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (arr[i].getAverage() >= arr[j].getAverage()) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= right) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int x = 0; x < temp.length; x++) {
            arr[left + x] = temp[x];
        }
    }

    public static int readInt(Scanner in, String message){
        while(true){
            System.out.print(message);
            try{
                return Integer.parseInt(in.nextLine());
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    public static double readDouble(Scanner in, String message){
        while(true){
            System.out.print(message);
            try{
                return Double.parseDouble(in.nextLine());
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static double readGrade(Scanner in, String subject){
        while(true){
            double grade = readDouble(in, subject + " grade: ");

            if(grade >= 0 && grade <= 100){
                return grade;
            }

            System.out.println("Grade must be between 0 and 100.");
        }
    }

    public static boolean isIdUsed(Student[] students, int currentIndex, int id){
        for(int i = 0; i < currentIndex; i++){
            if(students[i].getId() == id){
                return true;
            }
        }
        return false;
    }

    public static void registerStudents(Student[] students, Scanner in){

        for(int i = 0; i < students.length; i++){

            System.out.println("\nRegistering student " + (i + 1));

            int id;

            while(true){
                id = readInt(in, "ID: ");

                if(!isIdUsed(students, i, id)){
                    break;
                }

                System.out.println("This ID is already used. Try another one.");
            }

            System.out.print("Name: ");
            String name = in.nextLine();

            double mathGrade = readGrade(in, "Math");
            double scienceGrade = readGrade(in, "Science");

            students[i] = new Student(id, name, mathGrade, scienceGrade);

            System.out.println("Student registered successfully.");
        }
    }

    public static Student findStudentById(Student[] students, int id){

        for(Student student : students){
            if(student.getId() == id){
                return student;
            }
        }

        return null;
    }

}
