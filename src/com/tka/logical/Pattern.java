package com.tka.logical;

public class Pattern {
	public static void main(String[] args) {

		for (int i = 2; i <= 4; i++) {
			int num = i * 100;
			System.out.println(num);
			for (int j = 2; j <= i + 1; j++) {
				System.out.print(num * j + " ");
			}
			System.out.println();
		}
	}
}
