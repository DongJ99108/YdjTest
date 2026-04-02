package ex02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;




/*
[2단계: 자료구조 활용] - 아파트 관리비 계산 프로그램
○ 요구사항: 자바의 자료구조를 사용하고 자바 클래스를 활용하여 도서 대출 연체 처리 프로그
램을 아래 요구조건에 맞는 기능을 수행하는 프로그램을 작성합니다
○ 조건:
*/
//입력 data : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드
//출력 : 동호수,세대주명,전기요금,수도요금,총관리비,평형명
//전기요금 = 전기사용량 * 120
//수도요금 = 수도사용량 * 900
//총관리비 = 기본관리비 + 전기요금 + 수도요금
//평형명 = A:20평형, B:30평형, C:40평형, D:50평형
// 금액은 소수이하 두자리로 반올림
// 모든 기능은 class 에 구현한다.
// 선형자료구조인 ArrayList 를 사용하여 전체 데이터를 한번에 처리한다
/*
101-1201,김도윤,250,18,50000,A
102-1502,이하린,310,22,65000,B
103-1803,박서아,420,30,80000,C
*/

interface Ipo {
	void input();
	void process();
	void output();
}

class AptVo {
	// 입력 data : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드
	// 101-1201,김도윤,250,18,50000,A
	private String dongHo;
	private String name;
	private int    elec;
	private int    water;
	private int    pay;
	private String pCode;
	
	//출력 : 전기요금,수도요금,총관리비,평형명
	private double elecMon;
	private double waterMon;
	private double totMon;
	private String pName;
	
	public AptVo(String dongHo, String name, int elec, int water, int pay, String pCode) {
		super();
		this.dongHo = dongHo;
		this.name = name;
		this.elec = elec;
		this.water = water;
		this.pay = pay;
		this.pCode = pCode;
	}

	@Override
	public String toString() {
		return "Apt [dongHo=" + dongHo + ", name=" + name + ", elec=" + elec + ", water=" + water + ", pay=" + pay
				+ ", pCode=" + pCode + ", elecMon=" + elecMon + ", waterMon=" + waterMon + ", totMon=" + totMon
				+ ", pName=" + pName + "]";
	}

	public String getDongHo() {
		return dongHo;
	}

	public void setDongHo(String dongHo) {
		this.dongHo = dongHo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getElec() {
		return elec;
	}

	public void setElec(int elec) {
		this.elec = elec;
	}

	public int getWater() {
		return water;
	}

	public void setWater(int water) {
		this.water = water;
	}

	public int getPay() {
		return pay;
	}

	public void setPay(int pay) {
		this.pay = pay;
	}

	public String getpCode() {
		return pCode;
	}

	public void setpCode(String pCode) {
		this.pCode = pCode;
	}

	public double getElecMon() {
		return elecMon;
	}

	public void setElecMon(double elecMon) {
		this.elecMon = elecMon;
	}

	public double getWaterMon() {
		return waterMon;
	}

	public void setWaterMon(double waterMon) {
		this.waterMon = waterMon;
	}

	public double getTotMon() {
		return totMon;
	}

	public void setTotMon(double totMon) {
		this.totMon = totMon;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}
	
}
class AptMoney implements Ipo {
	
	List<AptVo> aptList = new ArrayList<>();

	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		System.out.println("입력:동호수 세대주명 전기사용량 수도사용량 기본관리비 평형코드");
		
		int i = 0;
		while(true) {
			String line = in.nextLine();
			if(line.equals("quit")) {
				System.out.println();
				break;
			}
			String [] li = line.trim().split(",");
			String dongHo = li[0].trim();
			String name   = li[1].trim();
			int    elec   = Integer.parseInt( li[2].trim() );
			int    water  = Integer.parseInt( li[3].trim() );
			int    pay    = Integer.parseInt( li[4].trim() );
			String pCode  = li[5].trim();
			
			AptVo aptVo = new AptVo(dongHo, name, elec, water, pay, pCode);
			
			aptList.add( aptVo );
			i++;
			
			
		} // while end
		
	} // input end

	@Override
	public void process() {
		
		for (int i = 0; i < aptList.size(); i++) {
			AptVo vo = aptList.get(i);
			//전기요금 = 전기사용량 * 120
			vo.setElecMon( vo.getElecMon() * 120 );
			
			//수도요금 = 수도사용량 * 900
			vo.setWaterMon( vo.getWater() * 900 );
			
			//총관리비 = 기본관리비 + 전기요금 + 수도요금
			vo.setTotMon( vo.getPay() + vo.getElecMon() + vo.getWaterMon() );
			
			//평형명 = A:20평형, B:30평형, C:40평형, D:50평형
			String pNe = vo.getpName();
			switch(vo.getpCode()) {
			case "A":pNe = "20평형"; break;
			case "B":pNe = "30평형"; break;
			case "C":pNe = "40평형"; break;
			case "D":pNe = "50평형"; break;
			}
			vo.setpName(pNe);
			
		}
		
	}

	@Override
	public void output() {
		String title = "동호수 세대주명 전기요금 수도요금 총관리비 평형명";
		String fmt   = "%s %s %.2f %.2f %.2f %s\n";
		System.out.println(title);
		for (AptVo aptVo : aptList) {
			 System.out.printf(fmt, aptVo.getDongHo(), aptVo.getName(), aptVo.getElecMon(), aptVo.getWaterMon(), aptVo.getTotMon(),
					 aptVo.getpName());
		 
		}
		
	}
	
}



public class Level02 {
	
	public static void main(String[] args) {
		
		AptMoney a = new AptMoney();
		a.input();
		a.process();
		a.output();
		
		
		
	}

}

























