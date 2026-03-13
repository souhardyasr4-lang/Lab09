class Display {

    synchronized void print(String name){

        String words[] = {"I","Love","Java","Very","Much"};

        for(String w : words){
            System.out.println(name + ": " + w);

            try{
                Thread.sleep(500);
            }
            catch(Exception e){}
        }
    }
}

class Thread1 extends Thread{

    Display d;

    Thread1(Display d){
        this.d = d;
    }

    public void run(){
        d.print("Thread 1");
    }
}

class Thread2 extends Thread{

    Display d;

    Thread2(Display d){
        this.d = d;
    }

    public void run(){
        d.print("Thread 2");
    }
}

public class ThreadExtension {

    public static void main(String args[]){

        Display d = new Display();

        Thread1 t1 = new Thread1(d);
        Thread2 t2 = new Thread2(d);

        t1.start();
        t2.start();
    }
}