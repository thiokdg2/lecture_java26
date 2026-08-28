package dataAccessObject;

public class OracleDao implements DataAccessObject {

	@Override
	public void select() {
		// TODO Auto-generated method stub
		System.out.println("OracleDB에서 검색");
	}

	@Override
	public void insert() {
		// TODO Auto-generated method stub
		System.out.println("OracleDB에서 삽입");
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		System.out.println("OracleDB에서 업데이트");
	}

	@Override
	public void delete() {
		// TODO Auto-generated method stub
		System.out.println("OracleDB에서 검색");
	}

}
