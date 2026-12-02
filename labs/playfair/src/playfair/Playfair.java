package playfair;
import java.util.Locale;

public class Playfair {
    private static final String[] ALPHABET = "abcdefghiklmnopqrstuvwxyz".split("");
    private static String normalize(String text) {
        return text.toLowerCase(Locale.ROOT).replace("j","i").replaceAll("[^a-z]","");
    }

    public static char[][] keymanagment(String s, String[] array) {
		s = normalize(s);
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (sb.indexOf(String.valueOf(c)) == -1) {// بنضيف الحرف اذا ما كان اله تكرار
				sb.append(c);
			}

		}
		char[][] key = new char[5][5];

		for (int i = 0; i < array.length; i++) {// founding the letter on the array and add it to the string
			char c = array[i].toLowerCase().charAt(0);
			if (sb.indexOf(String.valueOf(c)) == -1) {
				sb.append(c);

			}

		}

		String s1 = sb.toString();
		int index = 0;
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				key[i][j] = s1.charAt(index++);
			}
		}
		return key;

	}

    public static int[][] Pos(char c, char[][] key) {
		int[][] pos = new int[2][1];
		for (int row = 0; row < 5; row++) {
			for (int coloumn = 0; coloumn < 5; coloumn++) {
				if (key[row][coloumn] == c) {
					pos[0][0] = row;
					pos[1][0] = coloumn;
					return pos;
				}
			}
		}
		return null;
	}

    private static char filler(char c) { return c == 'x' ? 'q' : 'x'; }

    public static String prepare(String text) {
        text=normalize(text);
        StringBuilder pairs=new StringBuilder();
        for(int i=0;i<text.length();) {
            char a=text.charAt(i++);
            pairs.append(a);
            if(i==text.length() || text.charAt(i)==a) pairs.append(filler(a));
            else pairs.append(text.charAt(i++));
        }
        return pairs.toString();
    }

    public static String transform(String text,String keyword,boolean decrypt) {
        char[][] key=keymanagment(keyword,ALPHABET);
        if(decrypt) {
            text=text.toLowerCase(Locale.ROOT);
            if(!text.matches("[a-ik-z]*") || text.length()%2!=0)
                throw new IllegalArgumentException("Use even-length ciphertext with no j");
        } else text=prepare(text);
        StringBuilder out=new StringBuilder();
        int step=decrypt ? 4 : 1;
        for(int i=0;i<text.length();i+=2) {
            int[][] a=Pos(text.charAt(i),key), b=Pos(text.charAt(i+1),key);
            int ar=a[0][0],ac=a[1][0],br=b[0][0],bc=b[1][0];
            if(ar==br) { out.append(key[ar][(ac+step)%5]); out.append(key[br][(bc+step)%5]); }
            else if(ac==bc) { out.append(key[(ar+step)%5][ac]); out.append(key[(br+step)%5][bc]); }
            else { out.append(key[ar][bc]); out.append(key[br][ac]); }
        }
        return out.toString();
    }
    public static void main(String[] args) {
        if(args.length==0) {
            String p="hidethegoldinthetreestump", key="playfairexample";
            String c=transform(p,key,false);
            System.out.println("Ciphertext: "+c);
            System.out.println("Prepared plaintext: "+transform(c,key,true));
            if(!c.equals("bmodzbxdnabekudmuixmmouvif")) throw new AssertionError("Known example");
            if(!transform(transform("xx",key,false),key,true).equals(prepare("xx"))) throw new AssertionError("Repeated filler");
            System.out.println("PASS");
            return;
        }
        if(args.length!=3 || !(args[0].equals("enc")||args[0].equals("dec"))) throw new IllegalArgumentException("enc|dec <keyword> <text>");
        System.out.println(transform(args[2],args[1],args[0].equals("dec")));
    }
}
