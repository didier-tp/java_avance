package tp.thread;

import java.util.concurrent.locks.ReentrantLock;

public class MyCounterV2 implements Runnable{
    private boolean even=false;
    private int max=25;

    //ne pas oublier le mot clef static pour un seul verrou même si deux instances de la classe MyCounterV2
    private static ReentrantLock lockChacunSonTour = new ReentrantLock(true);

    public MyCounterV2(boolean even, int max){
        this.even=even;
        this.max=max;
    }


    public static void microPauseNanoS(int nbNs){
        try { Thread.sleep(0 , nbNs); }
          catch (InterruptedException e) {   throw new RuntimeException(e);  }
    }

    @Override
    public void run() {
        int compteur=even?0:1;
       /* if(even) compteur = 0;
        else compteur = 1;*/
        while(compteur<=max){
            lockChacunSonTour.lock();
            System.out.print(" " + compteur);
            compteur+=2;
            //micro pause ultra courte (1 nano seconde) le temps d'éviter le lock() immédiatement après le unlock() du meme thread
            microPauseNanoS(1);
            lockChacunSonTour.unlock();
        }
    }

    public static void main(String[] args) {

        MyCounterV2 counterV1Pair=new MyCounterV2(true,25);
        MyCounterV2 counterV1Impair=new MyCounterV2(false,25);
        Thread tPair = new Thread(counterV1Pair);
        Thread tImpair = new Thread(counterV1Impair);
        tPair.start(); tImpair.start();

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
