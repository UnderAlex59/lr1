package tasks;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;

@Component
public class FactoryBeanExample implements FactoryBean<MyClass> {
    @Override
    public MyClass getObject() throws Exception {
        MyClass myClass = new MyClass();
        myClass.message = "Сообщение вставлено в FactoryBeanExample";
        return myClass;
    }

    @Override
    public Class<?> getObjectType() {
        return MyClass.class;
    }
}

