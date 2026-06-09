import java.util.Scanner;

interface Calculator {
    void addition( int a,int b);
    Void multiplication(int a,int b); }
 class  Sum implements Calculation {
      
    public void add(int a,int b ){
        System.out.println("Addition"+(a+b));
    }
    public void muly ( int a, int b){
      System.out.println("Multiplication"+(a*b));
    }
       public class moreeclass {

        public static void main(String[] args) {
          
        }
            Scanner sc = new Scanner(System.in);
             
            int x = sc.nextInt();
            int y = sc.nextInt();
        

      Calculator Sum = new Sum();
          Sum.add(x,y);
            


        }

      


      

        }
        


            
        

      

    }
    



    





    
}
