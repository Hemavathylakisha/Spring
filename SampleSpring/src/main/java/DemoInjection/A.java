package DemoInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class A {
	
	private B obj;
	
	@Autowired
	public A(B obj) {
		System.out.println("A class");	}
	
	public void aMethod() {
		obj.bMethod();
		System.out.println("A method calls");
	}
	
}
