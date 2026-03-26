import java.util.Scanner;

public class cadastro {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		String nome, email;
		int idade;
		
		System.out.println("Olá, hoje vamos realizar seu cadastro, por favor informe as informações abaixo: ");
		
		System.out.print("Digite seu nome: ");
        nome = in.nextLine();
		
		System.out.print("Digite seu email: ");
		email = in.nextLine();
		
		System.out.print("Digite sua idade: ");
		idade = in.nextInt();
		
		System.out.println("===== Usuario Cadastrado =====");
		System.out.println("Nome: " + nome);
		System.out.println("Idade: " + idade);
		System.out.println("email: " + email);
		System.out.println("===============================");

	}

}
