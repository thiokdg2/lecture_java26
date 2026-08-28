package acount;

import java.util.List;

public class AccountFileDao implements AccountDao{

	@Override
	public boolean insertAccount(String owner, String password, int balance) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Account> selectAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Account selectByNo(int accountNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Account> selectByOwner(String owner) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deposit(int accoutNo, int amount) throws NoAccountException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean withdraw(int accountNo, int amount) throws NoAccountException {
		// TODO Auto-generated method stub
		return false;
	}

}
