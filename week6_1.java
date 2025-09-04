import java.util.*;
class InvalidVoterException extends Exception{
    
}
public class week6_1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        try{
            if (age < 18) {
                throw new InvalidVoterException();
            }
        }
        catch(InvalidVoterException e){
            System.out.println(e);
        }
    }
}
