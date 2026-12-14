package ru.epishin.main;

import ru.epishin.weapon.Pistol;
import ru.epishin.weapon.PistolWeapon;
import ru.epishin.weapon.MachineGun;
import ru.epishin.people.Name;
import ru.epishin.people.Shooter;
import ru.epishin.contacts.TelefonnySpravochnik;
import ru.epishin.geometry.Point;


import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {

    public static void main(String[] args) {

        taskPistol();
        //taskName();
        //taskSpravochnik();
        //taskMachineGun();
        //taskPistolWeapon();
        //taskShooter();
        taskPointEquals();
        //taskPower(args);

    }

    // Задание 1.5 — Пистолет
    public static void taskPistol() {
        System.out.println("\nЗадание 1.5");

        Pistol ss = new Pistol(7, 0);

        ss.reset(3);

        for (int i = 0; i < 5; i++) {
            ss.shoot();
        }

        ss.reset(8);

        for (int i = 0; i < 2; i++) {
            ss.shoot();
        }

        ss.emptyAmmo();
        ss.shoot();
    }

    // Задание 1.7 — Имя
    public static void taskName() {
        System.out.println("\nЗадание 1.7");

        Name name = new Name("Иван", null, null);

        System.out.println(name);
    }

    // Задание 2.3 — Телефонный справочник
    public static void taskSpravochnik() {
        System.out.println("\nЗадание 2.3");

        TelefonnySpravochnik spr = new TelefonnySpravochnik();

        spr.add("89003337788", "Вася");
        spr.add("89004445566", "Петя");
        spr.add("89005556677", "Иван");

        System.out.println("Справочник:");
        System.out.println(spr);

        System.out.println("Телефон Васи: " + spr.getPhone("Вася"));

        System.out.println("Есть ли Вася: " + spr.containsName("Вася"));
        System.out.println("Есть ли телефон: " + spr.containsPhone("89004445566"));

        System.out.println("Количество контактов: " + spr.size());

        System.out.println("Все пары:");
        for (String s : spr.getAllPairs()) {
            System.out.println(s);
        }

        System.out.println("Все телефоны:");
        for (String s : spr.getAllPhones()) {
            System.out.println(s);
        }

        System.out.println("Все имена:");
        for (String s : spr.getAllNames()) {
            System.out.println(s);
        }

        System.out.println("Имена на букву И:");
        for (String s : spr.findNamesByPrefix("И")) {
            System.out.println(s);
        }

        System.out.println("Удаляем Петю:");
        spr.remove("Петя");

        System.out.println(spr);

        System.out.println("Меняем телефон Васи:");
        System.out.println("Старый телефон: " +
                spr.add("89001112233", "Вася"));

        System.out.println(spr);
    }

    // Задание 3.4 — Автомат
    public static void taskMachineGun() {
        System.out.println("\nЗадание 3.4 — Автомат");

        MachineGun gun = new MachineGun(30, 3);

        System.out.println("Скорострельность: " + gun.getRate());

        System.out.println("Заряжаем 10 патронов:");
        gun.reset(10);

        System.out.println("Один вызов стрельбы:");
        gun.shoot();

        System.out.println("Стрельба в течение 2 секунд:");
        gun.shoot(2);

        System.out.println("Осталось патронов: " + gun.getAmmo());
    }

    // Дополнительная реализация — PistolWeapon
    public static void taskPistolWeapon() {
        System.out.println("\nPistolWeapon — наследование от Weapon");

        PistolWeapon pistol = new PistolWeapon(7, 5);

        System.out.println("Максимальная вместимость: " + pistol.getMaxAmmo());
        System.out.println("Патронов в магазине: " + pistol.getAmmoCount());

        System.out.println("\nСтреляем:");
        pistol.shoot();
        pistol.shoot();

        System.out.println("Осталось патронов: " + pistol.getAmmoCount());

        System.out.println("\nЗаряжаем 5 патронов:");
        int ost = pistol.reset(5);

        System.out.println("Лишние патроны: " + ost);
        System.out.println("Патронов в магазине: " + pistol.getAmmoCount());

        System.out.println("\nРазряжаем пистолет:");
        int returned = pistol.emptyAmmo();

        System.out.println("Извлечено патронов: " + returned);
        System.out.println("Пистолет заряжен: " + pistol.isLoaded());
    }

    // Задание — Лучший стрелок
    public static void taskShooter() {
        System.out.println("\nЗадание — Лучший стрелок");

        Shooter shooter1 = new Shooter("Иван");

        Shooter shooter2 = new Shooter("Пётр");
        shooter2.setWeapon(new PistolWeapon(7, 5));

        Shooter shooter3 = new Shooter("Алексей");
        shooter3.setWeapon(new MachineGun(30, 3));

        shooter1.shoot();
        shooter2.shoot();
        shooter3.shoot();
    }

    // Задание 6 — Сравнение точек
    public static void taskPointEquals() {
        System.out.println("\nЗадание 6 — Сравнение точек");

        Point p1 = new Point(3, 5);
        Point p2 = new Point(25, 6);
        Point p3 = new Point(7, 8);
        Point p4 = new Point(3, 5);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("Первая и вторая точки равны: " + p1.equals(p2));
        System.out.println("Первая и четвёртая точки равны: " + p1.equals(p4));
    }


    // Задание 7.3 — Возведение в степень
    public static double power(String x, String y) {
        int a = parseInt(x);
        int b = parseInt(y);

        return pow(a, b);
    }

    public static void taskPower(String[] args) {
        System.out.println("\nЗадание 7.3 — Возведение в степень");

        if (args.length < 2) {
            System.out.println("Передайте два числа X и Y через аргументы запуска");
            return;
        }

        try {
            double result = power(args[0], args[1]);

            System.out.println(args[0] + " в степени " + args[1] + " = " + result);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: необходимо передать целые числа");
        }
    }

}