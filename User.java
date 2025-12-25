package BankingApp;

public class User {
   private int accno;
    private    int depamt;
    private  int withdraw;
    private  String acctyp;
    private  String name;
    private int bal;

    public int getAccno(){
        return accno;
    }public int depAmt(){
        return depamt;
    }
    public int getWithdraw(){
        return withdraw;
    }public int getBal(){
        return bal;
    }
    public String getAcctyp(){
        return acctyp;
    }
    public String getName(){
        return name;
    }
public void setAccno(int accno){
        this.accno=accno;
}public void setDepamt(int depamt){
        this.depamt=depamt;
    }public void setWithdraw(int withdraw){
        this.withdraw=withdraw;
    }public void setBal(int bal){
        this.bal=bal;
    }public void setAcctyp(String acctyp){
        this.acctyp=acctyp;
    }public void setName(String name){
        this.name=name;
    }



}
