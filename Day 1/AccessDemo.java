public class AccessDemo {

    int age = 36; //default

    public String name = "demo";
    private float percentage = 76.65f;
    protected char grade = 'b';
    static String language="Java";

    public static void main(String[] args){
        AccessDemo aa=new AccessDemo();
        System.out.println("I am learning "+language);
        System.out.println("my age is"+aa.age);
        System.out.println("I scored"+aa.percentage);
        System.out.println("My grade is "+aa.grade);
        System.out.println("My name is "+aa.name);
    }



    
}
