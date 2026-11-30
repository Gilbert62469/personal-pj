import java.util.Scanner;
public class bank{
    static Scanner scanner=new Scanner(System.in);
    
      static   double balance=1000;
       static  double withdrawl;
       static  double showbalance;
       static  int choice;
       static  double deposit;
        
        public static void main(String[] args) {
        
       
        
        
    
        boolean isRunning=true;
        
        while(isRunning){
            System.out.println("1.Deposit");
             System.out.println("2.showBalance");
              System.out.println("3.withdrawl.");
              System.out.println("4.Exit");
            System.out.println("Enter your choice 1-4");
        choice =scanner.nextInt();
          switch(choice){
        case 1 : depositAmount();
        break;
        case 2 :showBalance(balance);
        break;
        case 3 :balance-= withdraw( balance);
        break;
        case 4 : isRunning=false;
        break;
        default: System.out.println("Invalid");
        }
    }
    
}
        static  double depositAmount(){
             double amount;
            System.out.println("Enter amount to deposit");
            amount= scanner.nextDouble();
            balance+=amount;
            System.out.println(balance);
            return balance;
        }


        
        static void showBalance(double balance){
            System.out.println("Your balance is :"+ balance);
        }
            
            static double withdraw(double balance){
                System.out.println("Enter amount to withdrawl");
                double amount;
                amount=scanner.nextDouble();
                if(amount>balance){
                    System.out.println("Insufficient amount");
                    return 0;
                }
                    else if(amount<0){
                        System.out.println("Amount can not be less than zero");
                        return 0;
                
                    }
                    else{
                        return amount;
                    }
                
                
        
            }

        
        
        
        
    





      

    
   
}
