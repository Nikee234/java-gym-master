package ru.yandex.practicum.gym;
import java.util.Objects;

public class TimeOfDay implements Comparable<TimeOfDay> {

    private int hours;
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public int compareTo(TimeOfDay other) {
        int result = Integer.compare(this.hours, other.hours);

        if (result == 0) {
            result = Integer.compare(this.minutes, other.minutes);
        }

        return result;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof TimeOfDay)) {
            return false;
        }

        TimeOfDay other = (TimeOfDay) object;

        return hours == other.hours
                && minutes == other.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }
}