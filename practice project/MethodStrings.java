package core;

public class MethodStrings {
	public static void main(String[] args) {
		String name = "Luffy";
		System.out.println(name);
		
		//length returns the length of the string
		System.out.println(name.length());
		
		//charAt returns the charcter at the position
		System.out.println(name.charAt(0));
		
		//lower and upper case 
		System.out.println(name.toLowerCase());
		System.out.println(name.toUpperCase());
		
		String ps1 = "hello";
		String ps2 = "HELLO";
		
		//equals to compare a two values
		System.out.println(ps1.equals(ps2));
		
		System.out.println(ps1.equalsIgnoreCase(ps2));
		
		//contains checks if string contains a substring
		System.out.println(ps1.contains("llo"));
		
		//substring extract part of string
		System.out.println(ps1.substring(1,3));
		
		// replace method replace part of string
		System.out.println(ps1.replace("h", "g"));
		
		//start with and end with 
		System.out.println(ps1.startsWith("hel"));
		System.out.println(ps2.endsWith("LO"));
		
		//trim remove a extra spaces from start and end
		
		String s = "       Hello World       ";
		System.out.println(s);
		System.out.println(s.trim());
		
	}
}