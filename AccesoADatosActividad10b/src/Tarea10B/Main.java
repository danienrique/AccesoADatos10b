package Tarea10B;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		ArrayList<Alumno> alumnos = new ArrayList<>();
		
		alumnos.add(new Alumno(1001, "Ana", "Pérez López", "DAM", "2º", "A", 'F', 2003, 5, 12));
		alumnos.add(new Alumno(1002, "Carlos", "García Ruiz", "DAW", "1º", "B", 'M', 2004, 8, 25));
		alumnos.add(new Alumno(1003, "Lucía", "Martín Díaz", "ASIR", "2º", "A", 'F', 2002, 11, 3));
		alumnos.add(new Alumno(1004, "Miguel", "Santos Torres", "DAM", "1º", "C", 'M', 2005, 1, 30));
		alumnos.add(new Alumno(1005, "Elena", "Morales Vega", "DAW", "2º", "B", 'F', 2003, 9, 17));
		
		TransformadorJSon tjs = new TransformadorJSon(alumnos);
	}
}
