package beansInitialize;

public class beanLifeCycle {

	public void postConstruct() {
		System.out.println("Invoked after Creation");
	}

	public void preDestroy() {
		System.out.println("Invoked before Creation");
	}
	
	public void test() {
		System.out.println("Test");
	}
}