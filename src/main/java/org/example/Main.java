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
        //car.setName(String name);

        // Запрашиваем значение мощность двигателя
        System.out.print("Введите  мощность двигателя: ");
        String engine_power = scanner.nextLine();
        //car.setEngine_power(int engine_power);

        // Запрашиваем значение тип кузова
        System.out.print("Введите тип кузова: ");
        String body_type = scanner.nextLine();
        //car.setBody_type(String body_type));

        // Запрашиваем значение максимальная скорость
        System.out.print("Введите максимальная скорость: ");
        String maximum_speed = scanner.nextLine();
        //int maximumSpeed = car.maximum_speed;

        // Запрашиваем значение цвет
        System.out.print("Введите цвет: ");
        String color = scanner.nextLine();
        //car.setColor(String color);


        // Логика выводимых звуков
        System.out.print("\nЗвук машины: ");
        if (car.getMaximum_speed() < 100) {
            car.bip();
        } else if (car.getMaximum_speed() <= 200) {
            car.vrum();
        } else {
            car.vuuu();
        }



    }

}