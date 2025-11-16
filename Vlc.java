class audioplay extends Thread
{
    public void run()
    {
        for (int i = 0; i <= 100; i++)
        {
            System.out.println("Audio started " + i + "%");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class vedioplay extends Thread
{
    public void run()
    {
        for (int i = 0; i <= 100; i++)
        {
            System.out.println("Video started " + i + "%");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class timerplay extends Thread
{
    public void run()
    {
        for (int i = 0; i <= 100; i++)
        {
            System.out.println("Timer started " + i + "%");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Vlc
{
    public static void main(String args[])
    {
        audioplay t1 = new audioplay();
        vedioplay t2 = new vedioplay();
        timerplay t3 = new timerplay();

        t1.start();
        t2.start();
        t3.start();
    }
}