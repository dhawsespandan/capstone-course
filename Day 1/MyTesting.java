public class MyTesting  extends AccessDemo{
    public static void main(String[] args){
        AccessDemo z=new AccessDemo();
        System.out.println("This is my testing class");
        System.out.println(z.name); //default not visible
        //create object of child class to access the protected variables
        MyTesting xyz=new MyTesting();
        System.out.println(xyz.grade);
        


    }
    
}
