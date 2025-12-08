package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        // Создаём объект
        автомобиль car = new автомобиль();

        // Запрашиваем название
        System.out.print("Введите название: ");
        String name = scanner.nextLine();
        car.setName(name);

        // Запрашиваем значение мощность двигателя
        System.out.print("Введите  мощность двигателя: ");
        String engine_power = scanner.nextLine();
        car.setEngine_power(Integer.parseInt(engine_power));

        // Запрашиваем значение тип кузова
        System.out.print("Введите тип кузова: ");
        String body_type = scanner.nextLine();
        car.setBody_type(body_type);

        // Запрашиваем значение максимальная скорость
        System.out.print("Введите максимальная скорость: ");
        String Maximum_speed = scanner.nextLine();
        car.setMaximum_speed(Integer.parseInt(Maximum_speed));

        // Запрашиваем значение цвет
        System.out.print("Введите цвет: ");
        String color = scanner.nextLine();
        car.setColor(color);

        // Логика выводимых звуков
        System.out.print("\nЗвук машины: ");
        if (car.getMaximum_speed(Maximum_speed) < 100) {
            car.bip();
        } else if (car.getMaximum_speed(Maximum_speed) <= 200 ) {
            car.vrum();
        } else {
            car.vuuu();
        }



    }

}