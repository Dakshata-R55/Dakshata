package BankingApp;

public abstract class Account implements AccountInterface {
    private int accno;
    private String ownname;
    private int bal=0;
    private int deposit;
    private int withdraw;


    public int getAccno(){
        return accno;
    }public int getDeposit(){
        return deposit;
    }
    public int getWithdraw(){
        return withdraw;
    }
    public String getOwnName(){
        return this.ownname;
    }
    public void setAccno(int accno){
        this.accno=accno;
    }public void setDeposit(int depamt){
        this.deposit=depamt;
        this.bal=this.bal+this.deposit;
    }


    public void setWithdraw(int withdraw) {
        if (withdraw<this.bal) {
            this.withdraw = withdraw;
            this.withdraw = this.bal - this.withdraw;
        } else {
            System.out.println("not enough amount in your account");
        }
    }

    public void setOwnName(String ownname){
        this.ownname=ownname;
    }
    public int getbal(){
        return this.bal;
    }
}
