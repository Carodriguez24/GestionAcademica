package com.tuempresa.gestion.app;

import com.tuempresa.gestion.dao.ConsultasActividades;
import com.tuempresa.gestion.dao.ConsultasClase;
import com.tuempresa.gestion.dao.ConsultasEstudiante;
import com.tuempresa.gestion.dao.ConsultasProfesor;
import com.tuempresa.gestion.model.*;
import com.tuempresa.gestion.util.PedirDatos;

import com.tuempresa.gestion.dao.ConsultasNotas;

import java.util.List;

 public class Main {
    private static final ConsultasEstudiante daoE = new ConsultasEstudiante();
    private static final ConsultasProfesor daoP = new ConsultasProfesor();
    private static final ConsultasClase daoC = new ConsultasClase();
    private static final ConsultasActividades daoA = new ConsultasActividades();
    private static final ConsultasNotas daoN = new ConsultasNotas();


     public static void main(String[] args) {
        // Crear tablas si no existen
        daoE.crearTablaSiNoExiste();
        daoP.crearTablaSiNoExiste();
        daoC.crearTablaSiNoExiste();
        daoA.crearTablaSiNoExiste();
        daoN.crearTablaSiNoExiste();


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
                case 13 -> insertarActividad();
                case 14 -> listarActividades();
                case 15 -> eliminarActividad();
                case 16 -> listarActividadesConNombres();
                case 0 -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
            System.out.println();
        }
        System.out.println("Saliendo... ¡hasta luego!");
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
        System.out.println("13. Insertar Nota");
        System.out.println("14. Listar Notas con JOIN");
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

     private static void insertarActividad() {
         String nombre = PedirDatos.pedirString("Nombre de la actividad: ");
         String descripcion = PedirDatos.pedirString("Descripción: ");
         String inicio = PedirDatos.pedirString("Fecha inicio (YYYY-MM-DD): ");
         String fin = PedirDatos.pedirString("Fecha fin (YYYY-MM-DD): ");
         int idEst = PedirDatos.pedirInt("ID estudiante participante: ");
         String profInput = PedirDatos.pedirString("ID profesor encargado (enter para dejar vacío): ");
         Integer idProf = null;
         if (!profInput.isBlank()) {
             try { idProf = Integer.parseInt(profInput.trim()); } catch (NumberFormatException ignored) {}
         }
         ActividadExtraCurricular a = new ActividadExtraCurricular(0, nombre, descripcion, inicio, fin, idEst, idProf);
         if (daoA.insertar(a)) System.out.println("Actividad insertada.");
         else System.out.println("Error al insertar actividad.");
     }

     private static void listarActividades() {
         List<com.tuempresa.gestion.model.ActividadExtraCurricular> lista = daoA.listarTodos();
         if (lista.isEmpty()) System.out.println("No hay actividades registradas.");
         else lista.forEach(System.out::println);
     }

     private static void eliminarActividad() {
         int id = PedirDatos.pedirInt("ID actividad a eliminar: ");
         if (daoA.eliminar(id)) System.out.println("Eliminado.");
         else System.out.println("No se eliminó.");
     }

     private static void listarActividadesConNombres() {
         List<String> lista = daoA.listarConNombres();
         if (lista.isEmpty()) System.out.println("No hay actividades registradas.");
         else lista.forEach(System.out::println);
     }
}
