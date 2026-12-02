package des;
public class Main {
    public static void main(String[] args) {
        DES des=new DES();
        if(args.length==0) {
            String key="133457799BBCDFF1", p="0123456789ABCDEF";
            String c=des.transform(p,key,false);
            if(!c.equals("85E813540F0AB405") || !des.transform(c,key,true).equals(p))
                throw new AssertionError("DES known-answer test");
            if(!des.roundKeys(key)[0].equals("000110110000001011101111111111000111000001110010"))
                throw new AssertionError("Round 1 key");
            System.out.println("Ciphertext: "+c);
            System.out.println("Recovered: "+des.transform(c,key,true));
            System.out.println("PASS: known-answer and reverse round keys");
            return;
        }
        if(args.length!=3 || !(args[0].equals("enc")||args[0].equals("dec")))
            throw new IllegalArgumentException("enc|dec <16-hex key> <16-hex block>");
        System.out.println(des.transform(args[2],args[1],args[0].equals("dec")));
    }
}
