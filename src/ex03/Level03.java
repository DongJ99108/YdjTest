package ex03;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;





/*
[3단계: 프로그래밍 언어 응용] - 영화 예매 처리 프로그램
○ 요구사항: 자바의 인터페이스를 implement 하여 자바 클래스를 활용하여 도서 대출 연체 처
리 프로그램을 아래 요구조건에 맞는 기능을 수행하는 프로그램을 작성합니다
○ 조건:
*/
// 입력data : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드
// 출력 : 예매번호,이름,영화명,총요금,할증액,최종결제금액,시간대명
// 총요금 = 기본요금 * 관람인원
// 할증액 = 시간대코드에 따라 총요금의 비율 적용
// M:조조 0%, D:일반 5%, N:심야 10%
// 최종결제금액 = 총요금 + 할증액
// 영화명 = A1:액션대작, R1:로맨스극장, C1:코미디쇼, H1:공포특집
// 시간대명 = M:조조, D:일반, N:심야
// 금액은 소수이하 두자리로 반올림
// 모든 기능은 class에 구현한다.
// 인터페이스 Ipo 기능 : input(), process(), output() 기능을 반드시 포함할 것
// 선형자료구조인 ArrayList 를 사용하여 전체 데이터를 한번에 처리한다
// 자료의 순서를 최종결제금액 기준 내림차순으로 정렬하여 출력
/*
T1001,유지호,A1,2,12000.0,M
T1002,한예린,R1,3,14000.0,D
T1003,송민준,H1,1,15000.0,N
*/

interface Ipo {
	void input();
	void process();
	void output();
	
}
class CineVo {
	// Fields
	// 입력 data : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드
	// T1001,유지호,A1,2,12000.0,M
	private String num;
	private String name;
	private String movCode;
	private int people;
	private double price;
	private String timeCode;
	
	// 출력 : 영화명,총요금,할증액,최종결제금액,시간대명
	private String movName;
	private double totPrice;
	private double plusPrice;
	private double finalPrice;
	private String timeName;
	// Constructor 생성자
	public CineVo(String num, String name, String movCode, int people, double price, String timeCode) {
		// super();
		this.num = num;
		this.name = name;
		this.movCode = movCode;
		this.people = people;
		this.price = price;
		this.timeCode = timeCode;
	}
	// toString
	@Override
	public String toString() {
		return "CineVo [num=" + num + ", name=" + name + ", movCode=" + movCode + ", people=" + people + ", price="
				+ price + ", timeCode=" + timeCode + ", movName=" + movName + ", totPrice=" + totPrice + ", plusPrice="
				+ plusPrice + ", finalPrice=" + finalPrice + ", timeName=" + timeName + "]";
	}
	// Getter Setter
	public String getNum() {
		return num;
	}
	public void setNum(String num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMovCode() {
		return movCode;
	}
	public void setMovCode(String movCode) {
		this.movCode = movCode;
	}
	public int getPeople() {
		return people;
	}
	public void setPeople(int people) {
		this.people = people;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getTimeCode() {
		return timeCode;
	}
	public void setTimeCode(String timeCode) {
		this.timeCode = timeCode;
	}
	public String getMovName() {
		return movName;
	}
	public void setMovName(String movName) {
		this.movName = movName;
	}
	public double getTotPrice() {
		return totPrice;
	}
	public void setTotPrice(double totPrice) {
		this.totPrice = totPrice;
	}
	public double getPlusPrice() {
		return plusPrice;
	}
	public void setPlusPrice(double plusPrice) {
		this.plusPrice = plusPrice;
	}
	public double getFinalPrice() {
		return finalPrice;
	}
	public void setFinalPrice(double finalPrice) {
		this.finalPrice = finalPrice;
	}
	public String getTimeName() {
		return timeName;
	}
	public void setTimeName(String timeName) {
		this.timeName = timeName;
	}
}
class Cinema implements Ipo {
	List<CineVo> cineList = new ArrayList<>();

	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		System.out.println("입력:예매번호 이름 영화코드 관람인원 기본요금 시간대코드");
		int i = 0;
		while (true) {
			String line = in.nextLine();
			if( line.equals("quit") ) {
				System.out.println();
				break;
			}
			String [] li    = line.trim().split(",");
			String num      = li[0].trim();
			String name     = li[1].trim();
			String movCode  = li[2].trim();
			int    people   = Integer.parseInt( li[3].trim() );
			double price    =  Double.parseDouble( li[4].trim() );
			String timeCode = li[5].trim();
			
			CineVo cineVo = new CineVo( num, name, movCode, people, price, timeCode );
			
			cineList.add( cineVo );
			i++;
		} // while end
		
	} // input

	@Override
	public void process() {
		for (int i = 0; i < cineList.size(); i++) {
			CineVo vo = cineList.get(i);
			// 총요금 = 기본요금 * 관람인원
			vo.setTotPrice( vo.getPrice() * vo.getPeople() );
			
			// 할증액 = 시간대코드에 따라 총요금의 비율 적용
			// M:조조 0%, D:일반 5%, N:심야 10%
			double plusPri = vo.getPlusPrice();
			switch(vo.getTimeCode()) {
			case "M": plusPri = ( vo.getTotPrice() * 0 ); break;
			case "D": plusPri = ( vo.getTotPrice() * 0.05); break;
			case "N": plusPri = ( vo.getTotPrice() * 0.10); break;
			}
			vo.setPlusPrice( plusPri );
			
			// 최종결제금액 = 총요금 + 할증액
			vo.setFinalPrice( vo.getTotPrice() + vo.getPlusPrice() );
			
			// 영화명 = A1:액션대작, R1:로맨스극장, C1:코미디쇼, H1:공포특집
			String movNe = vo.getMovName();
			switch(vo.getMovCode()) {
			case "A1": movNe = "액션대작"; break;
			case "R1": movNe = "로맨스극장"; break;
			case "C1": movNe = "코미디쇼"; break;
			case "H1": movNe = "공포특집"; break;
			}
			vo.setMovName( movNe );
			// 시간대명 = M:조조, D:일반, N:심야
			String timeNe = vo.getTimeName();
			switch(vo.getTimeCode()) {
			case "M": timeNe = "조조"; break;
			case "D": timeNe = "일반"; break;
			case "N": timeNe = "심야"; break;
			}
			vo.setTimeName( timeNe );
			
		}
		
	} // process

	@Override
	public void output() {
		String title = "예매번호 이름 영화명 총요금 할증액 최종결제금액 시간대명";
		String fmt   = "%s %s %s %.2f %.2f %.2f %s\n";
		System.out.println(title);
		for (CineVo cineVo : cineList) {
			 System.out.printf(fmt, cineVo.getNum(), cineVo.getName(), cineVo.getMovName(), cineVo.getTotPrice(), cineVo.getPlusPrice(),
					 cineVo.getFinalPrice(), cineVo.getTimeName());
		 
		}
	} // output
	
}

public class Level03 {

	public static void main(String[] args) {

		Cinema m = new Cinema();
		m.input();
		m.process();
		m.output();
		
	}

}

































