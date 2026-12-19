class Student 
{
    String name;
    int roll;
    int age;
    double cgpa;

    Student(String name,int roll,int age,double cgpa)
    {
        this.name=name;
        this.roll=roll;
        this.age=age;
        this.cgpa=cgpa;
    }
    void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Roll: "+roll);
        System.out.println("Age: "+age);
        System.out.println("Cgpa: "+cgpa);
    }
    public static void main(String[] args) 
    {
        Student s1=new Student("abc",1,20,8.5);
        Student s2=new Student("def",2,21,8.9);
        Student s3=new Student("ghi",3,20,9.8);
        s1.display();
        s2.display();
        s3.display();   
    }
}