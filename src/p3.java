// Q.3)Create a washing machine class with methods as switchOn, acceptClothes, acceptDetergent, switchOff.
// acceptClothes accepts the noofClothes as argument & returns the no of Clothes.
class washing_machine{
   int  no_of_clothes;
   washing_machine(int no_of_clothes){
    this.no_of_clothes=no_of_clothes;
   }
    void Switch_on(){
        System.out.println("waching machine is ON");
    }
    int  Accept_clothes( int no_of_clothes){
        //  System.out.println("waching machine Accepts clothes");
        return no_of_clothes;
     

    }
    void  acceptDetergent(){
         System.out.println("waching machine Accepts detergent ");
    }
  
}
public class p3 {
    public static void main(String[] args) {
        System.out.println("PURPOSE OF WASHING MACHINE");
          System.out.println("--------------------------------------------------");
          washing_machine wm = new washing_machine(40);
        wm.Accept_clothes(40);
        System.out.println("no of clothes are "+wm.Accept_clothes(40));
         wm.Switch_on();
         wm.acceptDetergent();
    
    }
}
