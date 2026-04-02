package ex01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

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
	private String date;
	private String lastDate;
	private String nameCode;
	
	//출력 : 회원번호,이름,도서명,대출일수,대출등급,회원구분명
	private long datea;
	private String warning;
	private String member;
	
	// Constructor
	public Library(int num, String name, String bookName, String date, String lastDate, String nameCode) {
		super();
		this.num = num;
		this.name = name;
		this.bookName = bookName;
		this.date = date;
		this.lastDate = lastDate;
		this.nameCode = nameCode;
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
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getLastDate() {
		return lastDate;
	}
	public void setLastDate(String lastDate) {
		this.lastDate = lastDate;
	}
	public String getNameCode() {
		return nameCode;
	}
	public void setNameCode(String nameCode) {
		this.nameCode = nameCode;
	}
	public long getDatea() {
		return datea;
	}
	public void setDatea(long days) {
		this.datea = days;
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
	// toString
	@Override
	public String toString() {
		return "Library [num=" + num + ", name=" + name + ", bookName=" + bookName + ", date=" + date + ", lastDate="
				+ lastDate + ", nameCode=" + nameCode + ", datea=" + datea + ", warning=" + warning + ", member="
				+ member + "]";
	}


	
	
}

class Product implements Ipo {
	
	private Library l;

	@Override
	public void input() {
		
		//입력 data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
		// 101,최수빈,자바의정석,20260110,20260117,A
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력:회원번호,이름,도서명,대출일,반납예정일,회원구분");
		String line = in.nextLine();
		String [] li = line.trim().split(",");
		int    num      = Integer.parseInt(li[0].trim());
		String name     = li[1].trim();
		String bookName = li[2].trim();
		String date     = li[3].trim();
		String lastDate = li[4].trim();
		String nameCode = li[5].trim();
		
		l               = new Library(num, name, bookName, date, lastDate, nameCode);
		System.out.println(l);
		
		
		
		
	}

	@Override
	public void process() {
		
		//대출일수 = 현재날짜 기준으로 대출일로부터 지난 일수
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate startDate = LocalDate.parse(l.getDate(), formatter);
        LocalDate now = LocalDate.now(); // 2026년 기준 실행 시점의 오늘 날짜
        
        long days = ChronoUnit.DAYS.between(startDate, now);
        l.setDatea(days);
        // System.out.println(days);
		
		
		//대출등급 = 7일 이하 정상, 8~14일 주의, 15일 이상 연체
        String grade = "";
        if (days <= 7) { 
        	grade = "정상";
        } else { 
        	if (7 < days && days <= 14) {
        			grade = "주의";
        	} else { 
        	grade = "연체";
        	}
        }
        l.setWarning(grade);
		
		//회원구분명 = A:일반회원, B:우수회원, C:특별회원
		String nameCode = l.getNameCode().toUpperCase();
		String member = "";
		switch (nameCode) {
		case "A": member = "일반회원"; break;
		case "B": member = "우수회원"; break;
		case "C": member = "특별회원"; break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + nameCode);
		}
		l.setMember(member);
		
		
	}

	@Override
	public void output() {
		//출력 : 회원번호,이름,도서명,대출일수,대출등급,회원구분명
		String title = "회원번호 이름 도서명 대출일수 대출등급 회원구분명";
		String fmt   = "%d %s %s %s %s %s";
		System.out.println(title);
		System.out.printf(fmt, l.getNum(), l.getName(), l.getBookName(), l.getDatea(), l.getWarning(), l.getMember());
		
	}
	
}






public class Level01 {

	public static void main(String[] args) {
		
		Product l = new Product();
		l.input();
		l.process();
		l.output();
		
		
		
		
		
		
		
		
		
	}

}























