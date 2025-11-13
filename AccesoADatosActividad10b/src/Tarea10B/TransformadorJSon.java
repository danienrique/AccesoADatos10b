package Tarea10B;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.json.JSONObject;

public class TransformadorJSon {
	private ArrayList<Alumno> listaAlumnos;
	private JSONObject[] listaAlumnosAlJSon = new JSONObject[5];
	TransformadorJSon(ArrayList<Alumno>e) {
		// TODO Auto-generated constructor stub
		this.listaAlumnos = e;
		introducirDatosAJSon();
	}
	public ArrayList<Alumno> getListaAlumnos() {
		return listaAlumnos;
	}
	public void setListaAlumnos(ArrayList<Alumno> listaAlumnos) {
		this.listaAlumnos = listaAlumnos;
	}
	
	public void introducirDatosAJSon() {
		int auxi = 0;
		for(Alumno aux:listaAlumnos) {
			JSONObject a1 = new JSONObject().put("nia", aux.getNia()).put("nombre", aux.getNombre()).put("Apellidos", aux.getApellidos())
					.put("Ciclo", aux.getCiclo()).put("Ciclo", aux.getCiclo()).put("Curso", aux.getCurso()).put("Grupo", aux.getGrupo())
					.put("Genero", aux.getGenero()).put("Fecha_Nacimiento", aux.getFecha_nacimiento());
			listaAlumnosAlJSon[auxi] = a1;
			auxi++;
		}
		introducirJSonAlArchivo();
	}
	public void introducirJSonAlArchivo(){
		JSONObject alumnos = new JSONObject().put("alumnos", listaAlumnosAlJSon);
		try {
			Files.write(Paths.get("Alumnos.json"), alumnos.toString().getBytes());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
