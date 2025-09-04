import java.util.Scanner;
interface ATM {
    void withdraw(int amt);
    void deposit(int amt);
    void balenquiry();
    void resetpin();
}

class HDFC implements ATM {
    int accno;
    String name;
    double bal;
    int pin;

    // Constructor
    public HDFC(int accno, String name, double bal, int pin) {
        this.accno = accno;
        this.name = name;
        this.bal = bal;
        this.pin = pin;
    }

    public void withdraw(int amt) {
        if (bal >= amt) {
            bal -= amt;
            System.out.println("Withdrawal successful. Current Balance: " + bal);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void deposit(int amt) {
        bal += amt;
        System.out.println("Deposit successful. Current Balance: " + bal);
    }

    public void balenquiry() {
        System.out.println("Current Balance: " + bal);
    }

    public void resetpin() {
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter the current pin");
       
        int curpin=sc.nextInt();
       
        if(curpin==pin){
           System.out.println("Enter the new pin");
           
           pin=sc.nextInt();
           
           System.out.println("pinchange is successfull");
        }
        else{
           
           System.out.println("pin is incorrect");
       }
       
      
  } 
}


class week5 {
    public static void main(String args[]) {
        ATM hd = new HDFC(1000, "dharun", 10000, 6042);
        hd.withdraw(1000);
        hd.deposit(500);
        hd.balenquiry();
        hd.resetpin();
    }
}
