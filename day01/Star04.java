package day01;

import java.util.Scanner;

public class Star04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = 0;
		System.out.print("숫자를 입력하세요 : ");
		num = sc.nextInt();
		
		for(int i = 1; i <= num; i++) {
		    
		    for(int j = 1; j <= i - 1; j++) {
		        System.out.print(" ");
		    }
		    
		    for(int k = 1; k <= num - i + 1; k++) {
		        System.out.print("*");
		    }
		    System.out.println(); 
		}
	}

}
