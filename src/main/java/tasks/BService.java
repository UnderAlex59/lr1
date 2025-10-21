package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BService {

    private AService aService;

    @Autowired
    BService(AService aService) {
        this.aService = aService;
    }

    public void voice() {
        System.out.println("BService say");
    }

    public void useAService() {
        aService.voice();
    }
}
