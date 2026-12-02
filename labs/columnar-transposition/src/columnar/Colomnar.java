package columnar;
import java.util.Random;

/** Refactored from the original numeric-key transposition lab. */
public class Colomnar {
    private static int[] order(String key) {
        int n=key.length();
        if(n<2||n>9) throw new IllegalArgumentException("Use a permutation of 1..n, n=2..9");
        int[] order=new int[n]; boolean[] seen=new boolean[n];
        for(int i=0;i<n;i++) {
            int rank=key.charAt(i)-'1';
            if(rank<0||rank>=n||seen[rank]) throw new IllegalArgumentException("Invalid permutation");
            seen[rank]=true; order[rank]=i;
        }
        return order;
    }
    public static String keymanage(String seed,int length) {
        if(length<2||length>9) throw new IllegalArgumentException("Use 2..9 columns");
        Random random=new Random(seed.hashCode());
        StringBuilder key=new StringBuilder();
        while(key.length()<length) {
            String digit=Integer.toString(random.nextInt(length)+1);
            if(key.indexOf(digit)<0) key.append(digit);
        }
        return key.toString();
    }
    public static String encrypt(String key,String text) {
        int[] columns=order(key); StringBuilder out=new StringBuilder();
        for(int col:columns) for(int i=col;i<text.length();i+=columns.length) out.append(text.charAt(i));
        return out.toString();
    }
    public static String decrypt(String key,String cipher) {
        int[] columns=order(key); char[] out=new char[cipher.length()]; int pos=0;
        for(int col:columns) for(int i=col;i<out.length;i+=columns.length) out[i]=cipher.charAt(pos++);
        return new String(out);
    }
    public static void main(String[] args) {
        if(args.length==0) {
            String p="attack at dawn!",key="3142";
            String c=encrypt(key,p);
            if(!decrypt(key,c).equals(p)||!encrypt("3142","abcdefg").equals("bfdaecg")) throw new AssertionError("Transposition");
            System.out.println("Ciphertext: "+c);
            System.out.println("Recovered: "+decrypt(key,c));
            System.out.println("PASS");
            return;
        }
        if(args.length!=3||!(args[0].equals("enc")||args[0].equals("dec"))) throw new IllegalArgumentException("enc|dec <numeric key> <text>");
        System.out.println(args[0].equals("enc")?encrypt(args[1],args[2]):decrypt(args[1],args[2]));
    }
}
