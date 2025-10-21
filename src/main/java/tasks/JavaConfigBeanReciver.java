package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JavaConfigBeanReciver {
    JavaConfigBean1 javaConfigBean1;
    JavaConfigBean2 javaConfigBean2;

    @Autowired
    JavaConfigBeanReciver( JavaConfigBean1 javaConfigBean1, JavaConfigBean2 javaConfigBean2) {
        this.javaConfigBean1 = javaConfigBean1;
        this.javaConfigBean2 = javaConfigBean2;
    }

    public void useJavaConfigBean1() {
        javaConfigBean1.getVoice();
    }

    public void useJavaConfigBean2() {
        javaConfigBean2.getVoice();
    }
}
