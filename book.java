package busrev;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class book {
    Scanner sc= new Scanner(System.in);
    String Passgername;
    int Busno;
    Date date;
    book(){
        System.out.println("Enter passger name:");
        Passgername=sc.nextLine();
        System.out.println("Enter bus no:");
        Busno=sc.nextInt();
        sc.nextLine();
         System.out.println("Enter your date: dd-mm-yyyy");
        String dateinput=sc.nextLine();
        SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");

         try {
            date=dateFormat.parse(dateinput);
        } catch (ParseException e) {
           
            e.printStackTrace();
        }
    }
    public boolean isAvailable(ArrayList<book>karan,ArrayList<bus>buses){
        int capacity=0;
       for(bus Bus:buses ) {
          if(Bus.getBusno()==Busno){
            capacity=Bus.getCapacity();
        break;
       }
    }
       int booked=0;
       for(book b:karan){
        if(b.Busno == Busno&& date.equals(date)){
            booked++;
        }
       }
       return booked<capacity;
    }
      
    
}
