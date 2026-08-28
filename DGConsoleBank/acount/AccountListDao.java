package acount;

import java.util.ArrayList;
import java.util.List;

public class AccountListDao implements AccountDao{
	public static int noSeq = 111111;
	private List<Account> accountDB = new ArrayList<Account>();
	
	@Override
	public boolean insertAccount(String owner, String password, int balance) {
		// TODO Auto-generated method stub
		int no = noSeq++;
		accountDB.add(new Account(no, owner, password, balance));
		return true;
	}
	@Override
	public List<Account> selectAll() {
		// TODO Auto-generated method stub
		List<Account> accountList = new ArrayList<Account>();
		for(Account ac : accountDB) {
			accountList.add(ac);
		}
		return accountList;
	}
	@Override
	public Account selectByNo(int accountNo) {
		// TODO Auto-generated method stub
		for(Account ac : accountDB) {
			if(ac.getNo() == accountNo)
				return ac;
		}
		return null;
	}
	@Override
	public List<Account> selectByOwner(String owner) {
		// TODO Auto-generated method stub
		List<Account> accountList = new ArrayList<Account>();
		for(Account ac : accountDB) {
			if(ac.getOwner().equals(owner))
				accountList.add(ac);
		}
		return accountList;
	}
	@Override
	public boolean deposit(int accoutNo, int amount) throws NoAccountException {
		Account ac = selectByNo(accoutNo);
		if (ac != null) {
			// 입금처리
			ac.setBalance(ac.getBalance() + amount);
			return true;
		}
		
		// 없는 계좌번호임 -> 예외 객체 생성하여 던짐
		throw new NoAccountException(accoutNo);
	}
	@Override
	public boolean withdraw(int accountNo, int amount) throws NoAccountException {
		// TODO Auto-generated method stub
		return false;
	}
}
