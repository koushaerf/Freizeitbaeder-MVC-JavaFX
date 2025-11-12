package gui;


import business.Freizeitbad;
import business.FreizeitbaederModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;


public class FreizeitbaederView {
	
	private FreizeitbaederControl control;
	private FreizeitbaederModel model;
	  public FreizeitbaederView(FreizeitbaederControl control, FreizeitbaederModel model,Stage primaryStage) {
		  	Scene scene = new Scene(this.pane, 560, 340);
		  	primaryStage.setScene(scene);
	    	primaryStage.setTitle("Verwaltung von Freizeitb�dern");
	    	
	    	this.initKomponenten();
			this.initListener();
			this.control = control;
			this.setModel(model);
			primaryStage.show();
	}

	//---Anfang Attribute der grafischen Oberflaeche---
    private Pane pane     				= new  Pane();
    private Label lblEingabe    	 	= new Label("Eingabe");
    private Label lblAnzeige   	 	    = new Label("Anzeige");
    private Label lblName 				= new Label("Name:");
    private Label lblGeoeffnetVon   	= new Label("Ge�ffnet von:");
    private Label lblGeoeffnetBis  	 	= new Label("Ge�ffnet bis:");
    private Label lblBeckenlaenge   	= new Label("Beckenl�nge:");
    private Label lblWassTemperatur  	= new Label("Wassertemperatur:");
    private TextField txtName 	 		= new TextField();
    private TextField txtGeoeffnetVon	= new TextField();
    private TextField txtGeoeffnetBis	= new TextField();
    private TextField txtBeckenlaenge	= new TextField();
    private TextField txtWassTemperatur	= new TextField();
    private TextArea txtAnzeige  		= new TextArea();
    private Button btnEingabe 		 	= new Button("Eingabe");
    private Button btnAnzeige 		 	= new Button("Anzeige");
    private MenuBar mnbrMenuLeiste  	= new MenuBar();
    private Menu mnDatei             	= new Menu("Datei");
    private MenuItem mnItmCsvExport 	= new MenuItem("csv-Export");
    private MenuItem mnItmTxtExport 	= new MenuItem("txt-Export");
    //-------Ende Attribute der grafischen Oberflaeche-------
    
    // speichert temporaer ein Objekt vom Typ Freizeitbad
    private Freizeitbad freizeitbad;
    
    private void initKomponenten(){
       	// Labels
    	lblEingabe.setLayoutX(20);
    	lblEingabe.setLayoutY(40);
    	Font font = new Font("Arial", 24); 
    	lblEingabe.setFont(font);
    	lblEingabe.setStyle("-fx-font-weight: bold;"); 
    	lblAnzeige.setLayoutX(310);
    	lblAnzeige.setLayoutY(40);
      	lblAnzeige.setFont(font);
       	lblAnzeige.setStyle("-fx-font-weight: bold;"); 
       	lblName.setLayoutX(20);
    	lblName.setLayoutY(90);
    	lblGeoeffnetVon.setLayoutX(20);
    	lblGeoeffnetVon.setLayoutY(130);
    	lblGeoeffnetBis.setLayoutX(20);
    	lblGeoeffnetBis.setLayoutY(170);
    	lblBeckenlaenge.setLayoutX(20);
    	lblBeckenlaenge.setLayoutY(210);
    	lblWassTemperatur.setLayoutX(20);
    	lblWassTemperatur.setLayoutY(250);    	
       	pane.getChildren().addAll(lblEingabe, lblAnzeige, 
       		lblName, lblGeoeffnetVon, lblGeoeffnetBis,
       		lblBeckenlaenge, lblWassTemperatur);
    
    	// Textfelder
     	getTxtName().setLayoutX(130);
    	getTxtName().setLayoutY(90);
    	getTxtGeoeffnetVon().setLayoutX(130);
    	getTxtGeoeffnetVon().setLayoutY(130);
    	getTxtGeoeffnetBis().setLayoutX(130);
    	getTxtGeoeffnetBis().setLayoutY(170);
      	getTxtBeckenlaenge().setLayoutX(130);
    	getTxtBeckenlaenge().setLayoutY(210);
    	getTxtWassTemperatur().setLayoutX(130);
    	getTxtWassTemperatur().setLayoutY(250);
     	pane.getChildren().addAll( 
     		getTxtName(), getTxtGeoeffnetVon(), getTxtGeoeffnetBis(),
     		getTxtBeckenlaenge(), getTxtWassTemperatur());
     	
        // Textbereich	
        txtAnzeige.setEditable(false);
     	txtAnzeige.setLayoutX(310);
    	txtAnzeige.setLayoutY(90);
     	txtAnzeige.setPrefWidth(220);
    	txtAnzeige.setPrefHeight(185);
       	pane.getChildren().add(txtAnzeige); 
       	
        // Buttons
        btnEingabe.setLayoutX(20);
        btnEingabe.setLayoutY(290);
        btnAnzeige.setLayoutX(310);
        btnAnzeige.setLayoutY(290);
        pane.getChildren().addAll(btnEingabe, btnAnzeige); 
        
 		// Menu
   	    this.mnbrMenuLeiste.getMenus().add(mnDatei);
  	    this.mnDatei.getItems().add(mnItmCsvExport);
  	    this.mnDatei.getItems().add(mnItmTxtExport);
 	    pane.getChildren().add(mnbrMenuLeiste);
   }
   
