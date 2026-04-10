package pro.sky.telegrambot.service;

import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.TaskRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ServiceTask {
    private final static String FIND_TEXT = "Сделать домашнюю работу";
    private final static String REGULAR = "(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})(\\s+)(.+)";
    private final static String REGULAR_DATE_TIME = "(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})";
    private TaskRepository taskRepository;

    public ServiceTask(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public NotificationTask find(String findText, Long chatId) {
        NotificationTask notificationTask = new NotificationTask();
        Pattern pattern = Pattern.compile(REGULAR);
        Pattern patternDateTime = Pattern.compile(REGULAR_DATE_TIME);
        Pattern patternFindText = Pattern.compile(FIND_TEXT);
        Matcher matcher = pattern.matcher(findText);
        Matcher matcherDateTime = patternDateTime.matcher(findText);
        Matcher matcherFindText = patternFindText.matcher(findText);
        if (matcher.find() && matcherDateTime.find() && matcherFindText.find()) {
            String dateTime = findText.substring(matcherDateTime.start(), matcherDateTime.end());
            String text = findText.substring(matcherFindText.start(), matcherFindText.end());
            notificationTask.setChatId(chatId);
            notificationTask.setMessage(text);
            notificationTask.setLocalDateTime(LocalDateTime.parse(dateTime, DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
        }
        return notificationTask;
    }

    public NotificationTask save(NotificationTask notificationTask) {
        return taskRepository.save(notificationTask);
    }

    public List<NotificationTask> getAllTimes(LocalDateTime dateTime) {
        return taskRepository.getAllTaskForTimes(dateTime);
    }
}
