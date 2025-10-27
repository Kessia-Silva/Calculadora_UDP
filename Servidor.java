import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
    public static void main(String[] args) {

        int porta = 12345;
            
        try {
            
            DatagramSocket servidor = new DatagramSocket(porta);
            System.out.println("[SERVIDOR] Aguardando mensagens na porta " + porta + "...");

            while (true) { 
                 byte[] entrada = new byte[1024];
                 byte[] saida = new byte[1024];

            // Recebendo pacote do cliente
            DatagramPacket pacoteRecebido = new DatagramPacket(entrada, entrada.length);
            servidor.receive(pacoteRecebido);

            String mensagem = new String(pacoteRecebido.getData()).trim();

            String[] parte = mensagem.split(","); //// separa em ["10", "5", "+"]
            double num1 = Double.parseDouble(parte[0]);
            double num2 = Double.parseDouble(parte[1]);
            char op = parte[2].charAt(0);

            Calculadora calc = new Calculadora();
            calc.atribuir(num1, num2, op);
            double resultado = calc.calcular();

            saida = String.valueOf(resultado).getBytes();
            DatagramPacket pacoteEnviado = new DatagramPacket(saida, saida.length, pacoteRecebido.getAddress(), pacoteRecebido.getPort());
            servidor.send(pacoteEnviado);
            }
        
        } catch (Exception e) {
            e.printStackTrace();

        }
       
    }
}
