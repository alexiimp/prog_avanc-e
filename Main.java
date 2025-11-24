import java.io.*;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.BufferedReader;
import java.lang.String;

public class Main {

	public static void main(String[] args) {
		Semaphore sem = new SemaphoreBinaire(1);
		// TODO Auto-generated method stub
		Affichage TA = new Affichage("AAA",sem);
		Affichage TB = new Affichage("BB",sem);
		Affichage TC = new Affichage("CCCC",sem);
		Affichage TD = new Affichage("DDD",sem);

		TA.start();
		TC.start();
		TB.start();
		TD.start();


	}

}
