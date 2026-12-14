package ru.epishin.people;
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

            throw new IllegalArgumentException("Имя не может быть полностью пустым");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
    }

    @Override
    public String toString() {
        return "Имя: " + firstName + " Фамилия: " + lastName + " Отчество: " + patronymic;
    }
}
