package busrev;
import java.util.Scanner;
import java.util.ArrayList;
public class busdemo {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         ArrayList<bus> buses = new ArrayList<bus>();
         ArrayList<book> karan=new ArrayList<book>();


        buses.add(new bus(3,true,45));
        buses.add(new bus(4,false,47));
        buses.add(new bus(5,true,48));
        buses.add(new bus(6,false,49));
    int user = 1;
    for(bus b:buses){
        b.displaybusInfo();
    }
    while(user == 1){
        
        if(user==1){
            book booking= new book();
            if(booking.isAvailable(karan,buses)){
                karan.add(booking);
                System.out.println("your booking is confimed");

            }
            else{
                System.out.println("sorry bus is full......");
            }
            System.out.print("Ener 1to Booking ADN Enter 2 exit :");
              user=sc.nextInt();

        }

    }
    System.out.println("Thankyou.........");
    sc.close();
}


    
}
