package ru.epishin.weapon;
public class Pistol {
    private final int maxAmmo;
    private int ammo;

    public Pistol(int maxAmmo, int ammo) {
        if (maxAmmo <= 0 || ammo < 0) {
            throw new IllegalArgumentException("Количество патронов не может быть отрицательным");
        }
        this.maxAmmo = maxAmmo;
        this.ammo = ammo;
    }

    public int getMaxAmmo() {
        return maxAmmo;
    }

    public int reset(int reloadAmmo) {
        if (reloadAmmo < 0) {
            throw new IllegalArgumentException("Введите положительное число");
        }
        int ost;
        if (ammo + reloadAmmo > maxAmmo) {
            ost = ammo + reloadAmmo - maxAmmo;
            ammo = maxAmmo;
        } else {
            ost = 0;
            ammo = ammo + reloadAmmo;
        }
        return ost;
    }

    public int emptyAmmo() {
        int returned = ammo;
        ammo = 0;
        return returned;
    }

    public int getAmmo() {
        return ammo;
    }

    public boolean isLoaded() {
        return ammo > 0;
    }

    public void shoot() {
        if (ammo > 0) {
            System.out.println("Бах!");
            ammo--;
        } else {
            System.out.println("Клац!");
        }
    }
}
