package hill;
import java.util.Random;

/** Seed-based invertible matrix exercise from the second Hill lab. */
public class SeedDemo {
    static String keyFromSeed(String seed) {
        Random random=new Random(seed.hashCode());
        while(true) {
            int a=random.nextInt(26), b=random.nextInt(26), c=random.nextInt(26), d=random.nextInt(26);
            if(Hillcipher.gcd(Math.floorMod(a*d-b*c,26),26)==1)
                return new String(new char[]{(char)('a'+a),(char)('a'+b),(char)('a'+c),(char)('a'+d)});
        }
    }
    public static void main(String[] args) {
        String key=keyFromSeed("public-demo-seed");
        Hillcipher c=new Hillcipher();
        int[][] matrix=c.keymanage(key,Hillcipher.substuiotion);
        String encrypted=c.hillEncrypt(matrix,c.dataproceessing("help",Hillcipher.substuiotion));
        String recovered=c.hilldecrypt(matrix,c.dataproceessing(encrypted,Hillcipher.substuiotion));
        if(!recovered.equals("help"))throw new AssertionError("Seeded matrix");
        System.out.println("Demo key: "+key);
        System.out.println("Ciphertext: "+encrypted);
        System.out.println("Recovered: "+recovered);
        System.out.println("PASS");
    }
}
