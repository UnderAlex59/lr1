package frameworks.lr1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import tasks.*;

@SpringBootApplication
@AutoConfiguration
public class Lr1Application {

	public static void main(String[] args) throws InterruptedException {
		SpringApplication.run(Lr1Application.class, args);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

		/** Задание 1 */
        System.out.println("Задание 1");
		TestHelloService testHelloService =  context.getBean("testHelloService", TestHelloService.class);
		testHelloService.saySmth();
        System.out.println("");

		/** Задание 2 */
        System.out.println("Задание 2");
		GreetingService greetingService = context.getBean(GreetingService.class);
		greetingService.saySmth();
        System.out.println("");

		/** Задание 3 */
        System.out.println("Задание 3");
		UserService userService = context.getBean(UserService.class);
		userService.printUser();
        System.out.println("");

		/** Задание 4 */
        System.out.println("Задание 4");
		ProductService productService = context.getBean(ProductService.class);
		productService.printProduct();
        System.out.println("");

		/** Задание 5 дублирует предыдущие */

		/** Задание 6 */
        System.out.println("Задание 6");
		DatabaseService databaseService = context.getBean(DatabaseService.class);
		databaseService.printDbName();
        System.out.println("");

		/** Задание 7 */
        System.out.println("Задание 7");
		PrinterUser printerUser = context.getBean(PrinterUser.class);
		printerUser.usePrinter();
        System.out.println("");

		/** Задание 9 */
        System.out.println("Задание 9");
		DbPrototype dbPrototype_1 = context.getBean(DbPrototype.class);
		DbPrototype dbPrototype_2 = context.getBean(DbPrototype.class);
		DbPrototype dbPrototype_3 = context.getBean(DbPrototype.class);
		DbPrototype dbPrototype_4 = context.getBean(DbPrototype.class);
		//еще раз получим бин DatabaseService, у которого Scope = Singleton
		// Сообщения от вызова конструктора нет в консоли, значит мы получили прошлый объект
		DatabaseService databaseService_1 = context.getBean(DatabaseService.class);
		// Один и тот же объект
		System.out.println("databaseService original -- " + databaseService);
		System.out.println("databaseService_1 -- " + databaseService_1);
        System.out.println("");

		/** Задание 10 */
		//Уничтожение в конце логов
        System.out.println("Задание 10");
		LifeCycleExample lifeCycleExample = context.getBean(LifeCycleExample.class);
        System.out.println("");


		/** Задание 12 дублирует 7*/

		/** Задание 13 дублирует 10*/

		/** Задание 14 */
        System.out.println("Задание 14");
		ReadConfigExample readConfigExample = context.getBean(ReadConfigExample.class);
		readConfigExample.printName();
        System.out.println("");

		/** Задание 15 */
        System.out.println("Задание 15");
		MethodAutowired methodAutowired = context.getBean(MethodAutowired.class);
		// В начале логов есть сообщение "Hello from MethodAutowiredDep" от создания нашего бина
        System.out.println("");

		/** Задание 16 */
        System.out.println("Задание 16");
		MyClass myClass = context.getBean(MyClass.class);
		myClass.getVoice();
        System.out.println("");

        /** Задание 17 */
        System.out.println("Задание 17");
        // Для того, чтобы понять результат, замените в файле application.properties spring.profiles.active на dev
        // или prod и еще раз запустите
        AbstractService abstractService = context.getBean(AbstractService.class);
        abstractService.sayHello();
        System.out.println("");

        /** Задание 19 */
        System.out.println("Задание 19");
        TaskRunner taskRunner = context.getBean(TaskRunner.class);
        taskRunner.runTasks();
        System.out.println("");

        /** Задание 20 в общем сделано*/

        /** Задание 21 */
        System.out.println("Задание 21");
        PrimaryExample primaryExample = context.getBean(PrimaryExample.class);
        primaryExample.doSomething();
        System.out.println("");

        /** Задание 22 */
        System.out.println("Задание 21");
        JavaConfigBeanReciver javaConfigBeanReciver = context.getBean(JavaConfigBeanReciver.class);
        javaConfigBeanReciver.useJavaConfigBean1();
        javaConfigBeanReciver.useJavaConfigBean2();
        System.out.println("");

        /** Задание 24 */
        System.out.println("Задание 24");
        AService aService = context.getBean(AService.class);
        BService bService = context.getBean(BService.class);
        aService.useBService();
        bService.useAService();
        System.out.println("");

        /** Задание 25 уже сделано */

        /** Задание 26 */
        System.out.println("Задание 26");
        CacheableExample cacheableExample = context.getBean(CacheableExample.class);
        System.out.println(cacheableExample.getResult());
        System.out.println("Повторно вызываем кэшированное значение (расчета не происходит)");
        System.out.println(cacheableExample.getResult());
        System.out.println(cacheableExample.getResult());
        System.out.println(cacheableExample.getResult());
        // Как-то сложно( Вот в скале можно просто lazy val написать)))
        System.out.println("");

        /** Задание 27 */
        System.out.println("Задание 27");
        TestAsync testAsync = context.getBean(TestAsync.class);
        testAsync.runTask1();
        testAsync.runTask2();
        System.out.println("");


		context.close();

	}



}
