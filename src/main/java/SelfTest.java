final class SelfTest {
    private SelfTest() {
    }

    static void run(Catalog catalog) {
        System.out.println("1) Записей в начале: " + catalog.size());
        System.out.println("2) Добавили: " + result(() ->
                catalog.add("Проза", "Чехов", "Вишнёвый сад", "1904")) + "; записей: " + catalog.size());
        System.out.println("3) Изменили запись 3: " + result(() ->
                catalog.update(3, "Детектив", "Кристи", "Десять негритят", "1939")) + "; строка: " + catalog.get(3));
        System.out.println("4) Удалили запись 0: " + result(() ->
                catalog.remove(0)) + "; записей: " + catalog.size() + "; первая: " + catalog.get(0));
        System.out.println("5) Выдали запись 1: " + result(() ->
                catalog.setIssued(1, true)) + "; строка: " + catalog.get(1));
        System.out.println("6) Вернули запись 1: " + result(() ->
                catalog.setIssued(1, false)) + "; строка: " + catalog.get(1));
        System.out.println("7) Пустое название: " + result(() ->
                catalog.add("Проза", "Чехов", "", "1904")) + "; записей: " + catalog.size());
        System.out.println("8) Удаление без выбора: " + result(() ->
                catalog.remove(-1)) + "; записей: " + catalog.size());
        System.out.println("9) Год не число: " + result(() ->
                catalog.add("Проза", "Чехов", "Вишнёвый сад", "текст")) + "; записей: " + catalog.size());
    }

    private static String result(Runnable action) {
        try {
            action.run();
            return "успех";
        } catch (IllegalArgumentException exception) {
            return "отказ — " + exception.getMessage();
        }
    }
}
