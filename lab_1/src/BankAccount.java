public class BankAccount {
    private String owner;
    private double balance;
    public BankAccount(String _owner,double _balance) {
        owner = _owner;
        if (_balance < 0){ System.out.println("Неверное значение баланса");
            balance=0;
        }
        else {
            balance = _balance;
        }
    }
    public double getBalance() {
        return balance;
    }
    public String getOwner() {
        return owner;
    }
    public void setBalance(double balance) {
        if (balance<0)System.out.println("Ошибка: Неверное значение баланса");
        else this.balance = balance;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public void deposit(double amount){
        if(amount<=0) System.out.println("Ошибка: Неверное значение пополнения");
        if (balance<0) System.out.println("Ошибка: Неверное значение баланса");
        if(balance>=0&&amount>0) balance+=amount;
    }
    public void withderaw(double amount){
        if(balance<0) System.out.println("Ошибка: Неверное значение баланса");
        if(amount<=0) System.out.println("Ошибка: Неверное значение списания");
        if(balance>=0&&amount>0)
            if(balance-amount<0)
                System.out.println("Ошибка: Недостаточно средств");
            else balance-=amount;
    }
    public  boolean isRich(){
        return balance>100000;
    }
}
