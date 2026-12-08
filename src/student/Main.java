package student;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student("Mehemmed",101,85);
        Student student2 = new Student("Vusal",102,45);
        student1.displayInfo();
        student2.displayInfo();
        if (student1.isPassed()){
            System.out.println("Mehemmed:Passed");
        }else{
            System.out.println("Mehemmed;Failed");
        }
        if(student2.isPassed()){
            System.out.println("Vusal:passed");
        }else{
            System.out.println("Vusal:Failed");
        }
        student1.uptadeGrade(90);
        student2.uptadeGrade(65);
        student1.displayInfo();
        if (student1.isPassed()){
            System.out.println("Passed");
        }else{
            System.out.println("Failed");
        }
    }

}

