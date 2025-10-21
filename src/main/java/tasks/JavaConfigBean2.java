package tasks;

public class JavaConfigBean2 {
    String message;

    JavaConfigBean2(String message) {
        this.message = message;
    }

    public void getVoice() {
        System.out.println("Hello from JavaConfigBean2: " + message);
    }
}
