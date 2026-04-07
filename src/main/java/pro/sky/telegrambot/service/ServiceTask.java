package pro.sky.telegrambot.service;

import liquibase.pro.packaged.T;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.Task;
import pro.sky.telegrambot.repository.TaskRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//@Service
public class ServiceTask {
    private  final static String FIND_TEXT = "Сделать домашнюю работу";
    private TaskRepository  taskRepository;

    public ServiceTask(TaskRepository  taskRepository){
        this.taskRepository = taskRepository;
    }

    public Task find(String findText, Long chatId){
        Task task = new Task();
        String regular = "(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})(\\s+)(.+)";
        String regularDateTime = "(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})";
        String str = "01.01.2022 20:00 Сделать домашнюю работу1";
        Pattern pattern = Pattern.compile(regular);
        Pattern patternDateTime = Pattern.compile(regularDateTime);
        Pattern patternFindText = Pattern.compile(FIND_TEXT);
        Matcher matcher = pattern.matcher(str);
        Matcher matcherDateTime = patternDateTime.matcher(str);
        Matcher matcherFindText = patternFindText.matcher(str);
        if ( matcher.find() && matcherDateTime.find() && matcherFindText.find()) {
            String dateTime = str.substring(matcherDateTime.start(), matcherDateTime.end());
            String text = str.substring(matcherFindText.start(), matcherFindText.end());
            task.setChatId(chatId);
            task.setMessage(text);
            task.setLocalDateTime(LocalDateTime.parse(dateTime, DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
            System.out.println(task);
        }
        return task;
    }

    public Task save(Task task){
       return taskRepository.save(task);
    }
}
