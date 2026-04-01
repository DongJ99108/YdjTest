package ex01;

/*
[1단계: 프로그래밍 언어 활용] - 도서 대출 연체 처리 프로그램
○ 요구사항: 자바 클래스를 활용하여 도서 대출 연체 처리 프로그램을 아래 요구조건에 맞는 기
능을 수행하는 프로그램을 작성합니다
○ 조건:
*/
//입력 data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
//출력 : 회원번호,이름,도서명,대출일수,대출등급,회원구분명
//대출일수 = 현재날짜 기준으로 대출일로부터 지난 일수
//대출등급 = 7일 이하 정상, 8~14일 주의, 15일 이상 연체
//회원구분명 = A:일반회원, B:우수회원, C:특별회원
//날짜 형식은 yyyyMMdd
//모든 기능은 class 에 구현한다.
//입력 DATA 1줄을 입력받고 결과 1줄로 출력합니다
/*
101,최수빈,자바의정석,20260110,20260117,A
102,한지호,스프링입문,20260201,20260208,B
103,오세라,파이썬기초,20260301,20260308,C
*/
interface Ipo {
	void input();
	void process();
	void output();
}

class Library {
	
	//Fields
	//입력 data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
	private int num;
	private String name;
	private String bookName;
	private int date;
	private int lastDate;
	private char nameCode;
	
	//출력 : 회원번호,이름,도서명,대출일수,대출등급,회원구분명
	private int datea;
	private String warning;
	private String member;
	
	// Constructor
	public Library(int num, String name, String bookName, int date, int lastDate, char nameCode) {
		super();
		this.num = num;
		this.name = name;
		this.bookName = bookName;
		this.date = date;
		this.lastDate = lastDate;
		this.nameCode = nameCode;
	}

	// teString
	@Override
	public String toString() {
		return "Library [num=" + num + ", name=" + name + ", bookName=" + bookName + ", date=" + date + ", lastDate="
				+ lastDate + ", nameCode=" + nameCode + ", datea=" + datea + ", warning=" + warning + ", member="
				+ member + "]";
	}

	// Getter Setter
	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public int getDate() {
		return date;
	}

	public void setDate(int date) {
		this.date = date;
	}

	public int getLastDate() {
		return lastDate;
	}

	public void setLastDate(int lastDate) {
		this.lastDate = lastDate;
	}

	public char getNameCode() {
		return nameCode;
	}

	public void setNameCode(char nameCode) {
		this.nameCode = nameCode;
	}

	public int getDatea() {
		return datea;
	}

	public void setDatea(int datea) {
		this.datea = datea;
	}

	public String getWarning() {
		return warning;
	}

	public void setWarning(String warning) {
		this.warning = warning;
	}

	public String getMember() {
		return member;
	}

	public void setMember(String member) {
		this.member = member;
	}
	
}

public class Level01 {

	public static void main(String[] args) {
		
		// private LevelVo l;
		
		
		
		
		
		
		
		
		
	}

}























