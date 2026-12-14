package ru.epishin.contacts;

import java.util.ArrayList;

public class TelefonnySpravochnik {

    private ArrayList<String[]> list = new ArrayList<>();

    public TelefonnySpravochnik() {
    }

    // Добавление контакта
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

    // Удаление контакта
    public void remove(String name) {

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i)[1].equals(name)) {
                list.remove(i);
                return;
            }
        }
    }

    // Получение телефона
    public String getPhone(String name) {

        for (String[] s : list) {
            if (s[1].equals(name)) {
                return s[0];
            }
        }

        return null;
    }

    // Проверка телефона
    public boolean containsPhone(String phone) {

        for (String[] s : list) {
            if (s[0].equals(phone)) {
                return true;
            }
        }

        return false;
    }

    // Проверка имени
    public boolean containsName(String name) {

        for (String[] s : list) {
            if (s[1].equals(name)) {
                return true;
            }
        }

        return false;
    }

    // Количество контактов
    public int size() {
        return list.size();
    }

    // Все пары
    public String[] getAllPairs() {

        String[] arr = new String[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i)[0] + " - " + list.get(i)[1];
        }

        return arr;
    }

    // Все телефоны
    public String[] getAllPhones() {

        String[] arr = new String[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i)[0];
        }

        return arr;
    }

    // Все имена
    public String[] getAllNames() {

        String[] arr = new String[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i)[1];
        }

        return arr;
    }

    // Поиск имен по началу
    public String[] findNamesByPrefix(String start) {

        ArrayList<String> arr = new ArrayList<>();

        for (String[] s : list) {
            if (s[1].startsWith(start)) {
                arr.add(s[1]);
            }
        }

        return arr.toArray(new String[0]);
    }

    @Override
    public String toString() {

        String str = "";

        for (String[] s : list) {
            str += s[0] + " - " + s[1] + "\n";
        }

        return str;
    }
}
