package gui;
import java.io.IOException;

import business.Freizeitbad;
import business.FreizeitbaederModel;
import javafx.stage.Stage;
import ownUtil.PlausiException;

public class FreizeitbaederControl {
	private FreizeitbaederView view;
	private FreizeitbaederModel model;
	
	
	 public FreizeitbaederControl(Stage primaryStage){
		 this.model= new FreizeitbaederModel();
		 this.view = new FreizeitbaederView(this, model, primaryStage);
	    }
	 
	public void schreibeFreizeitbaederInDatei(String typ){
		 try{
		 if("csv".equals(typ)){
		 // Aufruf des Models zum Schreiben des
		 // Freizeitbads in die Datei des vorgegebenen
		 // Typs und Ausgabe der Meldung
			 model.schreibeFreizeitbaederInCsvDatei();
			 view.zeigeInformationsfensterAn("Freizeit wurde gespeichet!!!");
		 }
		 else{
			 
		 view.zeigeInformationsfensterAn("Noch nicht implementiert!");
		 }
		 }
		 catch(IOException exc){
			view.zeigeFehlermeldungsfensterAn("IO","IOException beim Speichern!");
		 }
		 catch(Exception exc){
		 view.zeigeFehlermeldungsfensterAn("Unbekannt", "Unbekannter Fehler beim Speichern!");
		 }
		 }
	 public void nehmeFreizeitbadAuf(){
		   	try{
		   		this.model.setFeizeitbad(new Freizeitbad(
		   			view.getTxtName().getText(), 
		  	        view.getTxtGeoeffnetVon().getText(),
		  	        view.getTxtGeoeffnetBis().getText(),
		   		    view.getTxtBeckenlaenge().getText(),
		   		    view.getTxtWassTemperatur().getText()));
		   		view.zeigeInformationsfensterAn("Das Freizeitbad wurde aufgenommen!");
		      	}
		      	catch(PlausiException exc){
		      		view.zeigeFehlermeldungsfensterAn(exc.getPlausiTyp() + "er ", exc.getMessage());
		    	}
		   }

}
