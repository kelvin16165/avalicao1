

public class primeiraavaliacaokelvindias {
    public static void main(String[] args) {

        Double primeiranota = 8.5;

        System.out.printf("A primeira nota é %f" , primeiranota);;
        System.out.println("-");;

        Double segundanota = 7.9;

        System.out.printf("A sua segunda nota é %f" , segundanota);;
        System.out.println("-");;

        Double terceiranota = 7.8;

        System.out.printf("A sua terceira nota é %f" , terceiranota);;
        System.out.println("-");;

        Double quartanota = 10.0;

        System.out.printf("A sua quarta nota é %f" , quartanota);;
        System.out.println("-");;

        Double quintanota = 9.0;

        System.out.printf("A sua quinta nota é %f" , quintanota);;
        System.out.println("-");;

        Double sextanota = 9.8;

        System.out.printf("A sua sexta nota é %f" , sextanota);;
        System.out.println("-");;

        Double setimanota = 8.6;

        System.out.printf("A sua setima nota é %f" , setimanota);;
        System.out.println("-");;

        Double oitavanota = 10.0;

        System.out.printf("A sua oitava nota é %f" , oitavanota);
        System.out.println("-");;


        Double media1Bimestre = (primeiranota + segundanota)/2;;
        System.out.println("o resultado do primeiro bimestre foi:" + media1Bimestre);;

        Double media2Bimestre = (terceiranota + quartanota)/2;;
        System.out.println("o resultado do segundo bimestre foi: " + media2Bimestre);;

        Double media3Bimestre = (quintanota + sextanota)/2;;
        System.out.println("o resultado do terceiro bimestre foi: " + media3Bimestre);;

        Double media4Bimestre = ( setimanota + oitavanota)/2;;
        System.out.println("o resultado do quarto bimestre foi:" + media4Bimestre);;

        Double media1semestre = (media1Bimestre + media2Bimestre)/2;;
        System.out.println("o resultado do 1 semestre foi:" + media1semestre);;

        Double media2semestre = (media3Bimestre + media4Bimestre)/2;;
        System.out.println("o resultado do 2 semestre foi:" + media2semestre);;

        Double mediafinal = (media1semestre + media2semestre)/2;;
        System.out.println("o resultado da media final foi:" + mediafinal);;
    }
}
