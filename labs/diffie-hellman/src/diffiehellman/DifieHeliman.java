package diffiehellman;
import java.math.BigInteger;

/** Corrected modular-exponentiation version of the original classroom lab. */
public class DifieHeliman {
    public BigInteger R(BigInteger exponent,BigInteger p,BigInteger g) {
        return g.modPow(exponent,p);
    }
    public BigInteger Key(BigInteger publicValue,BigInteger exponent,BigInteger p) {
        return publicValue.modPow(exponent,p);
    }
    public static void main(String[] args) {
        // Public toy parameters from the original example; never use for real secrets.
        BigInteger p=BigInteger.valueOf(23),g=BigInteger.valueOf(5),a=BigInteger.valueOf(6),b=BigInteger.valueOf(15);
        DifieHeliman dh=new DifieHeliman();
        BigInteger ra=dh.R(a,p,g),rb=dh.R(b,p,g);
        BigInteger ka=dh.Key(rb,a,p),kb=dh.Key(ra,b,p);
        if(!ra.equals(BigInteger.valueOf(8))||!rb.equals(BigInteger.valueOf(19))||!ka.equals(kb)||!ka.equals(BigInteger.valueOf(2))) throw new AssertionError("DH example");
        System.out.println("Alice public: "+ra+"; Bob public: "+rb);
        System.out.println("Matching toy shared value: "+ka);
        System.out.println("PASS");
    }
}
