package tp.thread;

public class MyCounterV1 implements Runnable{
    private boolean even=false;
    private int max=25;

    public MyCounterV1(boolean even,int max){
        this.even=even;
        this.max=max;
    }



    @Override
    public void run() {
        int compteur=even?0:1;
       /* if(even) compteur = 0;
        else compteur = 1;*/
        while(compteur<=max){
            System.out.print(" " + compteur);
            compteur+=2;
        }
    }

    public static void main(String[] args) {

        MyCounterV1 counterV1Pair=new MyCounterV1(true,25);
        MyCounterV1 counterV1Impair=new MyCounterV1(false,25);
        Thread tPair = new Thread(counterV1Pair); tPair.start();
        Thread tImpair = new Thread(counterV1Impair); tImpair.start();

        /*
         Thread.ofPlatform().start(new MyCounterV1(true,25));
         Thread.ofPlatform().start(new MyCounterV1(false,25));
        */

        /*
        Thread tPair = Thread.ofVirtual().start(new MyCounterV1(true,25));
        Thread tImpair = Thread.ofVirtual().start(new MyCounterV1(false,25));
        try {
            tPair.join();
            tImpair.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        */
    }
}
