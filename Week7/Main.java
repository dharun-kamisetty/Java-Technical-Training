package Week7;
class Thread1 extends Thread{
    
    
    public void run(){
        
        for(int i=1;i<=10;i++){
            
            
            if(i==3){
                
                try{
                
                Thread.sleep(7000);
                }
                
                catch(InterruptedException e){
                    
                    System.out.println(e);
                }
            }
            
            System.out.println("hello");
        }
    }
    
    
}


class Thread2 extends Thread{
    
    
    
    public void run(){
        
        for(int i=1;i<=5;i++){
            
            System.out.println("hey");
        }
    }
    
}
class Thread3 extends Thread{
    
    
    
    public void run(){
        
        for(int i=1;i<=5;i++){
            
            System.out.println("bye");
        }
    }
    
}


public class Main
{
	public static void main(String[] args) {
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
        Thread3 t3=new Thread3();
		
		t1.start();
		
		t2.start();
		
        try{
		
		 t2.join(5000);
		}
		
		catch(InterruptedException e){
	
		    System.out.println(e);
		}
		t3.start();
		
		
	}
}