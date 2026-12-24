package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TodosTest {

    SimpleTask simpleTask = new SimpleTask(
            5,
            "Позвонить родителям"
    );

    Epic epic = new Epic(
            55,
            new String[]{"Молоко", "Яйца", "Хлеб"}
    );

    Meeting meeting = new Meeting(
            555,
            "Выкатка 3й версии приложения",
            "Приложение НетоБанка",
            "Во вторник после обеда"
    );

    Todos todos = new Todos();

    @Test
    void shouldFindAllWhenEmpty() {
        Task[] expected = {};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddOneTask() {
        todos.add(simpleTask);

        Task[] expected = {simpleTask};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchWhenEmpty() {
        Task[] expected = {};
        Task[] actual = todos.search("Молоко");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindSimpleTask() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask};
        Task[] actual = todos.search("родителям");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindEpic() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {epic};
        Task[] actual = todos.search("Хлеб");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindMeeting() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {meeting};
        Task[] actual = todos.search("НетоБанка");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindSeveralTasks() {
        SimpleTask task = new SimpleTask(6, "Купить молоко");

        Epic epic = new Epic(
                56,
                new String[]{"Купить хлеб", "Купить сыр"}
        );

        todos.add(task);
        todos.add(meeting);
        todos.add(epic);

        Task[] expected = {task, epic};
        Task[] actual = todos.search("Купить");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllMatchingTasks() {
        SimpleTask task = new SimpleTask(
                6,
                "Обсудить проект"
        );

        Epic epic = new Epic(
                56,
                new String[]{"Подготовить проект", "Отчёт"}
        );

        Meeting meeting = new Meeting(
                556,
                "Обсуждение",
                "Новый проект",
                "Понедельник"
        );

        todos.add(task);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {task, epic, meeting};
        Task[] actual = todos.search("проект");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindNothing() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("Отпуск");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldReturnEpicOnlyOnce() {
        Epic epic = new Epic(
                56,
                new String[]{
                        "Купить молоко",
                        "Купить хлеб",
                        "Купить сыр"
                }
        );

        todos.add(epic);

        Task[] expected = {epic};
        Task[] actual = todos.search("Купить");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldNotChangeTasksAfterSearch() {
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        todos.search("Хлеб");

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldProtectInternalArray() {
        todos.add(simpleTask);
        todos.add(epic);

        Task[] tasks = todos.findAll();
        tasks[0] = meeting;

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
}
