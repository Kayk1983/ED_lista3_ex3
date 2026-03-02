package controller;

public class Inverter {
    public Inverter() {
    	super();
    }
    
 public String inverterString(String texto)  {
	 // quando o texto for menor que 1 não terá o que inverter
	 if(texto.length() <= 1) {
		 return texto;
		 
	 } else {
		 return inverterString(texto.substring(1)) + texto.substring(0,1);
	 }
	 
   
	 
 }
}
