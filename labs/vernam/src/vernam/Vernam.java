package vernam;
import java.util.HexFormat;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;

/** Equal-length byte XOR. Educational Vernam demonstration, not a key management system. */
public class Vernam {
    public static byte[] xor(byte[] message,byte[] key) {
        if(message.length!=key.length) throw new IllegalArgumentException("Key and message must have equal byte length");
        byte[] out=new byte[message.length];
        for(int i=0;i<message.length;i++) out[i]=(byte)(message[i]^key[i]);
        return out;
    }
    public static void main(String[] args) {
        HexFormat hex=HexFormat.of();
        byte[] p="HELLO".getBytes(StandardCharsets.US_ASCII), k=hex.parseHex("0102030405");
        byte[] c=xor(p,k);
        if(!hex.formatHex(c).equals("49474f484a") || !Arrays.equals(p,xor(c,k))) throw new AssertionError("XOR test");
        System.out.println("Ciphertext: "+hex.formatHex(c));
        System.out.println("Recovered: "+new String(xor(c,k),StandardCharsets.US_ASCII));
        System.out.println("PASS");
    }
}
