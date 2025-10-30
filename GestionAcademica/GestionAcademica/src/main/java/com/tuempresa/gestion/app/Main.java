package com.tuempresa.gestion.app;

import com.tuempresa.gestion.dao.ConsultasClase;
import com.tuempresa.gestion.dao.ConsultasEstudiante;
import com.tuempresa.gestion.dao.ConsultasProfesor;
import com.tuempresa.gestion.model.ClaseAsignada;
import com.tuempresa.gestion.model.Estudiante;
import com.tuempresa.gestion.model.Profesor;
import com.tuempresa.gestion.util.PedirDatos;

import java.util.List;

 public class Main {
    private static final ConsultasEstudiante daoE = new ConsultasEstudiante();
    private static final ConsultasProfesor daoP = new ConsultasProfesor();
    private static final ConsultasClase daoC = new ConsultasClase();

    public static void main(String[] args) {
        // Crear tablas si no existen
        daoE.crearTablaSiNoExiste();
        daoP.crearTablaSiNoExiste();
        daoC.crearTablaSiNoExiste();

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opc = PedirDatos.pedirInt("Seleccione una opción: ");
            switch (opc) {
                case 1 -> insertarEstudiante();
                case 2 -> listarEstudiantes();
                case 3 -> actualizarEstudiante();
                case 4 -> eliminarEstudiante();
                case 5 -> insertarProfesor();
                case 6 -> listarProfesores();
                case 7 -> actualizarProfesor();
                case 8 -> eliminarProfesor();
                case 9 -> insertarClase();
                case 10 -> listarClases();
                case 11 -> eliminarClase();
                case 12 -> listarClasesConNombres();
                case 0 -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
            System.out.println();
        }
        System.out.println("Saliendo... ¡Gracias!");
    }

    private static void mostrarMenu() {
        System.out.println("==== MENÚ GESTIÓN ACADÉMICA ====");
        System.out.println("1. Insertar Estudiante");
        System.out.println("2. Listar Estudiantes");
        System.out.println("3. Actualizar Estudiante");
        System.out.println("4. Eliminar Estudiante");
        System.out.println("5. Insertar Profesor");
        System.out.println("6. Listar Profesores");
        System.out.println("7. Actualizar Profesor");
        System.out.println("8. Eliminar Profesor");
        System.out.println("9. Insertar Clase Asignada");
        System.out.println("10. Listar Clases Asignadas");
        System.out.println("11. Eliminar Clase Asignada");
        System.out.println("12. Listar Clases con nombres (JOIN)");
        System.out.println("0. Salir");
    }

    // Estudiantes
    private static void insertarEstudiante() {
        String nombre = PedirDatos.pedirString("Nombre: ");
        String apellido = PedirDatos.pedirString("Apellido: ");
        String correo = PedirDatos.pedirString("Correo: ");
        String fn = PedirDatos.pedirString("Fecha nacimiento (YYYY-MM-DD): ");
        Estudiante e = new Estudiante(0, nombre, apellido, correo, fn);
        if (daoE.insertar(e)) System.out.println("Estudiante insertado correctamente.");
        else System.out.println("Error al insertar.");
    }

    private static void listarEstudiantes() {
        List<Estudiante> lista = daoE.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay estudiantes registrados.");
        else lista.forEach(System.out::println);
    }

    private static void actualizarEstudiante() {
        int id = PedirDatos.pedirInt("ID estudiante a actualizar: ");
        String nombre = PedirDatos.pedirString("Nombre: ");
        String apellido = PedirDatos.pedirString("Apellido: ");
        String correo = PedirDatos.pedirString("Correo: ");
        String fn = PedirDatos.pedirString("Fecha nacimiento (YYYY-MM-DD): ");
        Estudiante e = new Estudiante(id, nombre, apellido, correo, fn);
        if (daoE.actualizar(e)) System.out.println("Actualizado.");
        else System.out.println("No se actualizó.");
    }

    private static void eliminarEstudiante() {
        int id = PedirDatos.pedirInt("ID estudiante a eliminar: ");
        if (daoE.eliminar(id)) System.out.println("Eliminado.");
        else System.out.println("No se eliminó.");
    }

    // Profesores
    private static void insertarProfesor() {
        String nombre = PedirDatos.pedirString("Nombre: ");
        String apellido = PedirDatos.pedirString("Apellido: ");
        String esp = PedirDatos.pedirString("Especialidad: ");
        Profesor p = new Profesor(0, nombre, apellido, esp);
        if (daoP.insertar(p)) System.out.println("Profesor insertado.");
        else System.out.println("Error al insertar.");
    }

    private static void listarProfesores() {
        List<Profesor> lista = daoP.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay profesores registrados.");
        else lista.forEach(System.out::println);
    }

    private static void actualizarProfesor() {
        int id = PedirDatos.pedirInt("ID profesor a actualizar: ");
        String nombre = PedirDatos.pedirString("Nombre: ");
        String apellido = PedirDatos.pedirString("Apellido: ");
        String esp = PedirDatos.pedirString("Especialidad: ");
        Profesor p = new Profesor(id, nombre, apellido, esp);
        if (daoP.actualizar(p)) System.out.println("Actualizado.");
        else System.out.println("No se actualizó.");
    }

    private static void eliminarProfesor() {
        int id = PedirDatos.pedirInt("ID profesor a eliminar: ");
        if (daoP.eliminar(id)) System.out.println("Eliminado.");
        else System.out.println("No se eliminó.");
    }

    // Clases
    private static void insertarClase() {
        int idEst = PedirDatos.pedirInt("ID estudiante: ");
        int idProf = PedirDatos.pedirInt("ID profesor: ");
        String nombre = PedirDatos.pedirString("Nombre de la clase: ");
        String horario = PedirDatos.pedirString("Horario: ");
        ClaseAsignada c = new ClaseAsignada(0, idEst, idProf, nombre, horario);
        if (daoC.insertar(c)) System.out.println("Clase insertada.");
        else System.out.println("Error al insertar.");
    }

    private static void listarClases() {
        List<ClaseAsignada> lista = daoC.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay clases registradas.");
        else lista.forEach(System.out::println);
    }

    private static void eliminarClase() {
        int id = PedirDatos.pedirInt("ID clase a eliminar: ");
        if (daoC.eliminar(id)) System.out.println("Eliminado.");
        else System.out.println("No se eliminó.");
    }

    private static void listarClasesConNombres() {
        List<String> lista = daoC.listarConNombres();
        if (lista.isEmpty()) System.out.println("No hay clases con datos completos.");
        else lista.forEach(System.out::println);
    }
}
