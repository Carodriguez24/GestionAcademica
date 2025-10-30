CREATE TABLE IF NOT EXISTS Estudiantes (
  id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT,
  nombre TEXT NOT NULL,
  apellido TEXT NOT NULL,
  correo TEXT UNIQUE,
  fecha_nacimiento TEXT
);

CREATE TABLE IF NOT EXISTS Profesores (
  id_profesor INTEGER PRIMARY KEY AUTOINCREMENT,
  nombre TEXT NOT NULL,
  apellido TEXT NOT NULL,
  especialidad TEXT
);

CREATE TABLE IF NOT EXISTS ClasesAsignadas (
  id_clase INTEGER PRIMARY KEY AUTOINCREMENT,
  id_estudiante INTEGER NOT NULL,
  id_profesor INTEGER NOT NULL,
  nombre_clase TEXT NOT NULL,
  horario TEXT,
  FOREIGN KEY (id_estudiante) REFERENCES Estudiantes(id_estudiante),
  FOREIGN KEY (id_profesor) REFERENCES Profesores(id_profesor)
);
