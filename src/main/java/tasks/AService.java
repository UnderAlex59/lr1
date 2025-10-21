package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class AService {

    private BService bService;

    @Autowired
    AService(@Lazy BService bService) {
        this.bService = bService;
    }

    public void voice() {
        System.out.println("AService say");
    }

    public void useBService() {
        bService.voice();
    }
}
