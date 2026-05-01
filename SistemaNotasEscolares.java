import java.util.Scanner;
public class SistemaNotasEscolares {
	public static void main(String[] args) {
		Scanner Scanner = new Scanner(System.in);



		System.out.println("Coloque suas notas e veja a sua nota trimestral");


		//Notas

		float Nota1;
		float Nota2;
		float Nota3;

		Nota1 = Scanner.nextFloat();
		Nota2 = Scanner.nextFloat();
		Nota3 = Scanner.nextFloat();

		//Condições

		if (Nota1 > 10 || Nota2 > 10 || Nota3 > 10 || Nota1 < 0 || Nota2 < 0 || Nota3 < 0) {
			System.out.println("Apenas notas de 0 a 10");
			System.exit(0);
		}



		//impressão final
		float Result = ((Nota1 + Nota2 + Nota3) / 3);

		System.out.println(Result);




	}
}