package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TasksTest {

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

    @Test
    void shouldMatchFullSimpleTaskTitle() {
        Assertions.assertTrue(
                simpleTask.matches("Позвонить родителям")
        );
    }

    @Test
    void shouldMatchPartOfSimpleTaskTitle() {
        Assertions.assertTrue(
                simpleTask.matches("родителям")
        );
    }

    @Test
    void shouldNotMatchSimpleTask() {
        Assertions.assertFalse(
                simpleTask.matches("Молоко")
        );
    }

    @Test
    void shouldMatchFirstSubtask() {
        Assertions.assertTrue(epic.matches("Молоко"));
    }

    @Test
    void shouldMatchMiddleSubtask() {
        Assertions.assertTrue(epic.matches("Яйца"));
    }

    @Test
    void shouldMatchLastSubtask() {
        Assertions.assertTrue(epic.matches("Хлеб"));
    }

    @Test
    void shouldNotMatchEpic() {
        Assertions.assertFalse(epic.matches("Сыр"));
    }

    @Test
    void shouldNotMatchEmptyEpic() {
        Epic emptyEpic = new Epic(56, new String[0]);

        Assertions.assertFalse(emptyEpic.matches("Молоко"));
    }

    @Test
    void shouldMatchMeetingTopic() {
        Assertions.assertTrue(meeting.matches("Выкатка"));
    }

    @Test
    void shouldMatchMeetingProject() {
        Assertions.assertTrue(meeting.matches("НетоБанка"));
    }

    @Test
    void shouldMatchMeetingTopicAndProject() {
        Meeting meeting = new Meeting(
                556,
                "Обсуждение проекта",
                "Разработка проекта",
                "Понедельник"
        );

        Assertions.assertTrue(meeting.matches("проекта"));
    }

    @Test
    void shouldNotMatchMeetingStart() {
        Assertions.assertFalse(meeting.matches("вторник"));
    }

    @Test
    void shouldNotMatchMeeting() {
        Assertions.assertFalse(meeting.matches("Молоко"));
    }

    @Test
    void shouldGetSimpleTaskFields() {
        Assertions.assertEquals(5, simpleTask.getId());
        Assertions.assertEquals(
                "Позвонить родителям",
                simpleTask.getTitle()
        );
    }

    @Test
    void shouldGetEpicFields() {
        String[] expected = {"Молоко", "Яйца", "Хлеб"};

        Assertions.assertEquals(55, epic.getId());
        Assertions.assertArrayEquals(
                expected,
                epic.getSubtasks()
        );
    }

    @Test
    void shouldGetMeetingFields() {
        Assertions.assertEquals(555, meeting.getId());

        Assertions.assertEquals(
                "Выкатка 3й версии приложения",
                meeting.getTopic()
        );

        Assertions.assertEquals(
                "Приложение НетоБанка",
                meeting.getProject()
        );

        Assertions.assertEquals(
                "Во вторник после обеда",
                meeting.getStart()
        );
    }

    @Test
    void shouldProtectEpicFromChangingSourceArray() {
        String[] subtasks = {"Молоко", "Хлеб"};
        Epic epic = new Epic(57, subtasks);

        subtasks[0] = "Сыр";

        String[] expected = {"Молоко", "Хлеб"};

        Assertions.assertArrayEquals(
                expected,
                epic.getSubtasks()
        );
    }

    @Test
    void shouldProtectEpicFromChangingReturnedArray() {
        String[] subtasks = epic.getSubtasks();

        subtasks[0] = "Сыр";

        String[] expected = {"Молоко", "Яйца", "Хлеб"};

        Assertions.assertArrayEquals(
                expected,
                epic.getSubtasks()
        );
    }

    @Test
    void shouldNotMatchBaseTask() {
        Task task = new Task(1);

        Assertions.assertFalse(task.matches("Задача"));
    }
}
