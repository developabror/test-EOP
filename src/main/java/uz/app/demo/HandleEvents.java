package uz.app.demo;

import lombok.SneakyThrows;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import uz.app.demo.payload.Recipient;
import uz.app.demo.payload.TransactionInfo;

@Component
public class HandleEvents {
    @Async
    @EventListener
    @SneakyThrows
    public void notifySendersBank(TransactionInfo senderInfo){
        System.out.println("connecting senders bank..");
        Thread.sleep(5000);
        System.out.println("notify senders bank");

    }

    @Async
    @EventListener
    public void notifyReceiversBank(Recipient recipient) throws InterruptedException {
        System.out.println("connecting receivers bank");
        Thread.sleep(5000);
        System.out.println("notify receivers bank");
    }

}
