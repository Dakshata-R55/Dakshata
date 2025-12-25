package BankingApp;

public class CurrentAccount extends Account implements CurAccInt {
   public void enableOverdraft(){
        System.out.println("overdraft enabled");
    }
}
