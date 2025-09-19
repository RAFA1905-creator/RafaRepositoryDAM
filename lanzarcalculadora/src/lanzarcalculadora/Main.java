package lanzarcalculadora;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) {
		
	
		try {
			ProcessBuilder calculadora = new ProcessBuilder("java", "-jar", "Calculadora.jar");
            Process procesoCalculadora = calculadora.start();

            OutputStream output = procesoCalculadora.getOutputStream();
            InputStream input = procesoCalculadora.getInputStream();

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));

            System.out.println(reader.readLine());
            System.out.println(reader.readLine());
            System.out.println(reader.readLine());
            
            writer.write("5");
            writer.newLine();
            writer.write("5");
            writer.newLine();
            writer.write("+");
            writer.newLine();
            writer.flush();
            
            System.out.println(reader.readLine());
            
            
            
        } catch (Exception e) {
            System.err.println("Error al ejecutar el proceso: " + e);
        }
		
	}

}
