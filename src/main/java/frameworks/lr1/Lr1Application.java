package frameworks.lr1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import tasks.*;

@SpringBootApplication
@AutoConfiguration
public class Lr1Application {

	public static void main(String[] args) {
		SpringApplication.run(Lr1Application.class, args);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

		/** Задание 1 */
		TestHelloService testHelloService =  context.getBean("testHelloService", TestHelloService.class);
		testHelloService.saySmth();

		/** Задание 2 */
		GreetingService greetingService = context.getBean(GreetingService.class);
		greetingService.saySmth();

		/** Задание 3 */
		UserService userService = context.getBean(UserService.class);
		userService.printUser();

		/** Задание 4 */
		ProductService productService = context.getBean(ProductService.class);
		productService.printProduct();

		/** Задание 5 дублирует предыдущие */

		/** Задание 6 */
		DatabaseService databaseService = context.getBean(DatabaseService.class);
		databaseService.printDbName();

		/** Задание 7 */
		PrinterUser printerUser = context.getBean(PrinterUser.class);
		printerUser.usePrinter();

		/** Задание 9 */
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

		/** Задание 10 */
		//Уничтожение в конце логов
		LifeCycleExample lifeCycleExample = context.getBean(LifeCycleExample.class);


		/** Задание 12 дублирует 7*/

		/** Задание 13 дублирует 10*/

		/** Задание 14 */
		ReadConfigExample readConfigExample = context.getBean(ReadConfigExample.class);
		readConfigExample.printName();

		/** Задание 15 */
		MethodAutowired methodAutowired = context.getBean(MethodAutowired.class);
		// В начале логов есть сообщение "Hello from MethodAutowiredDep" от создания нашего бина

		/** Задание 16 */
		MyClass myClass = context.getBean(MyClass.class);
		myClass.getVoice();




		context.close();

	}



}
