# Лабораторная работа № 3
## Алгоритмы реализации и фрагменты программного кода



---

## Задание 1. Инкапсуляция

### Задача 5. Перезарядка пистолета

**Алгоритм реализации**
1. Сохранить максимальную вместимость магазина в неизменяемом поле `maxAmmo`, а текущее количество патронов — в поле `ammo`.
2. При перезарядке проверить, что добавляемое количество патронов неотрицательное.
3. Сложить текущее количество патронов с добавляемым.
4. Если сумма превышает вместимость, установить количество патронов равным `maxAmmo`, а лишнее количество вернуть из метода.
5. Если сумма не превышает вместимость, сохранить полученное значение и вернуть ноль.
6. При разрядке сохранить количество патронов, обнулить магазин и вернуть сохранённое значение.
7. Для проверки заряженности проверить, больше ли текущее количество патронов нуля.
8. При выстреле уменьшать количество патронов на единицу, если они есть. Если магазин пуст, вывести сообщение о щелчке.

**Фрагмент кода (`Pistol.java`)**

```java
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
```

### Задача 7. Непустые имена

**Алгоритм реализации**
1. Объявить компоненты имени неизменяемыми полями.
2. Предусмотреть конструкторы для создания имени с одним, двумя или тремя компонентами.
3. В основном конструкторе проверить все компоненты: если каждый равен `null` или пустой строке, выбросить исключение.
4. Если хотя бы один компонент задан, сохранить переданные значения.
5. Для строкового представления объединить имя, фамилию и отчество в одну строку.

**Фрагмент кода (`Name.java`)**

```java
public class Name {
    private final String firstName;
    private final String lastName;
    private final String patronymic;

    public Name(String firstName) {
        this(firstName, null, null);
    }

    public Name(String firstName, String lastName) {
        this(firstName, lastName, null);
    }

    public Name(String firstName, String lastName, String patronymic) {
        if ((firstName == null || firstName.isEmpty()) &&
                (lastName == null || lastName.isEmpty()) &&
                (patronymic == null || patronymic.isEmpty())) {
            throw new IllegalArgumentException(
                "Имя не может быть полностью пустым");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
    }

    @Override
    public String toString() {
        return "Имя: " + firstName + " Фамилия: " + lastName
                + " Отчество: " + patronymic;
    }
}
```

---

## Задание 2. Разработка структур данных

### Задача 3. Телефонный справочник

**Алгоритм реализации**
1. Для хранения контактов использовать список пар «телефон — имя».
2. При добавлении контакта перебрать существующие записи.
3. Если имя уже существует, сохранить старый телефон, заменить его новым и вернуть старый номер.
4. Если телефон уже используется другим контактом, выбросить исключение.
5. Если совпадений нет, добавить новую пару в список.
6. Для удаления контакта найти запись по имени и удалить её.
7. Для получения телефона перебрать список и вернуть номер контакта с указанным именем. Если контакт не найден, вернуть `null`.
8. Для проверки наличия телефона или имени перебрать список и вернуть `true` при совпадении, иначе — `false`.
9. Для получения количества контактов вернуть размер списка.
10. Для формирования массивов пройти по списку и скопировать в новый массив пары, телефоны или имена.
11. Для поиска имён по началу строки выбрать записи, имя которых начинается с переданного префикса.
12. Для строкового представления последовательно объединить все пары «телефон — имя».

**Фрагмент кода (`TelefonnySpravochnik.java`)**

```java
private ArrayList<String[]> list = new ArrayList<>();

public String add(String phone, String name) {
    for (String[] s : list) {
        if (s[1].equals(name)) {
            String old = s[0];
            s[0] = phone;
            return old;
        }

        if (s[0].equals(phone)) {
            throw new IllegalArgumentException("Телефон уже существует");
        }
    }

    list.add(new String[]{phone, name});
    return null;
}

public void remove(String name) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i)[1].equals(name)) {
            list.remove(i);
            return;
        }
    }
}

public String getPhone(String name) {
    for (String[] s : list) {
        if (s[1].equals(name)) {
            return s[0];
        }
    }
    return null;
}

public boolean containsPhone(String phone) {
    for (String[] s : list) {
        if (s[0].equals(phone)) {
            return true;
        }
    }
    return false;
}

public boolean containsName(String name) {
    for (String[] s : list) {
        if (s[1].equals(name)) {
            return true;
        }
    }
    return false;
}

public int size() {
    return list.size();
}

public String[] findNamesByPrefix(String start) {
    ArrayList<String> arr = new ArrayList<>();

    for (String[] s : list) {
        if (s[1].startsWith(start)) {
            arr.add(s[1]);
        }
    }

    return arr.toArray(new String[0]);
}
```

