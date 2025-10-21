package tasks;

import org.springframework.stereotype.Component;

@Component
public class MessageService {

    public String getMessage() {
        return "Message from MessageService";
    }
}
