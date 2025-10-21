package tasks;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("GoodbyPrinter")
public class GoodbyPrinter implements Printer{
    @Override
    public void printMsg() {
        System.out.println("До свидания от GoodbyPrinter");
    }
}
