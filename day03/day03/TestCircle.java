package day03;

import java.util.Scanner;

public class TestCircle {

	public static void main(String[] args) {
		// 원의 반지름 입력 받기
		Scanner sc = new Scanner(System.in);
		System.out.print("원의 반지름 : ");
		double radius = sc.nextDouble();
		
		double area = radius;
		
		// 원의 객체 생성
//		Circle c = new Circle(radius);
		
		// 원의 면적을 계산하여 출력
//		double area = c.getArea();
		System.out.printf("반지름이 %.1f인 원의 넓이는 %.2f입니다. \n", radius, area );
	}

}
