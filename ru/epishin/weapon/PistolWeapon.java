package ru.epishin.weapon;
public class PistolWeapon extends Weapon {

    private final int maxAmmo;

    public PistolWeapon(int maxAmmo, int ammo) {
        super(ammo);

        if (maxAmmo <= 0 || ammo > maxAmmo) {
            throw new IllegalArgumentException("Количество патронов указано неверно");
        }

        this.maxAmmo = maxAmmo;
    }

    public int getMaxAmmo() {
        return maxAmmo;
    }

    public int reset(int reloadAmmo) {
        if (reloadAmmo < 0) {
            throw new IllegalArgumentException("Введите положительное число");
        }

        int ost;

        if (ammo() + reloadAmmo > maxAmmo) {
            ost = ammo() + reloadAmmo - maxAmmo;
            load(maxAmmo);
        } else {
            ost = 0;
            load(ammo() + reloadAmmo);
        }

        return ost;
    }

    public int emptyAmmo() {
        int returned = ammo();
        load(0);
        return returned;
    }

    public int getAmmoCount() {
        return ammo();
    }

    public boolean isLoaded() {
        return ammo() > 0;
    }

    @Override
    public void shoot() {
        if (ammo() > 0) {
            System.out.println("Бах!");
            load(ammo() - 1);
        } else {
            System.out.println("Клац!");
        }
    }

    @Override
    public String toString() {
        return "Пистолет: " + ammo() + "/" + maxAmmo;
    }
}