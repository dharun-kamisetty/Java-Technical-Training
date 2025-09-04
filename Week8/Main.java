package Week8;

class BankAccount{
    
    
    int balance=1000;
    
   synchronized void withdraw(int amount){
        
        if(amount<=balance){
            
            int tempbal=balance-amount;
            try{
                
                Thread.sleep(4000);
            }
            catch(InterruptedException e){
                
                System.out.println(e);
            }
            
            balance=tempbal;
            System.out.println(balance);
            
        }
    }
}

class Thread1 extends Thread{
    
    BankAccount b;
    
    Thread1(BankAccount b){
        
        this.b=b;
    }
    
    public void run(){
        
        b.withdraw(500);
    }
}



class Thread2 extends Thread{
    
    BankAccount b;
    
    Thread2(BankAccount b){
        
        this.b=b;
    }
    
    public void run(){
        
        b.withdraw(500);
    }
}


public class Main
{
	public static void main(String[] args) {
		
		BankAccount b=new BankAccount();
		BankAccount b2=new BankAccount();
		
		Thread1 t1=new Thread1(b);
		
		Thread2 t2=new Thread2(b);
		
		t1.start();
		
		t2.start();
		
		
	}
}