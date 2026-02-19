package Questão2;

import java.util.ArrayList;

public class Teste {

	public static void main(String[] args) {
		
	Patio patio = new Patio();
	
	ArrayList<Deposito> depositoPatio = patio.getDeposito();
	
	Deposito dp1 = new Deposito(10,20,30);
	Deposito dp2 = new Deposito(10,20,30);
	Deposito dp3 = new Deposito(10,20,30);
	
	
	depositoPatio.add(dp1);
	depositoPatio.add(dp2);
	depositoPatio.add(dp3);
	
	System.out.println(patio.totalDeMaterial());

	}

}
