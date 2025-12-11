package com.example.carmen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarmenApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarmenApplication.class, args);
	}
}
/*Archivo: 
Curso.java:1-40 — añadí la importación de Lombok @NoArgsConstructor y la anotación @NoArgsConstructor.
Por qué: Hibernate necesita un constructor sin argumentos para crear instancias de la entidad; la clase Curso solo tenía @AllArgsConstructor, por eso se lanzaba No default constructor for entity 'com.example.carmen.Curso'.
Efecto: Con @NoArgsConstructor Lombok genera el constructor por defecto que Hibernate usa para instanciar Curso.
Compilación: Probé la compilación con mvn -DskipTests package y el proyecto se construyó correctamente (BUILD SUCCESS).
Siguiente paso recomendado: Reiniciar la aplicación para verificar que el error 500 desaparece. */
