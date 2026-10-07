package org.example;

public class TransportCard {
    private String owner; //Фамилия владельца карты
    private int balance; //Текущий баланс в рублях
    private int trips; //Количество совершённых поездок
    private int spent; //Суммарно списано с карты за все поездки

    //Без параметров. Тело пустое: все поля остаются со значениями по умолчанию.
    public TransportCard() {
    }

    //Полю owner значение параметра присваивается всегда. Полю balance значение присваивается только если параметр строго больше нуля; иначе баланс остаётся нулевым.
    public TransportCard(String owner, int balance) {
        this.owner = owner;
        if (balance > 0)
            this.balance = balance;
        else
            this.balance = 0;
    }

    //Конструктор копирования: переносит в создаваемый объект значения всех четырёх полей объекта other. Полученный объект должен быть полностью независим от исходного.
    public TransportCard(TransportCard other) {
        owner = other.owner;
        balance = other.balance;
        trips = other.trips;
        spent = other.spent;
    }

    //Возвращает владельца.
    public String getOwner() {
        return owner;
    }

    //Возвращает баланс.
    public int getBalance() {
        return balance;
    }

    //Возвращает количество поездок.
    public int getTrips() {
        return trips;
    }

    //Возвращает суммарно списанную сумму.
    public int getSpent() {
        return spent;
    }

    //Пополнение. Если amount строго больше нуля — увеличивает баланс на эту сумму. Иначе не делает ничего: баланс остаётся прежним.
    public void topUp(int amount) {
        if (amount > 0)
            balance += amount;
    }
    //Оплата поездки. Если fare меньше либо равен нулю или превышает текущий баланс — метод возвращает false и не меняет ни одного поля. Иначе уменьшает баланс на fare, увеличивает spent на fare, увеличивает trips на единицу и возвращает true.
    boolean pay(int fare) {
        if(fare<=0||fare>balance) return false;
        balance-=fare;
        spent+=fare;
        trips++;
        return true;
    }
    //Возвращает true, если баланс составляет не менее 500 рублей, и false иначе. Метод только возвращает значение и ничего не печатает.
    boolean isPremium() {
        if (balance<500)
            return false;
        return true;
    }
    //Средняя стоимость поездки. Если поездок нет — возвращает 0. Иначе возвращает результат деления spent на trips как целочисленного деления.
    int getAverageFare() {
        if(trips!=0)
            return spent/trips;
        return 0;
    }
    /*
        При делении spent/trips всегда бы происходило целочисленное деление, как операция с 2 целыми числами. При таком делении теряется остаток.
        В таком случае по средней стоимости поездки и количеству поездок, невозможно восстановить потраченные средства за все поездки, при большем количестве поездок важно более точное значение
        double getAverageFare() {
            if (trips != 0)
                return (double) spent / trips;
            return 0.0;
        }
    */
    public boolean transferTo(TransportCard other, int amount){
        if(amount<=0||amount>balance||other==this)return false;
        balance-=amount;
        other.balance+=amount;
        return true;
    }
}