package aes;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;
public class Main {
    static void check(boolean ok,String label) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS: "+label);
    }
    public static void main(String[] args) {
        byte[] p=AES128.hexToBytes("00112233445566778899aabbccddeeff");
        byte[] k=AES128.hexToBytes("000102030405060708090a0b0c0d0e0f");
        byte[] k2=AES128.hexToBytes("000102030405060708090a0b0c0d0e0f1011121314151617");
        AES128 a=new AES128(); AES192 b=new AES192();
        byte[] c=a.encryptBlock(p,k), c2=b.encryptBlock(p,k2);
        check(AES128.bytesToHex(c).equalsIgnoreCase("69c4e0d86a7b0430d8cdb78070b4c55a"),"AES-128 known answer");
        check(AES128.bytesToHex(c2).equalsIgnoreCase("dda97ca4864cdfe06eaf70a0ec0d7191"),"AES-192 known answer");
        check(Arrays.equals(p,a.decryptBlock(c,k)),"AES-128 inverse");
        check(Arrays.equals(p,b.decryptBlock(c2,k2)),"AES-192 inverse");
        byte[] iv=new byte[16]; // Public test IV only.
        byte[] msg="educational sample!".getBytes(StandardCharsets.UTF_8);
        check(Arrays.equals(msg,a.decryptECB(a.encryptECB(msg,k),k)),"AES-128 ECB");
        check(Arrays.equals(msg,a.decryptCBC(a.encryptCBC(msg,k,iv),k,iv)),"AES-128 CBC");
        check(Arrays.equals(msg,a.decryptCFB(a.encryptCFB(msg,k,iv),k,iv)),"AES-128 CFB");
        check(Arrays.equals(msg,b.decryptECB(b.encryptECB(msg,k2),k2)),"AES-192 ECB");
        check(Arrays.equals(msg,b.decryptCBC(b.encryptCBC(msg,k2,iv),k2,iv)),"AES-192 CBC");
        check(Arrays.equals(msg,b.decryptCFB(b.encryptCFB(msg,k2,iv),k2,iv)),"AES-192 CFB");
    }
}
