public class TestAccess {
    public static void main(String args[]){
        AccessDemo x=new AccessDemo();
        System.out.println("This is test access");
        System.out.println(x.age);
        System.out.println(x.name);
        System.out.println(x.grade);
        //System.out.println(x.percentage);  //this is private so cannot be accessed here
        


    }
    
}
