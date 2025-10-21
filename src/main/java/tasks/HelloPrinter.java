package tasks;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("HelloPrinter")
public class HelloPrinter implements Printer{
    @Override
    public void printMsg() {
        System.out.println("Привет от HelloPrinter");
    }
}
