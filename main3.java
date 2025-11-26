package main3;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class main3 {
	
	public static void main (String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Yil giriniz. (2005-2024)");
		
		System.out.println("Parayi Giriniz.");
		
	int yil = scanner.nextInt();
	
	int para = scanner.nextInt();
	
	if (yil == 2005) {
		
		float dolar = para / 1.35f;
		
		float guncelkur = dolar * 42.44f;
		
		float dolarenf1 = ((dolar / 100f) * 73f) + dolar; 
		
		System.out.println("Guncel para : " + guncelkur);
		System.out.println("Dolar : " + para / 1.35f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf1);
	}
	
	else if (yil == 2006) {
		
		float dolar06 = para / 1.30f;
		
		float guncelkur06 = dolar06 * 42.44f;
		
		float dolarenf2 = ((dolar06 / 100f) * 63.8f) + dolar06;
		
		System.out.println("Guncel para : " + guncelkur06);
		System.out.println("Dolar : " + para / 1.30f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf2);
	}
	
	else if (yil == 2007) {
		
		float dolar07 = para / 1.30f;
		
		float guncelkur07 = dolar07 * 42.44f;
		
		float dolarenf3 = ((dolar07 / 100f) * 60.5f) + dolar07;
		
		System.out.println("Guncel para : " + guncelkur07);
		System.out.println("Dolar : " + para / 1.30f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf3);
	}
	
	else if (yil == 2008) {
		
		float dolar08 = para / 1.18f;
	
		float guncelkur08 = dolar08 * 42.44f;
		
		float dolarenf4 = ((dolar08 / 100f) * 53.9f) + dolar08;
			
		System.out.println("Guncel para : " + guncelkur08);
		System.out.println("Dolar : " + para / 1.18f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf4);
	
	}
	
	else if (yil == 2009) {
		
		float dolar09 = para / 1.69f;
		
		float guncelkur09 = dolar09 * 42.44f;
		
		float dolarenf5 = ((dolar09 / 100f) * 53.8f) + dolar09;
				
		System.out.println("Guncel para : " + guncelkur09);
		System.out.println("Dolar : " + para / 1.69f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf5);
		
	}
	
	else if (yil == 2010) {
		
		float dolar10 = para / 1.50f;
		
		float guncelkur10 = dolar10 * 42.44f;
		
		float dolarenf6 = ((dolar10 / 100f) * 50f) + dolar10;
		
		System.out.println("Guncel para : " + guncelkur10);
		System.out.println("Dolar : " + para / 1.50f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf6);
	}
	
	else if (yil == 2011) {
		
		float dolar11 = para / 1.59f;
		
		float guncelkur11 = dolar11 * 42.44f;
		
		float dolarenf7 = ((dolar11 / 100f) * 47.5f) + dolar11;
		
		System.out.println("Guncel para : " + guncelkur11);
		System.out.println("Dolar : " + para / 1.59f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf7);
	}
	
	else if (yil == 2012) {
		
		float dolar12 = para / 1.74f;
		
		float guncelkur12 = dolar12 * 42.44f;
		
		float dolarenf8 = ((dolar12 / 100f) * 43.3f) + dolar12;
		
		System.out.println("Guncel para : " + guncelkur12);
		System.out.println("Dolar : " + para / 1.74f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf8);
	}
	
	else if (yil == 2013) {
		
		float dolar13 = para / 1.77f;
		
		float guncelkur13 = dolar13 * 42.44f;
		
		float dolarenf9 = ((dolar13 / 100f) * 41f) + dolar13;
		
		System.out.println("Guncel para : " + guncelkur13);
		System.out.println("Dolar : " + para / 1.77f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf9);
	}
	
	else if (yil == 2014) {
		
		float dolar14 = para / 2.37f;
		
		float guncelkur14 = dolar14 * 42.44f;
		
		float dolarenf10 = ((dolar14 / 100f) * 38.9f) + dolar14;
		
		System.out.println("Guncel para : " + guncelkur14);
		System.out.println("Dolar : " + para / 2.37f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf10);
	}
	
	else if (yil == 2015) {
		
		float dolar15 = para / 2.59f;
		
		float guncelkur15 = dolar15 * 42.44f;
		
		float dolarenf11 = ((dolar15 / 100f) * 39f) + dolar15;
		
		System.out.println("Guncel para : " + guncelkur15);
		System.out.println("Dolar : " + para / 2.59f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf11);
	}
	
	else if (yil == 2016) {
		
		float dolar16 = para / 3.50f;
		
		float guncelkur16 = dolar16 * 42.44f;
		
		float dolarenf12 = ((dolar16 / 100f) * 37.1f) + dolar16;
		
		System.out.println("Guncel para : " + guncelkur16);
		System.out.println("Dolar : " + para / 3.50f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf12);
	}
	
	else if (yil == 2017) {
		
		float dolar17 = para / 3.64f;
		
		float guncelkur17 = dolar17 * 42.44f;
		
		float dolarenf13 = ((dolar17 / 100f) * 33.8f) + dolar17;
		
		System.out.println("Guncel para : " + guncelkur17);
		System.out.println("Dolar : " + para / 3.64f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf13);
	}
	
	else if (yil == 2018) {
		
		float dolar18 = para / 4.81f;
		
		float guncelkur18 = dolar18 * 42.44f;
		
		float dolarenf14 = ((dolar18 / 100f) * 31f) + dolar18;
		
		System.out.println("Guncel para : " + guncelkur18);
		System.out.println("Dolar : " + para / 4.81f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf14);
	}
	
	else if (yil == 2019) {
		
		float dolar19 = para / 5.68f;
		
		float guncelkur19 = dolar19 * 42.44f;
		
		float dolarenf15 = ((dolar19 / 100f) * 29f) + dolar19;
		
		System.out.println("Guncel para : " + guncelkur19);
		System.out.println("Dolar : " + para / 5.68f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf15);
	}
	
	else if (yil == 2020) {
		
		float dolar20 = para / 8.58f;
		
		float guncelkur20 = dolar20 * 42.44f;
		
		float dolarenf16 = ((dolar20 / 100f) * 25.9f) + dolar20;
		
		System.out.println("Guncel para : " + guncelkur20);
		System.out.println("Dolar : " + para / 8.58f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf16);
	}
	
	else if (yil == 2021) {
		
		float dolar21 = para / 11.4f;
		
		float guncelkur21 = dolar21 * 42.44f;
		
		float dolarenf17 = ((dolar21 / 100f) * 24.2f) + dolar21;
		
		System.out.println("Guncel para : " + guncelkur21);
		System.out.println("Dolar : " + para / 11.4f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf17);
	}
	
	else if (yil == 2022) {
		
		float dolar22 = para / 16.55f;
		
		float guncelkur22 = dolar22 * 42.44f;
		
		float dolarenf18 = ((dolar22 / 100f) * 15.5f) + dolar22;
		
		System.out.println("Guncel para : " + guncelkur22);
		System.out.println("Dolar : " + para / 16.55f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf18);
	}
	
	else if (yil == 2023) {
		
		float dolar23 = para / 28.82f;
		
		float guncelkur23 = dolar23 * 42.44f;
		
		float dolarenf19 = ((dolar23 / 100f) * 8.6f) + dolar23;
		
		System.out.println("Guncel para : " + guncelkur23);
		System.out.println("Dolar : " + para / 28.82f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf19);
	}
	
	else if (yil == 2024) {
		
		float dolar24 = para / 34.24f;
		
		float guncelkur24 = dolar24 * 42.44f;
		
		float dolarenf20 = ((dolar24 / 100f) * 5.3f) + dolar24;
		
		System.out.println("Guncel para : " + guncelkur24);
		System.out.println("Dolar : " + para / 28.82f + " " + "- - - -" +
		" Dolar Enf : " + dolarenf20);
	}
	
	else {
		
		System.out.println("Gecersiz yil girildi.");
	}
		
	
	
				
		
		
		
		
		
		
		
		
}
}