---

## Задание 3. Наследование

### Задача 4. Автомат

**Алгоритм реализации**
1. Создать класс автомата как наследника класса `PistolWeapon`.
2. Хранить скорострельность в неизменяемом поле `rate`.
3. В конструкторах задать значения по условиям задачи: стандартные значения, скорострельность как половину вместимости либо явно переданные вместимость и скорострельность.
4. Проверять, что скорострельность положительна. При некорректном значении выбросить исключение.
5. Переопределить метод стрельбы: в цикле выполнить количество выстрелов, равное скорострельности.
6. Для стрельбы в течение заданного времени проверить, что число секунд неотрицательное.
7. Выполнить цикл `seconds * rate` раз, каждый раз вызывая родительскую реализацию выстрела.

**Фрагмент кода (`MachineGun.java`)**

```java
public class MachineGun extends PistolWeapon {
    private final int rate;

    public MachineGun() {
        super(30, 0);
        rate = 30;
    }

    public MachineGun(int maxAmmo) {
        super(maxAmmo, 0);
        if (maxAmmo <= 0) {
            throw new IllegalArgumentException(
                "Вместимость должна быть положительной");
        }
        rate = maxAmmo / 2;

        if (rate <= 0) {
            throw new IllegalArgumentException(
                "Скорострельность должна быть положительной");
        }
    }

    public MachineGun(int maxAmmo, int rate) {
        super(maxAmmo, 0);

        if (rate <= 0) {
            throw new IllegalArgumentException(
                "Скорострельность должна быть положительной");
        }

        this.rate = rate;
    }

    public int getRate() {
        return rate;
    }

    @Override
    public void shoot() {
        for (int i = 0; i < rate; i++) {
            super.shoot();
        }
    }

    public void shoot(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException(
                "Количество секунд не может быть отрицательным");
        }

        for (int i = 0; i < seconds * rate; i++) {
            super.shoot();
        }
    }
}
```

---

## Задание 4. Создание иерархий: abstract

### Задача 1. Оружие

**Алгоритм реализации**
1. Создать абстрактный базовый класс `Weapon` с полем для хранения количества патронов.
2. В конструкторе проверить, что начальное количество патронов неотрицательное; при нарушении условия выбросить исключение.
3. Объявить метод стрельбы абстрактным, чтобы каждый конкретный вид оружия реализовывал его самостоятельно.
4. Реализовать метод получения текущего количества патронов.
5. Реализовать метод изменения количества патронов с проверкой на отрицательное значение.
6. Создать класс `PistolWeapon` — наследник `Weapon`, который реализует стрельбу и учитывает максимальную вместимость магазина.
7. Создать `MachineGun` как наследника `PistolWeapon`, переопределив поведение стрельбы с учётом скорострельности.

**Фрагмент кода (`Weapon.java`)**

```java
public abstract class Weapon {
    private int ammo;

    public Weapon(int ammo) {
        if (ammo < 0) {
            throw new IllegalArgumentException(
                "Количество патронов не может быть отрицательным");
        }
        this.ammo = ammo;
    }

    public abstract void shoot();

    public int ammo() {
        return ammo;
    }

    public int load(int ammo) {
        if (ammo < 0) {
            throw new IllegalArgumentException(
                "Количество патронов не может быть отрицательным");
        }

        int tmp = ammo;
        this.ammo = ammo;
        return tmp;
    }
}
```

**Фрагмент кода (`PistolWeapon.java`)**

```java
public class PistolWeapon extends Weapon {
    private final int maxAmmo;

    public PistolWeapon(int maxAmmo, int ammo) {
        super(ammo);

        if (maxAmmo <= 0 || ammo > maxAmmo) {
            throw new IllegalArgumentException(
                "Количество патронов указано неверно");
        }

        this.maxAmmo = maxAmmo;
    }

    public int reset(int reloadAmmo) {
        if (reloadAmmo < 0) {
            throw new IllegalArgumentException(
                "Введите положительное число");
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
}
```

---

## Задание 5. Полиморфизм

### Задача 8. Лучший стрелок

