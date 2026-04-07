package pro.sky.telegrambot.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name= "notification_task")
public class Task {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;
   @Column(name="chat_id", nullable = false)
    private Long chatId;
   @Column(name="message", columnDefinition = "Text")
    private String message;
   @Column(name="local_date", nullable = false)
    private LocalDateTime localDateTime;

    public Task(){
    }
    public Task(Long chatId, String message, LocalDateTime localDateTime){
        this.chatId = chatId;
        this.message = message;
        this.localDateTime = localDateTime;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public Long getChatId() {
        return chatId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id == task.id && Objects.equals(chatId, task.chatId) && Objects.equals(message, task.message) && Objects.equals(localDateTime, task.localDateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, chatId, message, localDateTime);
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", chatId=" + chatId +
                ", message='" + message + '\'' +
                ", localDateTime=" + localDateTime +
                '}';
    }
}