package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.response.SendResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.service.ServiceTask;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TelegramBotUpdatesListener implements UpdatesListener {

    private static final String START = "/start";
    private static final String HELLO = "Hi, friend";
    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);

    //    @Autowired
    private TelegramBot telegramBot;
    @Autowired
    private ServiceTask serviceTask;

    public TelegramBotUpdatesListener(TelegramBot telegramBot) {
        this.telegramBot = telegramBot;
    }

    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }

    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            logger.info("Processing update: {}", update);
            Long chatId = update.message().chat().id();
            processMessage(chatId, update);
        });
        return UpdatesListener.CONFIRMED_UPDATES_ALL;
    }

    private void processMessage(Long chatId, Update update) {
        if (update.message().text().equals(START)) {
            SendMessage message = new SendMessage(chatId, HELLO);
            SendResponse response = telegramBot.execute(message);
            System.out.println(response);
        }
        NotificationTask notificationTask = serviceTask.find(update.message().text(), chatId);

        if (!notificationTask.isEmpty()) {
            serviceTask.save(notificationTask);
        }
    }

    @Scheduled(cron = "0 0/1 * * * *")
    public void run() {
        LocalDateTime localDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
        System.out.println(localDateTime);
        List<NotificationTask> notificationTaskList = serviceTask.getAllTimes(localDateTime);
        for (NotificationTask notificationTask : notificationTaskList) {
            SendMessage message = new SendMessage(notificationTask.getChatId(), notificationTask.getMessage());
            telegramBot.execute(message);
        }
    }
}
