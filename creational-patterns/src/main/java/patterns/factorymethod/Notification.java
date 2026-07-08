package patterns.factorymethod;

/** Product — what we ultimately want to use. */
public interface Notification {
    void send(String message);
}
