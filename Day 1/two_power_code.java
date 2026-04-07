
public class two_power_code {
    public static void main(String[] args){
        for(int i = 9; i >= 1; i--){
            System.out.print((int)Math.pow(2, i) + " ");   //writing int because math.pow gives double as output and we want to print it as an integer
        }
    }
}