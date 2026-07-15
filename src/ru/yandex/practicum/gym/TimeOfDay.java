package ru.yandex.practicum.gym;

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
}