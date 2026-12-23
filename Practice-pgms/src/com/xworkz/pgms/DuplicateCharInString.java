package com.xworkz.pgms;

public class DuplicateCharInString {
	public static void main(String[] args) {

		String s = "aa bb c dd";

		char ch[] = s.toCharArray();

		for (int i = 0; i < ch.length; i++) {
			int count = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j] && ch[i] != ' ') {
					count++;
					ch[j] = ' ';
				}
			}
			if (count > 1) {
				System.out.print(ch[i]);
			}
		}
	}
}
