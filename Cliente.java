import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress servidor = InetAddress.getByName("localhost");
            int porta = 12345;
            Scanner scanner = new Scanner(System.in);

            while(true){
                System.out.println("Digite um número: ");
            double num1 = scanner.nextDouble();
            scanner.nextLine(); // consome Enter

            System.out.println("Digite o segundo número: ");
            double num2 = scanner.nextDouble();
            scanner.nextLine(); // consome Enter

            System.out.println("Digite a operação(+,-,*,/): ");
            char op = scanner.next().charAt(0);
            scanner.nextLine(); // consome Enter

            String mensagem = num1 + "," + num2 + "," + op;

            //String msg1 = String.valueOf(num1);
            byte[] dados = mensagem.getBytes();
            DatagramPacket pacote = new DatagramPacket(dados, dados.length, servidor, porta);
            socket.send(pacote);

            byte[] saida = new byte[1024];
            DatagramPacket pacoteRecebido = new DatagramPacket(saida, saida.length);
            socket.receive(pacoteRecebido);

            String mensagem2 = new String(pacoteRecebido.getData()).trim();

            System.out.println("Resultado: " +mensagem2);

            System.out.println("Se quiser sair digite 'exit' se não digite qualquer coisa: ");
            String palavra = scanner.nextLine();

            if(palavra.equalsIgnoreCase("exit")){
                System.out.println("Até a próxima: ");
                break;
            }
            }

            socket.close();

        } catch (Exception e) {
        }
    }
}
