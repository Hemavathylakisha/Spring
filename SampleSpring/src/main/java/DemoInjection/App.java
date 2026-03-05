package DemoInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import DemoInjection.BeanConfig;

public class App {
	public static void main( String[] args )
    {
		ApplicationContext context=new AnnotationConfigApplicationContext(BeanConfig.class);
    
		A obj=context.getBean(A.class);
		//obj.aMethod();
		
    }
    
}
