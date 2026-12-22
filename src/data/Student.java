package data;

public class Student {

    private final int id;
    private String name;
    private double mathGrade =0;
    private double scienceGrade=0;
    private static int studentCount = 0;
    private static int passCount =0;
    private static int failCount =0;

    public Student(int id, String name){
        this(id,name,0.0,0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade){
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public void setMathGrade(double mathGrade){
        if(mathGrade>=0 && mathGrade<=100){
            this.mathGrade = mathGrade;
        }
        else{
            System.out.println("Invalid value.");
        }
    }

    public void setScienceGrade(double scienceGrade){
        if(scienceGrade>=0 && scienceGrade<=100){
            this.scienceGrade = scienceGrade;
        }
        else{
            System.out.println("Invalid value.");
        }
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getMathGrade(){
        return mathGrade;
    }

    public double getScienceGrade(){
        return scienceGrade;
    }

    public int getStudentCount(){
        return studentCount;
    }

    public double getAverage(){
        return (mathGrade+scienceGrade)/2;
    }

    public String getStatus(){
        return (getAverage()>=60)? "Pass" : "Fail";
    }
    public void displayInfo(){
        System.out.println("Id: "+id + "  -  Name: "+name + "  -  MathGrade: "+mathGrade + "  -  ScienceGrade: "+scienceGrade + "  -  Average: "+getAverage() + "  -  Status: "+getStatus());
    }

}
