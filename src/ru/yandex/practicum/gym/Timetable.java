package ru.yandex.practicum.gym;
import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable () {
        timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
    DayOfWeek day = trainingSession.getDayOfWeek();
    TimeOfDay time = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.computeIfAbsent(day,
                k -> new TreeMap<>());

        List<TrainingSession> sessions = sessionsByTime.computeIfAbsent(time, k -> new ArrayList<>());

        sessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        List<TrainingSession> result = new ArrayList<>();

        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);

        if (sessionsByTime == null) {
            return result;
        }

        for (TimeOfDay time : sessionsByTime.navigableKeySet()) {
            result.addAll(sessionsByTime.get(time));
        }

        return result;
        }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {

        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime =
                timetable.get(dayOfWeek);

        if (sessionsByTime == null) {
            return new ArrayList<>();
        }

        List<TrainingSession> sessions =
                sessionsByTime.get(timeOfDay);

        if (sessions == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(sessions);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counters = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime
                : timetable.values()) {

            for (List<TrainingSession> sessions
                    : sessionsByTime.values()) {

                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();

                    counters.put(
                            coach,
                            counters.getOrDefault(coach, 0) + 1
                    );
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();

        for (Map.Entry<Coach, Integer> entry : counters.entrySet()) {
            CounterOfTrainings counter = new CounterOfTrainings(
                    entry.getKey(),
                    entry.getValue()
            );

            result.add(counter);
        }

        result.sort(
                Comparator
                        .comparingInt(CounterOfTrainings::getCount)
                        .reversed()
        );

        return result;
    }
}
