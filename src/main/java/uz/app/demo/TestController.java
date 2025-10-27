package uz.app.demo;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.app.demo.exceptions.DataNotFoundException;
import uz.app.demo.payload.Recipient;
import uz.app.demo.payload.TransactionInfo;

import java.util.Random;

@RestController
@RequiredArgsConstructor
public class TestController {
    private final ApplicationEventPublisher applicationEventPublisher;
    @GetMapping("/test")
    public ResponseEntity<?> test(){
        // finding object from DAO
        if (new Random().nextInt()%2==0){
            throw new DataNotFoundException("object not found exception");
        }
        // checking some authorities

        // getting data related to this object
        return ResponseEntity.ok("this is just test");
    }

    @GetMapping("/transfer")
    public ResponseEntity<?> transfer(){
        TransactionInfo transactionInfo = new TransactionInfo();
        Recipient recipient = new Recipient(this);

        // checking account
        // notify bank that i am going to transfer some funds to XXX account
        // checking recievers account
        // perform transaction

        // notify recievers bank that transaction done successfully
        applicationEventPublisher.publishEvent(transactionInfo);
        applicationEventPublisher.publishEvent(recipient);
        return ResponseEntity.ok("transaction success");
    }


}
