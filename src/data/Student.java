package data;

public class Student {

    // data
    private int id =0;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    //counter
    private static int studentCount = 0;

    public Student(int id, String name){
     //   this.id = id;
        this.name = name;
        studentCount++;
    }

    public Student(int id, String name, double mathGrade, double scienceGrade){
        this(id,name);
        this.mathGrade = mathGrade;
        this.scienceGrade = scienceGrade;
    }

    public static int getStudentCount(){
        return studentCount;
    }








}
