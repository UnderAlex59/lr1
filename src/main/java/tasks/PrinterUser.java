package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PrinterUser {

    Printer printer;

    @Autowired
    PrinterUser(@Qualifier("GoodbyPrinter") Printer printer) {
        this.printer = printer;
    }

    public void usePrinter() {
        printer.printMsg();
    }
}
