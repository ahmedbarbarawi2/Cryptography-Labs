package classical;
public class KasiskiAudit { public static void main(String[] args) { Kasiski k=new Kasiski(); for(String t:new String[]{"abcxyzabcxyzabc","abc","ABC!XYZ ABC XYZ ABC"}) {k.DataProcessing(t);k.Strings_freq_add(Kasiski.ciphertext);k.find_key_gcd();} } }
