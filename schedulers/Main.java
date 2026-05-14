

public class Main {
    public static void main(String[] args) {
        FIFO.run("text_files/fifo.txt");
        SJF.run("text_files/sjf.txt");
        STCF.run("text_files/stcf.txt");
        RR.run("text_files/rr.txt", 3);

        String[] textFiles = new String[] {"text_files/test1.txt", "text_files/test2.txt"};
        for (String tf : textFiles){
            FIFO.run(tf);
            SJF.run(tf);
            STCF.run(tf);
            // parse arg, if empty or bad, just use 3 as default, otherwise allow arg
            int arg = 3;
            if (!args[0].isEmpty()){
                arg = Integer.parseInt(args[0]);
            }
            RR.run(tf, arg);
        }
    }
}
/*
USE THIS VERSION OF MAIN IF RUNNING WITH INTELLIJ DUE TO RELATIVE PATHING.
OTHERWISE JUST RUN THE APP USING my run.sh script. Or you can just run the commands
in the shell script directly and play with the particular arg for RoundRobin epochs
*/
/*
public class Main {
    public static void main(String[] args) {
        FIFO.run("src/text_files/fifo.txt");
        SJF.run("src/text_files/sjf.txt");
        STCF.run("src/text_files/stcf.txt");
        RR.run("src/text_files/rr.txt", 3);

        String[] textFiles = new String[] {"src/text_files/test1.txt", "src/text_files/test2.txt"};
        for (String tf : textFiles){
            FIFO.run(tf);
            SJF.run(tf);
            STCF.run(tf);

            // parse arg, if empty or bad, just use 3 as default, otherwise allow arg
            int arg = 3;
            if (!args[0].isEmpty()){
                arg = Integer.parseInt(args[0]);
            }
            RR.run(tf, arg);
        }
    }
}
*/