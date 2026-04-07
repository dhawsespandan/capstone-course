public  class Family{
    public static void main(String args[]){
        Grandfather aa=new Grandfather();//creating object
        aa.read();//calling method
        Father ff=new Father();
        ff.write();
        //ff.read() will not work as this method is not in Father class

        //single level inheritance
        ff.read();

        //multi level inheritance
        Son ss=new Son();
        ss.useMobile();
        ss.write();
        ss.read();
        //so we can call all the methods of Father and Grandfather class using Son class object because of multi level inheritance
        
}
}