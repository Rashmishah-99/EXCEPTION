class StudentProfile {  
    private String sname;   
    private int sem;       
    private String city;   
    private String branch;  

     
    public StudentProfile(String sname, int sem, String city, String branch) {  
        this.sname = sname;  
        this.sem = sem;  
        this.city = city;  
        this.branch = branch;  
    }  

  
    public String getName() {  
        return sname;  
    }  

    public int getSem() {  
        return sem;  
    }  

    public String getCity() {  
        return city;  
    }  

    public String getBranch() {  
        return branch;  
    }  
}  

class Student {  
    private StudentProfile student1;  
    private StudentProfile student2;  

      
     Student() {  
        student1 = new StudentProfile("Rashmi", 4, "Rajkot", "Computer Science");  
        student2 = new StudentProfile("Kajal", 6, "Banglore", "Mechanical Engineering");  
    }  

    
     void displayStudentDetails() {  
        System.out.println("Student 1:");  
        System.out.println("Name: " + student1.getName());  
        System.out.println("Semester: " + student1.getSem());  
        System.out.println("City: " + student1.getCity());  
        System.out.println("Branch: " + student1.getBranch());  
         

        System.out.println("Student 2:");  
        System.out.println("Name: " + student2.getName());  
        System.out.println("Semester: " + student2.getSem());  
        System.out.println("City: " + student2.getCity());  
        System.out.println("Branch: " + student2.getBranch());  
    }  
}  

 class Profile {  
    public static void main(String s[] ) {  
        Student s1 = new Student();  
        s1.displayStudentDetails();  
    }  
}