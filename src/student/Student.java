package student;

public class Student{
    private String name;
    private int studentId;
    private int grade;

    public Student(String name,int studentId,int grade){
        this.name=name;
        this.studentId=studentId;
        this.grade=grade;
    }
    public void displayInfo(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+studentId);
        System.out.println("Grade:"+grade);
    }
    public void uptadeGrade(int newGrade){
        this.grade=newGrade;
    }
    public boolean isPassed(){
        return grade >=50;
        }
        public String getStudentStatus(){
        if(isPassed()){
            return "Passed";
        }else {
            return "Failed";
        }
    }
    }





