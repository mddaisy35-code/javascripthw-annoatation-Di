package daisyclinic;

import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Inject {
}

class Engine {
    void start() {
    System.out.println("Engine Started");
 }
}

class Car {
    @Inject
    Engine engine;
}

class Injector {
    static void inject(Object obj) throws Exception {
    Field[] fields = obj.getClass().getDeclaredFields();

      for (Field f : fields) {
      if (f.isAnnotationPresent(Inject.class)) {
                f.setAccessible(true);
                f.set(obj, new Engine());
     }
   }
 }
}

public class Homework {
    public static void main(String[] args) throws Exception {
     Car c = new Car();
    Injector.inject(c);
     c.engine.start();
     System.out.println("Car is Running");
    }
}