package interfacetest;

public class Bird implements Countable {
	private String name;
	private int count;
	
	Bird(String name, int count){
		this.name = name;
		this.count = count;
	}
	
	@Override
	public void count() {
		// TODO Auto-generated method stub
		System.out.printf("%s가 %d마리 있다.\n", name, count);
	}

	public void fly() {
		System.out.printf("%d마리 %s가 날아간다\n", count, name);
	}
}
