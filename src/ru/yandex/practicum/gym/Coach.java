package ru.yandex.practicum.gym;
import java.util.Objects;

public class Coach {

    private final String surname;
    private final String name;
    private final String middleName;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Coach)) {
            return false;
        }

        Coach other = (Coach) object;

        return Objects.equals(surname, other.surname)
                && Objects.equals(name, other.name)
                && Objects.equals(middleName, other.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(surname, name, middleName);
    }

    @Override
    public String toString() {
        return surname + " " + name + " " + middleName;
    }
}
