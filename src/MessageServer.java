import java.io.*;
import java.net.*;
import java.util.*;

public class MessageServer {

    private static List<String> mensagens = new ArrayList<>();

    public static void main(String[] args) {
        try {
            carregarMensagens("mensagens.txt");

            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Servidor iniciado na porta 5000...");

            while (true) {
                Socket cliente = serverSocket.accept();
                new Thread(new ClienteHandler(cliente)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void carregarMensagens(String arquivo) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(arquivo));
        int total = Integer.parseInt(br.readLine());

        for (int i = 0; i < total; i++) {
            mensagens.add(br.readLine());
        }
        br.close();
    }

    static class ClienteHandler implements Runnable {

        private Socket socket;

        ClienteHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                Random random = new Random();

                boolean encerrar;

                do {
                    int numero = in.readInt();
                    encerrar = in.readBoolean();

                    if (numero < 0 || numero > mensagens.size()) {
                        out.writeInt(0);
                        out.writeUTF(formatar(
                                "Erro: numero invalido. Intervalo valido: 0 a " + mensagens.size()
                        ));
                    } else {
                        String msg;
                        if (numero == 0) {
                            msg = mensagens.get(random.nextInt(mensagens.size()));
                        } else {
                            msg = mensagens.get(numero - 1);
                        }
                        out.writeInt(1);
                        out.writeUTF(formatar(msg));
                    }

                } while (!encerrar);

                socket.close();

            } catch (IOException e) {
                System.out.println("Cliente desconectado.");
            }
        }

        private String formatar(String texto) {
            return String.format("%-100s", texto);
        }
    }
}
