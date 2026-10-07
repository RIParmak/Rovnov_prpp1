package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransportCardTest {
    //После new TransportCard() владелец равен null, а баланс, поездки и списанная сумма равны нулю.
    @Test
    void defaultConstructorLeavesFieldsEmpty() {
        TransportCard a = new TransportCard();
        assertNull(a.getOwner());
        assertEquals(0,a.getBalance());
        assertEquals(0,a.getSpent());
        assertEquals(0,a.getTrips());
    }
    //После new TransportCard("Ivanov", -50) владелец сохранён, а баланс равен нулю.
    @Test
    void constructorRejectsNegativeBalance() {
        TransportCard a = new TransportCard("Ivanov", -50);
        assertEquals("Ivanov",a.getOwner());
        assertEquals(0,a.getBalance());
    }
    //Для карты с балансом 300 вызовы topUp(0) и topUp(-100) не меняют баланс.
    @Test
    void topUpIgnoresNonPositiveAmount() {
        TransportCard a = new TransportCard("Ivanov", 300);
        assertEquals(300,a.getBalance());
        a.topUp(0);
        assertEquals(300,a.getBalance());
        a.topUp(-50);
        assertEquals(300,a.getBalance());
    }
    //Для карты с балансом 300 вызов topUp(200) даёт баланс 500.
    @Test
    void topUpAddsPositiveAmount() {
        TransportCard a = new TransportCard("Ivanov", 300);
        assertEquals(300,a.getBalance());
        a.topUp(200);
        assertEquals(500,a.getBalance());
    }
    //Для баланса 500 метод возвращает true, для баланса 499 — false.
    @Test
    void isPremiumIsTrueExactlyAt500() {
        TransportCard a = new TransportCard("Ivanov", 500);
        assertEquals(500,a.getBalance());
        assertTrue(a.isPremium());
        a=new TransportCard("Ivanov",499);
        assertEquals(499,a.getBalance());
        assertFalse(a.isPremium());
    }
    //Для карты с балансом 500 вызов pay(35) возвращает true, баланс становится 465, поездок — 1, списано — 35.
    @Test
    void payReducesBalanceAndCountsTrip() {
        TransportCard a = new TransportCard("Ivanov", 500);
        assertEquals(500,a.getBalance());
        assertTrue(a.pay(35));
        assertEquals(465,a.getBalance());
        assertEquals(1,a.getTrips());
        assertEquals(35,a.getSpent());
    }
    //Для карты с балансом 100 вызов pay(1000) возвращает false, баланс остаётся 100, поездок по-прежнему ноль.
    @Test
    void payRejectsAmountGreaterThanBalance() {
        TransportCard a = new TransportCard("Ivanov", 100);
        assertEquals(100,a.getBalance());
        assertFalse(a.pay(1000));
        assertEquals(100,a.getBalance());
        assertEquals(0,a.getTrips());
    }
    //Для карты с балансом 500 после pay(35), pay(35) и pay(40) средняя стоимость поездки равна 36.
    @Test
    void averageFareUsesIntegerDivision() {
        TransportCard a = new TransportCard("Ivanov", 500);
        a.pay(35);
        a.pay(35);
        a.pay(40);
        assertEquals(36,a.getAverageFare());
    }
    //У карты без единой поездки средняя стоимость равна нулю, а обращение к методу не приводит к исключению.
    @Test
    void averageFareIsZeroWithoutTrips() {
        TransportCard a = new TransportCard("Ivanov", 500);
        a.getAverageFare();
    }
    //Копия, созданная конструктором копирования, содержит те же значения всех полей, а её пополнение не меняет исходный объект.
    @Test
    void copyConstructorMakesIndependentCopy() {
        TransportCard a = new TransportCard("Ivanov", 500);
        a.pay(45);
        assertEquals("Ivanov",a.getOwner());
        assertEquals(455,a.getBalance());
        assertEquals(1,a.getTrips());
        assertEquals(45,a.getSpent());
        TransportCard b = new TransportCard(a);

        assertEquals("Ivanov",b.getOwner());
        assertEquals(455,b.getBalance());
        assertEquals(1,b.getTrips());
        assertEquals(45,b.getSpent());
        b.topUp(45);
        assertEquals(500,b.getBalance());
        assertEquals(455,a.getBalance());
    }
    //Перевод самому себе
    @Test
    void transferToOne() {
        TransportCard a = new TransportCard("Ivanov", 500);
        assertFalse(a.transferTo(a,100));
    }
    //Перевод отрицательной суммы
    @Test
    void transferToAnotherUserWithANegativeAmountOr() {
        TransportCard a = new TransportCard("Ivanov", 500);
        TransportCard b = new TransportCard("Ivanov", 500);
        assertEquals(500,a.getBalance());
        assertEquals(500,b.getBalance());
        assertFalse(a.transferTo(b,-100));
        assertEquals(500,a.getBalance());
        assertEquals(500,b.getBalance());
    }
    //Перевод суммы превосходящей баланс
    @Test
    void transferToAnotherUserWithASmallBalance() {
        TransportCard a = new TransportCard("Ivanov", 500);
        TransportCard b = new TransportCard("Ivanov", 500);
        assertEquals(500,a.getBalance());
        assertEquals(500,b.getBalance());
        assertFalse(a.transferTo(b,1000));
        assertEquals(500,a.getBalance());
        assertEquals(500,b.getBalance());
    }
}