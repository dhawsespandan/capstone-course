//muiltple inheriantce is not supported in java but we can achieve it by using interface
//for implemets, we need to implement the unimplemented methods matlab function boduy likho of the interfaces
public class Son_ extends Mom implements Brother,Sister {
    public void dance(){
        System.out.println("I learnt dancing from brother");   //overriding the method of brother interface
    }

    public void sing(){
        System.out.println("My sister sings so sweet"); //overriding the method of sister interface

    }
    
}
