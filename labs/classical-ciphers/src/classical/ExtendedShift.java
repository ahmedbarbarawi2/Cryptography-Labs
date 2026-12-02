package classical;
import java.util.Random;

/** Original extended character alphabet, with stateless reversible transformations. */
public class ExtendedShift {
    private static final String[] characters_shift2 = {
		    "A","B","C","D","E","F","G","H","I","J","K","L","M",
		    "N","O","P","Q","R","S","T","U","V","W","X","Y","Z",
		    "a","b","c","d","e","f","g","h","i","j","k","l","m",
		    "n","o","p","q","r","s","t","u","v","w","x","y","z",
		    "0","1","2","3","4","5","6","7","8","9",
		    "!","@","#","$","%","^","&","*","(",")",
		    "_","+","-","=","{","}","[","]",";",":",
		    "'","\"","\\","|",",",".","<",">","/","?"
		    
		};
    private static final String ALPHABET=String.join("",characters_shift2);
    public static int keyFromSeed(String seed) { return new Random(seed.hashCode()).nextInt(ALPHABET.length()); }
    public static String transform(String text,int shift,boolean decrypt) {
        int n=ALPHABET.length(), k=Math.floorMod(shift,n);
        StringBuilder out=new StringBuilder();
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i); int index=ALPHABET.indexOf(c);
            out.append(index<0 ? c : ALPHABET.charAt(Math.floorMod(index+(decrypt?-k:k),n)));
        }
        return out.toString();
    }
    public static void main(String[] args) {
        if(args.length==0) {
            String p="Hello, Lab 2026!"; String c=transform(p,15,false);
            if(!transform(c,15,true).equals(p)||!transform("ABC",1,false).equals("BCD")) throw new AssertionError("Shift");
            System.out.println("Alphabet size: "+ALPHABET.length());
            System.out.println("Ciphertext: "+c);
            System.out.println("Recovered: "+transform(c,15,true));
            System.out.println("PASS");
            return;
        }
        if(args.length!=3||!(args[0].equals("enc")||args[0].equals("dec"))) throw new IllegalArgumentException("enc|dec <shift> <text>");
        System.out.println(transform(args[2],Integer.parseInt(args[1]),args[0].equals("dec")));
    }
}
