package BankingApp;

public class Main {
    public static void main(String args[]) {
        User user = new User();
        User user1 = new User();

        SavAccInt savacc = new SavingAccount();
        CurAccInt curacc =new CurrentAccount();



        user.setName("Ram");
        user.setAcctyp("saving");
        user.setDepamt(10000);
        user.setAccno(345678);
        user.setWithdraw(100);

        user1.setName("Priya");
        user1.setAcctyp("current");
        user1.setDepamt(20000);
        user1.setAccno(345678);
        user1.setWithdraw(2000);

        savacc.setOwnName(user.getName());
        savacc.setAccno(user.getAccno());

        savacc.setDeposit(user.depAmt());
        savacc.setWithdraw(user.getWithdraw());

        curacc.setOwnName(user1.getName());
        curacc.setAccno(user1.getAccno());

        curacc.setDeposit(user1.depAmt());
        curacc.setWithdraw(user1.getWithdraw());

        if (user.getAcctyp().equals("saving")) {
            System.out.println("USER :"+user.getAcctyp());
            System.out.println(savacc.getDeposit());
            savacc.setDeposit(100);
            savacc.setWithdraw((1000));
            System.out.println(savacc.getbal());
            savacc.fixedDeposit();

        }  if (user1.getAcctyp().equals("current")) {
            System.out.println(user1.getAcctyp());
            System.out.println(curacc.getDeposit());
            System.out.println(curacc.getbal());
            curacc.enableOverdraft();

        }
    }
}
