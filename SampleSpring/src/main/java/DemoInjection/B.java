package DemoInjection;

import org.springframework.stereotype.Component;

@Component
public class B {
	public B() {
		System.out.println("B class");	}
	public void bMethod() {
		System.out.println("B method calls");
	}
}
