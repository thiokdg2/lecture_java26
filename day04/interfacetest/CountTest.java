package interfacetest;

public class CountTest {

	public static void main(String[] args) {
		Bird b = new Bird("뻐꾸기", 5);
		Bird b2 = new Bird("독수리", 2);
		Tree t = new Tree("사과나무", 10);
		Tree t2 = new Tree("밤나무", 7);
		
		b.count();
		b2.count();
		t.count();
		t2.count();
		
		
		b.fly();
		b2.fly();
		
		t.ripen();
		t2.ripen();
	}

}
