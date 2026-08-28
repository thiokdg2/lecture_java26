package app;

import java.util.Scanner;

import acount.Account;
import acount.AccountMemDao;

public class DGConsoleBank01 {
	
	static String[] startMenu = {"0.종료", "1.계좌등록", "2.계좌조회", "3.입금", "4.출금"};
	static Scanner sc = new Scanner(System.in);
	
	static AccountMemDao accountDao = new AccountMemDao();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		welcomeMsg();
		startBankMenu();
		sayGoodBye();
	}
	private static void welcomeMsg() {
		System.out.println("DongGeon Console Bank에 오신 것을 환영합니다.");	
	}
	private static void startBankMenu() {
		while(true) {
			int menu = getMenu(startMenu);
			
			switch(menu) {
			case 1: //계좌등록
				menuAccountRegist();
				break;
			case 2: // 계좌조회
				menuAccountList();
				break;
			case 3: // 입금
				menuDeposit();
				break;
			case 4: // 출금
				menu();
				break;
			case 0: // 종료
				return; // break 사용시 switch 문에서 나가라는 뜻
				// 함수자체에서 나가기 위해 return 사용
				
			default: // 없는 메뉴 조회
				System.out.println("없는 메뉴입니다.");
				
			}
		}
	}
	
	
	
	private static void menuAccountList() {
		// 계좌 조회
		System.out.println("[계좌 조회]");
		showAccountList();
		
	}
	
	private static void showAccountList() {
		Account[] accountList = accountDao.selectAll();
		for(int i = 0; i < accountList.length; i++) {
			System.out.println(accountList[i]);
		}
	}
	
	private static void menuAccountRegist() {
		// 계좌 등록 : 계좌주 이름, 비밀번호, 초기 입금액
		System.out.println("[계좌 등록]");
		
		System.out.print("계좌주 : ");
		String owner = sc.nextLine();
		
		System.out.print("비밀번호 : ");
		String password = sc.nextLine();
		
		System.out.print("초기 입금액 : ");
		int amount = Integer.parseInt(sc.nextLine());
		
		if(accountDao.insertAccount(owner, password, amount)) {
			System.out.println("계좌를 등록했습니다.");
		}else {
			System.out.println("계좌를 등록할 수 없습니다.");
		}
		
	}
	private static void menuDeposit() {
		// 입금
		System.out.println("[입금]");
		showAccountList();
		
		// 계좌번호, 입금액
		System.out.print("계좌번호 : ");
		int accountNo = sc.nextInt();
		System.out.print("입금액 : ");
		int amount = sc.nextInt();
		
		sc.nextLine();
		
		// dao에게 입금요청
		if(accountDao.deposit(accountNo, amount)) {
			System.out.println("입금하였습니다.");
		}else {
			System.out.println("입금할 수 없습니다.");
		}
		
	}
	private static void menu() {
		
		
	}
	
	
	private static int getMenu(String[] menuList) {
		// 메뉴 출력
		System.out.println("-----------------------------------");
		for(int i = 0; i < menuList.length; i++) {
			System.out.println(menuList[i]);
			}
		System.out.println("-----------------------------------");
		// 메뉴 선택
		
		System.out.print(">> 메뉴 선택 : ");
		int menu = sc.nextInt(); 
		sc.nextLine(); // 남아있는 \n 삭제하려 사용
		
		return menu;
	}
	private static void sayGoodBye() {
		System.out.println("DongGeon Console Bank를 이용해주셔서 감사합니다.");
		
	}
	
	
}
