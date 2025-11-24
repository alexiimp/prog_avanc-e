/**
 * 
 */
import java.io.*;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.BufferedReader;
import java.lang.String;


class Exclusion{};
public class Affichage extends Thread{
	String texte; 
	static Semaphore semaphore =  new SemaphoreBinaire(1);
    static Exclusion exclusionMutuelle = new Exclusion();
	Semaphore mysem;
	public Affichage (String txt, Semaphore sem){texte=txt;mysem=sem;}
	
	public void run(){

		mysem.syncWait();//section critique
		for (int i=0; i<texte.length(); i++){
			System./*RC*/out/*RC*/.print(texte.charAt(i));
			try {sleep(100);} catch(InterruptedException e){};
		}
		mysem.syncSignal();

	}
}
