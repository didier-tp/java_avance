package tp.market.my_server.my_task;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;
import tp.market.core.model.MyStockMarket;
import tp.market.core.model.Stock;
import tp.market.message.EndReadLoopException;
import tp.market.message.MyMessageWithLengthAndDataBuffer;
import tp.market.message.MySimpleMessage;

import java.io.*;
import java.net.Socket;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class MyOrderCollectorSocketTask implements Runnable {
    private Socket socketClient;


    public MyOrderCollectorSocketTask(Socket socketClient){
        this.socketClient=socketClient;
    }
    @Override
    public void run() {
       // à coder librement en Tp
        System.out.println("MyOrderCollectorSocketTask.run");
        try {
            InputStream in = socketClient.getInputStream();
            OutputStream out = socketClient.getOutputStream();
            DataInputStream dataIn = new DataInputStream(in);
            DataOutputStream dataOut = new DataOutputStream(out);

            boolean stop=false;
            while(!stop){

                String requestMessage = null;
                try {
                    requestMessage = MySimpleMessage.readSimpleMessage(dataIn);
                } catch (EndReadLoopException e) {
                    System.out.println("connexion socket fermée");
                    stop=true;
                }

                if(requestMessage!=null)
                switch (requestMessage) {
                    case "what_time":
                        String currentTime = "current time (server side) is "
                                + LocalTime.now().toString();
                        MySimpleMessage.writeSimpleMessage(dataOut,currentTime);
                        System.out.println("what_time response sent : "+currentTime);
                        break;
                    case "stock_list":
                        List<Stock> listeActions = new ArrayList<>(MyStockMarket.getInstance().getStockMap().values());
                        //retourner réponse au format json
                        JsonMapper jsonMapper = JsonMapper.builder().build();
                        String listeActionAsJsonString = jsonMapper.writeValueAsString(listeActions);
                        MySimpleMessage.writeSimpleMessage(dataOut,listeActionAsJsonString);
                       /*
                       //retourner réponse au format "serialisation java":
                        MyMessageWithLengthAndDataBuffer.writeMessageWithSerializedData(dataOut,
                                                                                "liste_actions_cac40",
                                                                                     listeActions);*/
                        break;
                }
            } //fin de while(!stop)

        } catch (IOException e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
    }
}
