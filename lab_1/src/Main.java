
public class Main {
    public static void main(String[] args) {
        System.out.println("Тесты. Часть 1");

        System.out.println("Сложение: 7+2=" + MathOperations.add(7, 2));
        System.out.println("Вычитание: 7-2=" + MathOperations.subtract(7, 2));
        System.out.println("Умножение: 7*2=" + MathOperations.multiply(7, 2));
        System.out.println("Деление: 7/2=" + MathOperations.divide(7, 2));

        System.out.println("Нахождение максимального значения: 6 и 5. Максимальное: " + MathOperations.findMax(6, 5));
        System.out.println("Нахождение максимального значения: 3 и 4. Максимальное: " + MathOperations.findMax(3, 4));

        System.out.println("Нахождение площади квадрата со стороной 5. Площадь = " + MathOperations.squareArea(5));
        System.out.println("Нахождение периметра квадрата со стороной 5. Периметр = " + MathOperations.squarePerimetr(5));

        System.out.println("Нахождение гипотенузы прямоугольного треугольника со сторонами 3 и 4. Гипотенуза = "+MathOperations.findHypotenuse(3,4));
        System.out.println("Нахождение гипотенузы прямоугольного треугольника со сторонами 5 и 12. Гипотенуза = "+MathOperations.findHypotenuse(5,12));

        System.out.println("Нахождение процента числа 25 от общего значения 200. Результат: "+MathOperations.calculatePercentage(25,200));
        System.out.println("Нахождение процента числа 369 от общего значения 1000. Результат: "+MathOperations.calculatePercentage(369,1000));

        System.out.println("Тесты. Часть 2");

        BankAccount first = new BankAccount("Артём",67);
        System.out.println("Имя: "+first.getOwner());
        System.out.println("Баланс: "+first.getBalance());
        System.out.println("Смена имени и баланса на Пётр 34");
        first.setOwner("Пётр");
        first.setBalance(34);

        System.out.println("Имя: "+first.getOwner()+", баланс: "+first.getBalance()+", баланс больше 100000? "+first.isRich());

        first.deposit(100000);
        System.out.println("Увеличение баланса на 100000 ");
        System.out.println("Имя: "+first.getOwner()+", баланс: "+first.getBalance()+", баланс больше 100000? "+first.isRich());

        first.withderaw(100);
        System.out.println("Уменьшение баланса на 100 ");
        System.out.println("Имя: "+first.getOwner()+", баланс: "+first.getBalance()+", баланс больше 100000? "+first.isRich());

        System.out.println("Попытка создать пользователя с отрицательным счётом(Счёт будет равен 0)");
        BankAccount second = new BankAccount("Артём",-67);
        System.out.println("Попытка вычесть слишком много");
        second.withderaw(1);
        System.out.println("Попытка вычесть отрицательную сумму");
        second.withderaw(-1);
        System.out.println("Попытка прибавить отрицательную сумму");
        second.deposit(-1);
    }
}
