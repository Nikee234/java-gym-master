package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession = new TrainingSession(group, coach, DayOfWeek.MONDAY,
                new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertEquals(1, mondaySessions.size());
        assertSame(singleTrainingSession, mondaySessions.get(0));

        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);

        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach, DayOfWeek.THURSDAY,
                new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);

        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach, DayOfWeek.MONDAY,
                new TimeOfDay(13, 0));

        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach, DayOfWeek.THURSDAY,
                new TimeOfDay(13, 0));

        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach, DayOfWeek.SATURDAY,
                new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);

        timetable.addNewTrainingSession(thursdayChildTrainingSession);

        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertEquals(1, mondaySessions.size());

        assertSame(mondayChildTrainingSession, mondaySessions.get(0));

        assertEquals(2, thursdaySessions.size());

        assertSame(thursdayChildTrainingSession, thursdaySessions.get(0));

        assertSame(thursdayAdultTrainingSession, thursdaySessions.get(1));

        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession = new TrainingSession(group, coach, DayOfWeek.MONDAY,
                new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> sessionsAt13 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(13, 0));

        List<TrainingSession> sessionsAt14 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(14, 0));

        assertEquals(1, sessionsAt13.size());
        assertSame(singleTrainingSession, sessionsAt13.get(0));

        assertTrue(sessionsAt14.isEmpty());
    }

    @Test
    void testSeveralTrainingSessionsAtSameTime() {
        Timetable timetable = new Timetable();

        Group firstGroup = new Group("Акробатика", Age.CHILD, 60);

        Group secondGroup = new Group("Гимнастика", Age.ADULT, 90);

        Coach firstCoach = new Coach("Иванов", "Иван", "Иванович");

        Coach secondCoach = new Coach("Петров", "Пётр", "Петрович");

        TrainingSession firstSession =
                new TrainingSession(firstGroup, firstCoach, DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0));

        TrainingSession secondSession = new TrainingSession(secondGroup, secondCoach, DayOfWeek.MONDAY,
                new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstSession);
        timetable.addNewTrainingSession(secondSession);

        List<TrainingSession> result = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(18, 0));

        assertEquals(2, result.size());
        assertTrue(result.contains(firstSession));
        assertTrue(result.contains(secondSession));
    }

    @Test
    void testTrainingSessionsAreSortedByMinutes() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);

        Coach coach = new Coach("Иванов", "Иван", "Иванович");

        TrainingSession lateSession = new TrainingSession(group, coach, DayOfWeek.FRIDAY,
                new TimeOfDay(13, 45));

        TrainingSession earlySession = new TrainingSession(group, coach, DayOfWeek.FRIDAY,
                new TimeOfDay(13, 10));

        timetable.addNewTrainingSession(lateSession);
        timetable.addNewTrainingSession(earlySession);

        List<TrainingSession> result = timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);

        assertEquals(2, result.size());

        assertSame(earlySession, result.get(0));
        assertSame(lateSession, result.get(1));
    }

    @Test
    void testTrainingSessionsFromDifferentDaysAreSeparated() {

        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);

        Coach coach = new Coach("Иванов", "Иван", "Иванович");

        TrainingSession mondaySession = new TrainingSession(group, coach, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));

        TrainingSession tuesdaySession = new TrainingSession(group, coach, DayOfWeek.TUESDAY,
                new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondaySession);
        timetable.addNewTrainingSession(tuesdaySession);

        List<TrainingSession> mondayResult = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        List<TrainingSession> tuesdayResult = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertEquals(1, mondayResult.size());
        assertSame(mondaySession, mondayResult.get(0));
        assertEquals(1, tuesdayResult.size());
        assertSame(tuesdaySession, tuesdayResult.get(0));
    }

    @Test
    void testGetCountByCoachesEmptyTimetable() {

        Timetable timetable = new Timetable();

        List<CounterOfTrainings> result = timetable.getCountByCoaches();assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetCountByCoachesOneCoach() {

        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.WEDNESDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.FRIDAY,
                new TimeOfDay(10, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(1, result.size());

        assertEquals(coach, result.get(0).getCoach());

        assertEquals(3, result.get(0).getCount());
    }

    @Test
    void testGetCountByCoachesSortedDescending() {Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);

        Coach firstCoach = new Coach("Васильев", "Николай", "Сергеевич");

        Coach secondCoach = new Coach("Семёнов", "Виктор", "Константинович");

        Coach thirdCoach = new Coach("Иванов", "Иван", "Иванович");

        timetable.addNewTrainingSession(new TrainingSession(group, firstCoach, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, firstCoach, DayOfWeek.TUESDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, firstCoach, DayOfWeek.WEDNESDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, secondCoach, DayOfWeek.THURSDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, secondCoach, DayOfWeek.FRIDAY,
                new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group, thirdCoach, DayOfWeek.SATURDAY,
                new TimeOfDay(10, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(3, result.size());

        assertEquals(firstCoach, result.get(0).getCoach()
        );
        assertEquals(3, result.get(0).getCount()
        );

        assertEquals(secondCoach, result.get(1).getCoach()
        );
        assertEquals(2, result.get(1).getCount()
        );

        assertEquals(thirdCoach, result.get(2).getCoach()
        );
        assertEquals(1, result.get(2).getCount());
    }
}