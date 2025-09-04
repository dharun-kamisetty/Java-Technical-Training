
import java.util.*;

public class week6 {
    public static void main(String args[]){
            Scanner sc = new Scanner(System.in);

            int a = sc.nextInt();
            int b = sc.nextInt();
            try{
                int c = a/b;
                String s = null;
                System.out.println(s.length());

                System.out.println(c);
            }
            catch(ArithmeticException e){
                System.out.println(e);
            }
            catch(NullPointerException e){
                System.out.println(e);
            }
            System.out.println("Hello");
    }
}
