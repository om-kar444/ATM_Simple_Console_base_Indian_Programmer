import java.util.Scanner;

class ATM{
    private int balance = 12000; //Initial balance
    private final long correctPassword = 123456;
    
    //method to verify the password
    public boolean authenticate(long password){
        return password == correctPassword;
    }
    //method to display the menue
    public void displayMenue(){
        System.out.println("\n===========ATM MENUE============");
        System.out.println("1.Check the Balance");
         System.out.println("2.Deposite the Amount");
        System.out.println("3.Withdraw the amount");
        System.out.println("4.Exit");
        System.out.println("Enter your choice: ");
    }
    
    //method to check the balance
    public void checkBalance(){
        System.out.println("Your currrent balance is Rs:"+balance);
    }
    //method to deposite the amount
    public void deposite(int amount){
        if(amount<=0){
            System.out.println("Deposite amount must be greater than 0 ");
        }else{
            balance +=amount;
            System.out.println("Amount deposited successfully.");
            System.out.println("Updated balance: Rs" + balance);
        }
    }
    //Method to widraw amount
    public void withdraw(int amount){
        if(amount<=0){
            System.out.println("Withdrawl amount must be greater than 0 ");
        }else if(amount>balance){
            System.out.println("Insuffecient balance");
        }else{
            balance-=amount;
              System.out.println("Amount withdrawn successfully.");
            System.out.println("Remaining balance: Rs" + balance);
        }
    }
    
}
public class ATMApp{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      ATM atm = new ATM();
      
      System.out.println("===========Welcome to the Bank ATM=============");
      System.out.println("Entrr your password");
      long password=sc.nextLong();
      
      if(!atm.authenticate(password)){
          System.out.println("Invali oassword . Access Deied");
          sc.close();
          return;
      }
      int choice;
      do{
          atm. displayMenue();
          choice = sc.nextInt();
          
          
          switch(choice){
              case 1:
                  atm.checkBalance();
                  break;
                  
             case 2:
                 System.out.println("Enter amount to deposite: ");
                 int depositeAmount = sc.nextInt();
                 atm.deposite(depositeAmount);
                 break;
                 
            case 3:
                System.out.println("Enter the withdrawl amount:");
                int withdrawAmount = sc.nextInt();
                atm.withdraw(withdrawAmount);
                break;
                
            case 4:
                System.out.println("Thankyoue for using our ATM");
                break;
                
            default : System.out.println("Inalid choice , please enter the valid option");    
          }
      }
          while(choice !=4);
          sc.close();
      }
    }

