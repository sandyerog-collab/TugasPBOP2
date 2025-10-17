
package PraktikumP2;

public class Soal6 {
        public static void main(String[] args) {
        int a = 6;
        int b = 8;
        int hasilphytagoras = 0;
        int keliling;
        int c = 0;
        
        for(int i=0;i*i <= hasilphytagoras;i++){
            if (i * i == hasilphytagoras){
                c = i;
            }
        }
        hasilphytagoras = (a * a) + (b * b);
        keliling = a + b + c;
        
        System.out.println("hasil phytagoras : " + hasilphytagoras);
        System.out.println("hasil keliling : " + keliling);
    }
   
}
