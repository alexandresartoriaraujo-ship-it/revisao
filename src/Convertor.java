import java.lang.classfile.constantpool.IntegerEntry;

public class Convertor {
    static void main() {
        double Real = Integer.parseInt(IO.readln("Qual é o valor em real: "));

       double Dolar;
       double Euro;

       Dolar = Real / 5.08;
       Euro = Real / 6.86;

       IO.println(String.format("O valor Solicitado:" + "%.2f",Real));
        IO.println(String.format("O valor do Euro:" + "%.2f",Euro));
        IO.println(String.format("O valor do Dolar:" + "%.2f",Dolar));

    }
}
