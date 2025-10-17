
package PraktikumP2;

public class Soal9 {
        public static void main(String[] args) {
        double c = 10;
        double f = 15;
        double r = 5;
        double hasilckef;
        double hasilfkec;
        double hasilcker;
        double hasilrkec;
        double hasilfker;
        double hasilrkef;
        
        hasilckef = (c * 9.0/5 ) + 32;
        hasilfkec = (f - 32) + 5.0/9.0;
        hasilcker = c * 4/5.0;
        hasilrkec = r * 5.0/4;
        hasilfker = (f - 32) * 4/9.0;
        hasilrkef = (r * 4/9.0) + 32;
        
        System.out.println("hasil celcius ke fahrenheit : " + hasilckef);
        System.out.println("hasil fahrenheit ke celcius : " + hasilfkec);
        System.out.println("hasil celcius ke reamur : " + hasilcker);
        System.out.println("hasil reamur ke celcius : " + hasilrkec);
        System.out.println("hasil fahrenheit ke reamur : " + hasilfker);
        System.out.println("hasil reamur ke fahrenheit : " + hasilrkef);
    }
}
