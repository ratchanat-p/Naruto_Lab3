package Project;

public class FizzBuzz {
    public String convert(int n){
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }
        return String.valueOf(n);
    }
}
