class AnuragUniversity{
    int rollno;
    String name;
    static String clgname;

    static void display(){
        System.out.println(clgname);
    }
}
public class Main2 {
    public static void main(String args[]){
        AnuragUniversity.clgname="Anurag";
        AnuragUniversity.display();

        AnuragUniversity ammadu = new AnuragUniversity();
        ammadu.rollno = 3;
        ammadu.name = "Amulya Gandhi Pagidimarri";
        ammadu.clgname = "cvsr";    
        System.out.println(ammadu.clgname);
    }
}