**Алгоритм реализации**
1. Создать класс стрелка с полями имени и ссылки на объект оружия.
2. При создании стрелка задать имя, а оружие первоначально оставить неустановленным.
3. Предусмотреть методы получения и изменения имени и оружия.
4. В методе стрельбы проверить, задано ли оружие.
5. Если оружие задано, вызвать его метод стрельбы через ссылку базового типа `Weapon`.
6. Если оружие отсутствует, вывести сообщение о невозможности участвовать в перестрелке.
7. Для демонстрации создать стрелков без оружия, с пистолетом и с автоматом и вызвать у каждого метод стрельбы.

**Фрагмент кода (`Shooter.java`)**

```java
public class Shooter {
    private String name;
    private Weapon weapon;

    public Shooter(String name) {
        this.name = name;
        this.weapon = null;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void shoot() {
        if (weapon != null) {
            System.out.println(name + " стреляет:");
            weapon.shoot();
        } else {
            System.out.println(
                name + ": не могу участвовать в перестрелке");
        }
    }
}
```

---

## Задание 6. Полиморфное сравнение: equals

### Задача 2. Сравнение точек

**Алгоритм реализации**
1. Переопределить метод `equals(Object obj)` в классе точки.
2. Проверить, не сравнивается ли объект сам с собой. Если да, вернуть `true`.
3. Проверить, что переданный объект не равен `null` и принадлежит тому же классу. Если проверка не пройдена, вернуть `false`.
4. Привести переданный объект к типу `Point`.
5. Сравнить координаты `x` и `y`.
6. Вернуть `true`, если обе координаты совпадают, иначе вернуть `false`.

**Фрагмент кода (`Point.java`)**

```java
@Override
public boolean equals(Object obj) {
    if (this == obj) {
        return true;
    }

    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }

    Point point = (Point) obj;

    return x == point.x && y == point.y;
}
```

---

## Задание 7. Пакеты

### Задача 1. Навести порядок

**Алгоритм реализации**
1. Сгруппировать классы по их назначению.
2. Классы геометрии разместить в пакете `ru.epishin.geometry`.
3. Классы оружия разместить в пакете `ru.epishin.weapon`.
4. Классы, связанные с людьми, разместить в пакете `ru.epishin.people`.
5. Телефонный справочник разместить в пакете `ru.epishin.contacts`.
6. Главный класс разместить в пакете `ru.epishin.main`.

**Пример объявлений пакетов**

```java
package ru.epishin.main;
package ru.epishin.weapon;
package ru.epishin.people;
package ru.epishin.contacts;
package ru.epishin.geometry;
```

### Задача 2. Главный метод

**Алгоритм реализации**
1. Создать пакет `ru.epishin.main`.
2. Разместить в нём класс `Main` с точкой входа в программу.
3. В методе `main()` последовательно вызвать методы демонстрации реализованных заданий.
4. Проверить, что в остальных пакетах нет дополнительных точек входа `main()`.

**Фрагмент кода (`Main.java`)**

```java
public static void main(String[] args) {
    taskPistol();
    taskName();
    taskSpravochnik();
    taskMachineGun();
    taskPistolWeapon();
    taskShooter();
    taskPointEquals();
    taskPower(args);
}
```

### Задача 3. Возведение в степень

**Алгоритм реализации**
1. Создать метод, принимающий две строки с числовыми значениями.
2. Преобразовать строки в целые числа с помощью `Integer.parseInt()`.
3. Вычислить степень с помощью `Math.pow()`.
4. В главном методе проверить, что переданы два аргумента командной строки.
5. Если аргументов недостаточно, вывести сообщение с инструкцией по запуску.
6. Если аргументы присутствуют, вызвать метод вычисления степени и вывести результат.
7. Перехватить `NumberFormatException`, если аргументы не удалось преобразовать в целые числа.

**Фрагмент кода (`Main.java`)**

```java
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public static double power(String x, String y) {
    int a = parseInt(x);
    int b = parseInt(y);

    return pow(a, b);
}

public static void taskPower(String[] args) {
    if (args.length < 2) {
        System.out.println(
            "Передайте два числа X и Y через аргументы запуска");
        return;
    }

    try {
        double result = power(args[0], args[1]);
        System.out.println(
            args[0] + " в степени " + args[1] + " = " + result);
    } catch (NumberFormatException e) {
        System.out.println(
            "Ошибка: необходимо передать целые числа");
    }
}
```

---
