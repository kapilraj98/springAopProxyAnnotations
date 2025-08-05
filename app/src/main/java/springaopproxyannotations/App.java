package springaopproxyannotations;

import java.lang.reflect.Proxy;

import springaopproxyannotations.cglib.CgClass;
import springaopproxyannotations.classes.Man;
import springaopproxyannotations.classes.Person;
import springaopproxyannotations.classes.PersonInvocationHandler;


public class App {

      public static void main(String[] args) {
       Man kapil= new Man("Kapil", 25, "Delhi", "India");
       ClassLoader kapilClassLoader = kapil.getClass().getClassLoader();
       Class[] interfaces = kapil.getClass().getInterfaces();
       Person proxykapil = (Person) Proxy.newProxyInstance(kapilClassLoader, interfaces, new PersonInvocationHandler(kapil));
       proxykapil.introduce(kapil.getName());
//       CgClass.main(args);
   }
}
