package busrev;

public class bus {
     private int busno;
     private boolean AC;
    private int capacity;
    
   bus(int busno,boolean Ac,int capacity) {
    this.busno=busno;
    this.AC=Ac;
    this.capacity=capacity;
    

   }
   public int getCapacity() {
       return capacity;
   }
   public void setCapacity(int capacity) {
       this.capacity = capacity;
   }
   public int getBusno() {
       return busno;
   }
   
   public boolean isAC() {
       return AC;
   }
   public void setAC(boolean aC) {
       AC = aC;
   }
   public void displaybusInfo(){
    System.out.println("Bus no"+busno+"AC"+AC+"Total capacity"+capacity);
   }

    
}
