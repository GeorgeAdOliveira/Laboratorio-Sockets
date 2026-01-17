import java.io.*;
import java.net.*;
import java.util.Scanner;

public class MessageClient {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            Scanner sc = new Scanner(System.in);

            boolean encerrar = false;

            while (!encerrar) {

                System.out.print("Digite o numero da mensagem (0 aleatoria): ");
                int numero = sc.nextInt();

                System.out.print("Encerrar conexao? (true/false): ");
                encerrar = sc.nextBoolean();

                out.writeInt(numero);
                out.writeBoolean(encerrar);

                int tipo = in.readInt();
                String resposta = in.readUTF();

                System.out.println();

                if (tipo == 1) {
                    System.out.println("Mensagem: " + resposta.trim());
                } else {
                    System.out.println("Erro: " + resposta.trim());
                }

                System.out.println();
            }

            socket.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("Erro ao conectar ao servidor.");
        }
    }
}