   private void initListener() {
	    btnEingabe.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
        	    control.nehmeFreizeitbadAuf();
            }
	    });
	    btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	        public void handle(ActionEvent e) {
	            zeigeFreizeitbaederAn();
	        } 
   	    });
	    mnItmCsvExport.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	    	public void handle(ActionEvent e) {
	    	control.schreibeFreizeitbaederInDatei("csv");
	    	}
	    	});
	    	mnItmTxtExport.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	    	public void handle(ActionEvent e) {
	    	control.schreibeFreizeitbaederInDatei("txt");
	    	}
	    	});
   }
   
  
   public void zeigeFreizeitbaederAn(){
   	if(model.getFreizeitbad() != null){
   		txtAnzeige.setText(model.getFreizeitbad().gibFreizeitbadZurueck(' '));
   	}
   	else{
   		zeigeInformationsfensterAn("Bisher wurde kein Freizeitbad aufgenommen!");
   	}
   }	

   void zeigeInformationsfensterAn(String meldung){new MeldungsfensterAnzeiger(AlertType.INFORMATION,"Information", meldung).zeigeMeldungsfensterAn();
   }	
   
   void zeigeFehlermeldungsfensterAn(String fehlertyp, String meldung){
	   new MeldungsfensterAnzeiger(AlertType.ERROR,fehlertyp + "Fehler", meldung).zeigeMeldungsfensterAn();
   }

	public TextField getTxtName() {
		return txtName;
	}
	
	public void setTxtName(TextField txtName) {
		this.txtName = txtName;
	}
	
	public TextField getTxtGeoeffnetVon() {
		return txtGeoeffnetVon;
	}
	
	public void setTxtGeoeffnetVon(TextField txtGeoeffnetVon) {
		this.txtGeoeffnetVon = txtGeoeffnetVon;
	}
	
	public TextField getTxtGeoeffnetBis() {
		return txtGeoeffnetBis;
	}
	
	public void setTxtGeoeffnetBis(TextField txtGeoeffnetBis) {
		this.txtGeoeffnetBis = txtGeoeffnetBis;
	}
	
	public TextField getTxtBeckenlaenge() {
		return txtBeckenlaenge;
	}
	
	public void setTxtBeckenlaenge(TextField txtBeckenlaenge) {
		this.txtBeckenlaenge = txtBeckenlaenge;
	}
	
	public TextField getTxtWassTemperatur() {
		return txtWassTemperatur;
	}
	
	public void setTxtWassTemperatur(TextField txtWassTemperatur) {
		this.txtWassTemperatur = txtWassTemperatur;
	}
	
	public Freizeitbad getFreizeitbad() {
		return freizeitbad;
	}
	
	public void setFreizeitbad(Freizeitbad freizeitbad) {
		this.freizeitbad = freizeitbad;
	}

	public FreizeitbaederControl getControl() {
		return control;
	}

	public void setControl(FreizeitbaederControl control) {
		this.control = control;
	}

	public FreizeitbaederModel getModel() {
		return model;
	}

	public void setModel(FreizeitbaederModel model) {
		this.model = model;
	}
	
	
	}
