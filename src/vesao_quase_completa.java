import java.util.Random;
import java.util.Scanner;

public class vesao_quase_completa {
	public static void main(String[] args) {
		System.out.println(
				"TEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEM          SYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYST");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEM          YSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE         SYSTEM  YSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE MSYSTEM          TEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE MSYSTEM          SYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYST");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTE MSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS                    MSYSTEMSYSTEMSYSTEM SYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS       JOKENPÔ        SYSTEMSYSTEMSYSTE MSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS                    E SYSTEMSYSTEMSYSTE MSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS                    T MSYSTEMSYSTESYSTE SYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYS    YSTEMSYST MSYSTEMSYS     ST EMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYS    YSTEMSYST MSYSTEMSYS EMS ST EMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEM          YSTEST MSYSTEMSYS EMS ST SYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS                    T MSYSTEMSYS EMS ST MSYSTEMSYSEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYS");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMS                    T MSYSTEMSYS EMS YS TEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEM");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYDT            EMS    YSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYST");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"TEMSYSTEMSYSSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSYSTEMSY");
		System.out.println(
				"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
		System.out.println();
		System.out.println(
				" 	                                                 O JOGO DETERMINA UM VENCEDOR COM BASE NAS REGRAS:");
		System.out.println();
		System.out.println(
				"                                                                      * Pedra ganha de Tesoura");
		System.out.println(
				"                                                                      * Papel ganha de Pedra  ");
		System.out.println(
				"                                                                      * Tesoura ganha de Papel");
		System.out.println();

		System.out.println("");
		System.out.println();
		System.out.println(
				"                                                                 APÓS SUA ESCOLHA SERÁ A MINHA VEZ");
		System.out.println();
		System.out.println();
		System.out.println("                                                                            BOA SORTE! :)");
		System.out.println();
		System.out.println(" DIGITE UMA DAS OPCÔES: (PEDRA) (PAPEL) (TESOURA) ");
		System.out.println();
		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		String escolhaUsuario = sc.nextLine().toLowerCase();
		System.out.println();
		boolean escolhaInvalida = !escolhaUsuario.equals("pedra") && !escolhaUsuario.equals("tesoura")
				&& !escolhaUsuario.equals("papel");

		while (escolhaInvalida) {
			System.out.println("ATENÇÂO AS REGRAS, DIGITE NOVAMENTE!");
			System.out.println();
			System.out.println("É SÉRIO ISSO?  VOCÊ DIGITOU: " + escolhaUsuario + "?");
			System.out.println();
			System.out.println();
			System.out.println("DIGITE NOVAMENTE!\n");

			escolhaUsuario = sc.nextLine().toLowerCase();
			escolhaInvalida = !escolhaUsuario.equals("pedra") && !escolhaUsuario.equals("tesoura")
					&& !escolhaUsuario.equals("papel");

		}
		String[] opcoes = { "pedra", "papel", "tesoura" };
		int computador = random.nextInt(3);
		String escolhaComputador = opcoes[computador];

		if (escolhaUsuario.equals(escolhaComputador)) {

			System.out.println("E EU ESCOLHO " + escolhaComputador + " OPA, TEMOS UM EMPATE ");
			System.out.println(
					"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			System.out.println();
			System.out.println(
					"                                                             SUA ESCOLHA FOI: " + escolhaUsuario);
			System.out.println();
			System.out.println();

			System.out.println("                                                             A MINHA ESCOLHA FOI: "
					+ escolhaComputador);
			System.out.println();
			System.out.println(
					"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			System.out.println();

		} else if ((escolhaUsuario.equals("pedra") && escolhaComputador.equals("tesoura"))
				|| (escolhaUsuario.equals("papel") && escolhaComputador.equals("pedra"))
				|| (escolhaUsuario.equals("tesoura") && escolhaComputador.equals("papel"))) {
			System.out.println(
					"E EU ESCOLHO >>>>>> " + escolhaComputador + " PA-RA-BÉNS!!, VOCÊ GANHOU, MAS FOI POR POUCO '°( ");
			System.out.println("""
					       ___________
					      '._==_==_=_.'
					      .-\\:      /-.
					     | (|:.     |) |
					      '-|:.     |-'
					        \\::.    /
					         '::. .'
					           ) (
					         _.' '._
					        `\"\"\"\"\"\"\"`
					""");
			System.out.println("""
					█████╗ █████╗ ███╗   ███╗██████╗ ███████╗ █████╗  ██████╗
					██╔════╝██╔══██╗████╗ ████║██╔══██╗██╔════╝██╔══██╗██╔═══██╗
					██║     ███████║██╔████╔██║██████╔╝█████╗  ███████║██║   ██║
					██║     ██╔══██║██║╚██╔╝██║██╔═══╝ ██╔══╝  ██╔══██║██║   ██║
					╚██████╗██║  ██║██║ ╚═╝ ██║██║     ███████╗██║  ██║╚██████╔╝
					 ╚═════╝╚═╝  ╚═╝╚═╝     ╚═╝╚═╝     ╚══════╝╚═╝  ╚═╝ ╚═════╝ """);
			System.out.println(
					"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			System.out.println();
			System.out.println(
					"                                                             SUA ESCOLHA FOI: " + escolhaUsuario);
			System.out.println();
			System.out.println();

			System.out.println("                                                             A MINHA ESCOLHA FOI: "
					+ escolhaComputador);
			System.out.println();
			System.out.println(
					"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			System.out.println();

		} else {

			System.out.println(" EU ESCOLHO " + escolhaComputador + " EU GANHEI!!! O SYSTEM É IMBATÍVEL ");
			System.out.println();
			System.out.println("""
					 ██████╗  █████╗ ███╗   ██╗██╗  ██╗███████╗██╗
					██╔════╝ ██╔══██╗████╗  ██║██║  ██║██╔════╝██║
					██║  ███╗███████║██╔██╗ ██║███████║█████╗  ██║
					██║   ██║██╔══██║██║╚██╗██║██╔══██║██╔══╝  ██║
					╚██████╔╝██║  ██║██║ ╚████║██║  ██║███████╗██║
					 ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝╚══════╝╚═╝
					""");

			System.out.println();
			System.out.println(
					"                                                             SUA ESCOLHA FOI: " + escolhaUsuario);
			System.out.println();
			System.out.println();

			System.out.println("                                                             A MINHA ESCOLHA FOI: "
					+ escolhaComputador);
			System.out.println();
			System.out.println(
					"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			System.out.println();

			sc.close();
		}

	}

}
