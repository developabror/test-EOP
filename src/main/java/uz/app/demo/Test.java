package uz.app.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import uz.app.demo.exceptions.DataNotFoundException;
import uz.app.demo.exceptions.NotAuthorizedException;

import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;

@Component
@ControllerAdvice
public class Test {
//    @Scheduled(timeUnit = TimeUnit.SECONDS,fixedDelay = 5)
    @Scheduled(cron = "0 0 3 * * MON")
    public void checkUnpaidInvoice(){
        System.out.println("check all accounts");
        System.out.println("find unpaid invoice");
        System.out.println("by unpaid invoice inactivate accounts");
    }

    @ExceptionHandler({DataNotFoundException.class})
    public ResponseEntity<?> handleNotFoundExceptions(DataNotFoundException dfn){
        return ResponseEntity.status(404).body(dfn.getMessage());
    }
    @ExceptionHandler({NotAuthorizedException.class})
    public ResponseEntity<?> handleNotAuthorizedException(NotAuthorizedException dfn){
        return ResponseEntity.status(409).body(dfn.getMessage());
    }

}
