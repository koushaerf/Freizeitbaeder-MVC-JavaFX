package business;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class FreizeitbaederModel {
	public FreizeitbaederModel() {
		
	}



	private Freizeitbad freizeitbad;
	
	
	
	public void schreibeFreizeitbaederInCsvDatei() throws Exception {
		
	BufferedWriter aus = new BufferedWriter(
	new FileWriter("Freizeitbaeder.csv", true));
	aus.write(this.freizeitbad.gibFreizeitbadZurueck(';')+"\n");
	aus.flush();
	aus.close();
	
	}



	public Freizeitbad getFreizeitbad() {
		return freizeitbad;
	}



	public void setFeizeitbad(Freizeitbad freizeitbad) {
		this.freizeitbad = freizeitbad;
	}

}
