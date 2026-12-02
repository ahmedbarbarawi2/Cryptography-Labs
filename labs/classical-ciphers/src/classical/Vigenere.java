package classical;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Vigenere {
	static ArrayList<Integer> plaintext = new ArrayList<>();
	static ArrayList<Integer> ciphertext = new ArrayList<>();
	static ArrayList<Integer> Key = new ArrayList<>();

	public static String read_seed() {
		String lastLine = "";
		try (Scanner scanner = new Scanner(new File(
				"plaintext.txt"))) {
			while (scanner.hasNextLine()) {
				lastLine = scanner.nextLine();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return lastLine;
	}

	public static void key_manage(String keyy) {
		int key_length = keyy.length();
		keyy=keyy.toLowerCase();
		if (plaintext.size() > 0) {
			for (int i = 0; i < plaintext.size(); i++) {
				Key.add(((int) keyy.charAt(i % key_length)-'a'));
			}

		} else {
			for (int i = 0; i < ciphertext.size(); i++) {
				Key.add((int) (keyy.charAt(i % key_length) -'a'));
			}
		}

	}

	public static void readplaintext(String path) {
		if (path.isEmpty()) {
			path = "plaintext.txt";
		}
		try {
			 
			File file = new File(path);
			Scanner input = new Scanner(file);
			while (input.hasNextLine()) {
				String line = input.nextLine();
				for (int i = 0; i < line.length(); i++) {
					char c = line.charAt(i);
					if (c >= 97 && c <= 122) {
						int char_value = (int) c - 97;
						plaintext.add(char_value);
					}
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void readplaintextfromconsole(String text) {
		text = text.toLowerCase(java.util.Locale.ROOT);
		Scanner input = new Scanner(text);
		
		while (input.hasNextLine()) {
			String line = input.nextLine();
			for (int i = 0; i < line.length(); i++) {
				char c = line.charAt(i);
				if (c >= 97 && c <= 122) {
					int char_value = (int) c - 97;
					plaintext.add(char_value);
				}
			}

			
		}

	}

	public static void readciphertext(String path) {
		if (path.isEmpty()) {
			path = "ciphertext.txt";
		}
		try {
			File file = new File(path);
			Scanner input = new Scanner(file);
			while (input.hasNextLine()) {
				String line = input.nextLine();
				for (int i = 0; i < line.length(); i++) {
					char c = line.charAt(i);
					if (c >= 97 && c <= 122) {
						int char_value = (int) c - 97;
						ciphertext.add(char_value);
					}

				}
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void readciphertextfromconsole(String text) {
		Scanner input = new Scanner(text);
		while (input.hasNextLine()) {
			String line = input.nextLine();
			for (int i = 0; i < line.length(); i++) {
				char c = line.charAt(i);
				if (c >= 97 && c <= 122) {
					int char_value = (int) c - 97;
					ciphertext.add(char_value);
				} 

			}
		}

	}

	public void encryptiontofile (String path)  {
		if (path.isEmpty()) {
			path = "ciphertext.txt";
		}
		File file = new File(path);
		try (PrintWriter writer = new PrintWriter(java.nio.file.Files.newBufferedWriter(file.toPath(), java.nio.charset.StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.CREATE_NEW, java.nio.file.StandardOpenOption.WRITE));) {
			for (int i=0;i<plaintext.size();i++) {
				char cipher =(char)( mymod((plaintext.get(i)+Key.get(i)),26)+'a');
				writer.write(cipher);
				
			}
		
	} catch (IOException e) {
		System.out.println(e.getMessage());
	
	
	}
		
	}

	public void encryptiontoconsol ()  {
			for (int i=0;i<plaintext.size();i++) {
				char cipher = (char)(mymod((plaintext.get(i)+Key.get(i)),26)+'a');
				System.out.print(cipher);
				
			}
		
	
	}
		
	public void decryptiontofile (String path)  {
		if (path.isEmpty()) {
			path = "plaintext.txt";
		}
		File file = new File(path);
		try (PrintWriter writer = new PrintWriter(java.nio.file.Files.newBufferedWriter(file.toPath(), java.nio.charset.StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.CREATE_NEW, java.nio.file.StandardOpenOption.WRITE));) {
			for (int i=0;i<ciphertext.size();i++) {
				char cipher =(char)( mymod((ciphertext.get(i)-Key.get(i)),26)+'a');
				writer.write(cipher);
				
			}
		
	} catch (IOException e) {
		System.out.println(e.getMessage());
	
	
	}
		
	}

	public void decryptiontoconsol ()  {
			for (int i=0;i<ciphertext.size();i++) {
				char cipher = (char)(mymod((ciphertext.get(i)-Key.get(i)),26)+'a');
				System.out.print(cipher);
				
			}
		
	
	}
		
 

	public static int mymod (int x , int y) {
        if (y <= 0) throw new IllegalArgumentException("Modulus must be positive");
        return Math.floorMod(x, y);
    }

}
