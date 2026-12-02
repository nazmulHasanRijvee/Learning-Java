import java.util.concurrent.CompletableFuture;

public class TestClass {

    public static void main(String[] args) {
        CompletableFuture<Void> future =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Background task started");
                });

        System.out.println("Main thread continues");


        Greeting greeting = new Greeting() {
            // Implementation
            @Override
            public void sayHello() {
                System.out.println("Hello Nazmul");
            }
        };

        greeting.sayHello();

    }

}

interface Greeting {
    void sayHello();
}
