package com.tka.logical;

public class FirstDuplicate {
	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44, 55, 33, 22, 11, 22 };

		for (int i = 1; i < arr.length; i++) {
			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					System.out.println(arr[i]);
					return;
				}
			}
		}
	}
}
