package uz.app.demo.payload;

import org.springframework.context.ApplicationEvent;

public class Recipient extends ApplicationEvent {
    private String sender;
    private String amount;
    private String date;

    public Recipient(Object source) {
        super(source);
    }
}
