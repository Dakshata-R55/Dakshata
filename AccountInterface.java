package BankingApp;

public interface AccountInterface {
    int getAccno();
    int getDeposit();
    int getWithdraw();
   int getbal();
    String getOwnName();
    void setAccno(int accno);
    void setDeposit(int depamt);
    void setWithdraw(int withdraw);
    void setOwnName(String ownname);


}
