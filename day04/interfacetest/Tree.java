package interfacetest;

import countable.Countable;

public class Tree implements Countable{
	private String name;
	private int count;
	
	
	Tree(String name, int count){
		this.name = name;
		this.count = count;
	}
	
	@Override
	public void count() {
		// TODO Auto-generated method stub
		System.out.printf("%s가 %d그루 있다.\n", name, count);
	}
	public void ripen() {
		System.out.printf("%d그루 %s에 열매가 잘 익었다.\n", count, name);		
	}
	
}
