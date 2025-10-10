package com;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Ej1_Basico {
	public static void main (String [] args) throws Exception {
		Utils.imprimeArgs(args);
		try {
		Process proceso = new ProcessBuilder(Utils.sh(String.join(" ", args))).start();
		
		/*
		 * INPUT STREAM :: Flujo de entrada de bytes (0's y 1's) en byte []
		 */
		
		InputStream flujo_de_entrada_de_datos = proceso.getInputStream();
		InputStreamReader lector_de_flujo = new InputStreamReader(flujo_de_entrada_de_datos);
		
		/*
		 * BUFFERES READER se utiliza para leer el flujo de entrada de flujo
		 */
		
		BufferedReader br = new BufferedReader(lector_de_flujo);
		String linea;
		while((linea = br.readLine()) != null) {
			System.out.println(linea);
		}
		br.close();
		
		//Espera que finalice el proceso
		int return_code = proceso.waitFor();
		if(return_code == 0) {
		System.out.println("El proceso a finalizado correctamente");
		
		}else {
			throw new Exception("El comando no es correcto");
		}
		
		System.out.println("Code:"+ return_code);
		
		}catch (IOException | InterruptedException e) {
			
			e.printStackTrace();
			
		}
	}
}