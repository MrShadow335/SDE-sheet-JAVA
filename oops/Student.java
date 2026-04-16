
class Student {
    String name;
    int roll;

    Student(){
        
    }
    Student(String name){
        this.name=name;
    }
    Student(int roll){
        this.roll=roll;
    }
    Student(String name,int roll){
        this.name=name;
        this.roll=roll;
    }
    public static void main(String args[]){
        Student s1 = new Student();
        Student s2 = new Student("Abhishek");
        Student s3 = new Student(123);
        Student s4 = new Student("Abhishek",123);
        System.out.println(s2.name);
        System.out.println(s4.name);
        System.out.println(s4.roll);
    
    }
}