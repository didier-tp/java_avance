package tp.market.mytrader;

import tools.jackson.databind.JavaType;
import tools.jackson.databind.json.JsonMapper;
import tp.market.core.model.Stock;
import tp.market.message.MyMessageWithLengthAndDataBuffer;
import tp.market.message.MySimpleMessage;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;

public class MyTraderSocketClient {
    static int port = 9632;

    public static void main(String[] args) {
        System.out.println("MyTraderSocketClient");
        // à facultativement coder en TP en toute liberté
        String host = (args.length>0)?args[0]:"localhost";
        InetAddress serveur = null;
        try {
            serveur = InetAddress.getByName(host);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
        try  (Socket socket = new Socket(serveur, port)){
            send_receive_message(socket);
        } catch (Exception e) {
            e.printStackTrace();
        } //try with auto_closeable resource=socket .
    }


    public static void send_receive_message(Socket socket) {
        try {
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            DataInputStream dataIn = new DataInputStream(in);
            DataOutputStream dataOut = new DataOutputStream(out);


            //send request to server:
            MySimpleMessage.writeSimpleMessage(dataOut,"what_time");
            System.out.println("what_time request sent , waiting for response ...");
            //waiting & retreive response:
            String currentTime = MySimpleMessage.readSimpleMessage(dataIn);
            System.out.println("responseMessage (current_time)="+currentTime);


            MySimpleMessage.writeSimpleMessage(dataOut,"stock_list");
            System.out.println("stock_list request sent , waiting for response ...");

            //waiting & retreive response:

            String listeActionsAsJsonString = MySimpleMessage.readSimpleMessage(dataIn);
            System.out.println("responseMessage (stock_list) au format json="+listeActionsAsJsonString);
            JsonMapper jsonMapper = JsonMapper.builder().build();
            JavaType stockListType = jsonMapper.getTypeFactory().constructCollectionType(List.class, Stock.class);
            List<Stock> listeAction = jsonMapper.readValue(listeActionsAsJsonString,stockListType);
            System.out.println("liste actions (java)=" + listeAction);

            /*
            //en version  "serailisation java":
            //lecture première partie du message de réponse (message texte):
            String responseMessage = MySimpleMessage.readSimpleMessage(dataIn);
            //lecture seconde partie du message de réponse (données sérialisée):
            List<Stock> listeActions = (List<Stock>) MyMessageWithLengthAndDataBuffer.readMessageDataObject(dataIn);
            System.out.println("responseMessage (stock_list)="+responseMessage + " " + listeActions);
            */

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
