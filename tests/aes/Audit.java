package aes;
import java.util.*;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
public class Audit {
 public static void main(String[] args) throws Exception {
  AES128 a=new AES128(); AES192 b=new AES192(); int tests=0;
  Random r=new Random(1234);
  for(int size:new int[]{16,24}) for(int len:new int[]{0,1,15,16,17,31,32,33,64}) for(String mode:new String[]{"ECB","CBC","CFB"}) {
   byte[] k=new byte[size],p=new byte[len],iv=new byte[16];r.nextBytes(k);r.nextBytes(p);r.nextBytes(iv);
   byte[] c=size==16? switch(mode){case "ECB"->a.encryptECB(p,k);case "CBC"->a.encryptCBC(p,k,iv);default->a.encryptCFB(p,k,iv);}:switch(mode){case "ECB"->b.encryptECB(p,k);case "CBC"->b.encryptCBC(p,k,iv);default->b.encryptCFB(p,k,iv);};
   byte[] d=size==16? switch(mode){case "ECB"->a.decryptECB(c,k);case "CBC"->a.decryptCBC(c,k,iv);default->a.decryptCFB(c,k,iv);}:switch(mode){case "ECB"->b.decryptECB(c,k);case "CBC"->b.decryptCBC(c,k,iv);default->b.decryptCFB(c,k,iv);};
   Cipher j=Cipher.getInstance("AES/"+mode+"/"+(mode.equals("CFB")?"NoPadding":"PKCS5Padding"));
   if(mode.equals("ECB"))j.init(Cipher.ENCRYPT_MODE,new SecretKeySpec(k,"AES"));else j.init(Cipher.ENCRYPT_MODE,new SecretKeySpec(k,"AES"),new IvParameterSpec(iv));
   if(!Arrays.equals(d,p)||!Arrays.equals(c,j.doFinal(p)))throw new AssertionError(size+" "+len+" "+mode);
   tests++;
  }
  for(String s:new String[]{"0","GG","-1"}){try{AES128.hexToBytes(s);throw new AssertionError();}catch(IllegalArgumentException e){tests++;}try{AES192.hexToBytes(s);throw new AssertionError();}catch(IllegalArgumentException e){tests++;}}
  System.out.println("PASS: "+tests+" checks, including AES mode comparison against JCA and invalid hex");
 }
}
