package ru.epishin.weapon;
public class MachineGun extends PistolWeapon {

    private final int rate;

    // Конструктор без параметров
    public MachineGun() {
        super(30, 0);
        rate = 30;
    }

    // Конструктор с указанием вместимости
    public MachineGun(int maxAmmo) {
        super(maxAmmo, 0);
        if (maxAmmo <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        rate = maxAmmo / 2;

        if (rate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть положительной");
        }
    }

    // Конструктор с указанием вместимости и скорострельности
    public MachineGun(int maxAmmo, int rate) {
        super(maxAmmo, 0);

        if (rate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть положительной");
        }

        this.rate = rate;
    }

    // Получение скорострельности
    public int getRate() {
        return rate;
    }

    // Выстрел с учетом скорострельности
    @Override
    public void shoot() {
        for (int i = 0; i < rate; i++) {
            super.shoot();
        }
    }

    // Стрельба в течение N секунд
    public void shoot(int seconds) {

        if (seconds < 0) {
            throw new IllegalArgumentException("Количество секунд не может быть отрицательным");
        }

        for (int i = 0; i < seconds * rate; i++) {
            super.shoot();
        }
    }
}
