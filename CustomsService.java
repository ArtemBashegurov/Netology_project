package lesson_1_2.ru.netology.service;

public class CustomsService {
    static final int SOME_FIELD_NAME = 100;

    public static int calculateCustoms(int price, int weight) {
        return (price / 100) + (weight * SOME_FIELD_NAME);
    }
}
