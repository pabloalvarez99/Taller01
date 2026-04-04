// Pablo Figueroa Alvarez
// 20.261.584-8
// I.T.I.
// Taller 1


package Taller01;
import java.util.Scanner;
import java.io.*;


public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Arreglo atributos usuarios
		String[] usuarios = new String[100];
		String[] contraseñas = new String[100];
		
		// Arreglo atributos registros
		String[] regUsuario = new String[300];
		String[] regFecha = new String[300];
		int[] regHoras = new int[300];
		String[] regActividad = new String[300];
		
		// Leer archivos 
		int cantUsuarios = leerUsuarios(usuarios, contraseñas);
		int cantRegistros = leerRegistros(regUsuario, regFecha, regHoras, regActividad);
		
		// Menu inicial
		int opcion = 0;
		while (opcion != 3) {
			System.out.println("1) Menu de usuarios;");
			System.out.println("2) Menu de analisis;");
			System.out.println("3) Salir;");
			opcion = esEntero(sc);
			
			if (opcion == 1) {
				System.out.print("Usuario: ");
				String usuario = sc.next();
				System.out.print("Contraseña: ");
				String contraseña = sc.next();
				sc.nextLine();
				
				// Verificar credenciales
				boolean acceso = false;
				for (int i = 0; i < cantUsuarios; i++) {
					if (usuarios[i].equals(usuario) && contraseñas[i].equals(contraseña)) {
						acceso = true;
					} 
				}
				
				if (acceso) {
					System.out.println("Acceso correcto");
					cantRegistros = menuUsuario(sc, usuario, usuarios,
							contraseñas, cantUsuarios, regUsuario, regFecha,
							regHoras, regActividad, cantRegistros);
				} else {
					System.out.println("Credenciales incorrectas");
				}
			} else if (opcion == 2) {
				menuAnalisis(sc, regUsuario, regFecha, regHoras, regActividad, cantRegistros, usuarios, cantUsuarios);
			}
		}
		sc.close();
	}
	// menu usario logueado
	public static int menuUsuario(Scanner sc, String usuario, String[] usuarios, String[] contraseñas, int cantUsuario, String[] regUsuario, String[] regFecha, int[] regHoras, String[] regActividad, int cantRegistros) {
		int opcion = 0;
		while (opcion != 5) {
			
			System.out.print("1) Registrar actividad");
			System.out.print("2) Modificar actividad");
			System.out.print("3) Eliminar actividad");
			System.out.print("4) Cambiar contraseña");
			System.out.print("5) Salir");
			opcion = esEntero(sc);
			
			// Registrar actividad
			if (opcion == 1) {
				if (cantRegistros >= 300) {
					System.out.println("Limite de registros alcanzado.");
					continue;
				}
				System.out.println("Fecha (dd/MM/yyyy)");
				String fecha = sc.next();
				System.out.println("Horas: ");
				int horas = esEntero(sc);
				sc.nextLine();
				System.out.println("Actividad: ");
				String actividad = sc.nextLine();
				
				regUsuario[cantRegistros] = usuario;
				regFecha[cantRegistros] = fecha;
				regHoras[cantRegistros] = horas;
				regActividad[cantRegistros] = actividad;
				cantRegistros++;
				escribirRegistros(regUsuario, regFecha, regHoras, regActividad, cantRegistros);
				System.out.println("Actividad registrada");
			}
		
			// Modificar actividad
			else if (opcion == 2) {
				int[] misIdx = new int[300];
				int miTotal = 0;
				
				System.out.println("0) Regresar");
				for (int i = 0; i < cantRegistros; i++) {
					if (regUsuario[i].equals(usuario)) {
						misIdx[miTotal] = i;
						miTotal++;
						System.out.println(miTotal + ") " + regUsuario[i] + ";" + regFecha[i] + ";" + regHoras[i] + ";" + regActividad[i]);
					}
				}
				if (miTotal == 0) {
					System.out.println("No tiens actividades");
					continue;
				}
				System.out.println("Seleccione: ");
				int sel = esEntero(sc);
				if (sel < 1 || sel > miTotal) {
					continue;
				}
				int idx = misIdx[sel - 1];
				
				System.out.println("0) Regresar  1) Fecha  2) Duracion  3) Actividad");
				System.out.println("Seleccione: ");
				int campo = esEntero(sc);
				
				if (campo == 1) {
					System.out.println("Nueva fecha: ");
					regFecha[idx] = sc.next();
				} else if (campo == 2) {
					System.out.println("Nuevas horas: ");
					regHoras[idx] = esEntero(sc);
				} else if (campo == 3) {
					sc.nextLine();
					System.out.println("Nueva actividad: ");
					regActividad[idx] = sc.nextLine();
				} else {
					continue;
				}
				escribirRegistros(regUsuario, regFecha, regHoras, regActividad, cantRegistros);
				System.out.println("Actividad modificada");
			}
			// Eliminar actividad
			else if (opcion == 3) {
				int[] misIndices = new int[300];
				int miTotal = 0;
				
				System.out.println("0) Regresar");
				for (int i = 0; i < cantRegistros; i++) {
					if (regUsuario[i].equals(usuario)) {
						misIndices[miTotal] = i;
						miTotal++;
						System.out.println(miTotal + ") " + regUsuario[i] + ";" + regFecha[i] + ";" + regHoras[i] + ";" + regActividad[i]);
					}
				}
				if (miTotal == 0) {
					System.out.println("No tienes actividad");
					continue;
				}
				
				System.out.println("Seleccion: ");
				int sel = esEntero(sc);
				if (sel < 1 || sel > miTotal) {
					continue;
				}
				int idx = misIndices[sel - 1];
				
				for (int j = idx; j < cantRegistros - 1; j++) {
					regUsuario[j] = regUsuario[j + 1];
					regFecha[j] = regFecha[j + 1];
					regHoras[j] = regHoras[j + 1];
					regActividad[j] = regActividad[j + 1];
				}
				cantRegistros--;
				escribirRegistros(regUsuario, regFecha, regHoras, regActividad, cantRegistros);
				System.out.println("Actividad eliminada");
			}
			
			// Cambiar contraseña
			else if(opcion == 4) {
				System.out.println("Nueva contraseña");
				String nueva = sc.next();
				for (int i = 0; i < cantUsuario; i++) {
					if (usuarios[i].equals(usuario)) {
						contraseñas[i] = nueva;
						break;
					}
				}
				escribirUsuarios(usuarios, contraseñas, cantUsuario);
				System.out.println("Contraseña actualizada.");
			}
		}
		return cantRegistros;
	}
	// Menu de analisis
    public static void menuAnalisis(Scanner sc, String[] regUsuario, String[] regFecha, int[] regHoras, String[] regActividad, int cantRegistros, String[] usuarios, int cantUsuarios) {
        int opcion = 0;
        
        while (opcion != 5) {
            System.out.println("\n1) Actividad mas realizada");
            System.out.println("2) Actividad mas realizada por usuario");
            System.out.println("3) Usuario con mayor procrastinacion");
            System.out.println("4) Ver todas las actividades");
            System.out.println("5) Salir");
            System.out.print("Seleccione: ");
            opcion = esEntero(sc);
            // Actividad mas realizada
            if (opcion == 1) {
                String maxActividad = "";
                int maxVeces = 0;
                int maxHoras = 0;
                for (int i = 0; i < cantRegistros; i++) {
                    int cuenta = 0; 
                    int sumaHoras = 0;
                    for (int j = 0; j < cantRegistros; j++) {
                        if (regActividad[j].equalsIgnoreCase(regActividad[i])) { 
                        	cuenta++; 
                        	sumaHoras += regHoras[j]; 
                        	}
                    }
                    if (cuenta > maxVeces) { 
                    	maxVeces = cuenta; 
                    	maxActividad  = regActividad[i]; 
                    	maxHoras = sumaHoras; 
                    	}
                }
                System.out.println("-> " + maxActividad  + " (" + maxVeces + " veces, " + maxHoras + " horas)");
            }
            // Actividad mas realizada por usuario
            else if (opcion == 2) {
                for (int u = 0; u < cantUsuarios; u++) {
                    String maxActividad = ""; 
                    int maxVeces = 0; 
                    int maxHoras = 0;
                    for (int i = 0; i < cantRegistros; i++) {
                        if (!regUsuario[i].equalsIgnoreCase(usuarios[u])) continue;
                        int cuenta = 0; 
                        int sumaHoras = 0;
                        for (int j = 0; j < cantRegistros; j++) {
                            if (regUsuario[j].equalsIgnoreCase(usuarios[u]) && regActividad[j].equalsIgnoreCase(regActividad[i])) { 
                            	cuenta++; 
                            	sumaHoras += regHoras[j]; 
                            	}
                        }
                        if (cuenta > maxVeces) { 
                        	maxVeces = cuenta; 
                        	maxActividad = regActividad[i]; 
                        	maxHoras = sumaHoras; 
                        	}
                    }
                    if (maxVeces > 0)
                        System.out.println("* " + usuarios[u] + " -> " + maxActividad + " -> con " + maxHoras + " horas registradas");
                }
            }
            // Usuario con mayor procrastinacion
            else if (opcion == 3) {
                String maxUsuario = ""; 
                int maxHoras = -1;
                for (int u = 0; u < cantUsuarios; u++) {
                    int suma = 0;
                    for (int j = 0; j < cantRegistros; j++) {
                        if (regUsuario[j].equalsIgnoreCase(usuarios[u])) suma += regHoras[j];
                    }
                    if (suma > maxHoras) { 
                    	maxHoras = suma;
                    	maxUsuario = usuarios[u]; 
                    	}
                }
                System.out.println("-> " + maxUsuario + " con " + maxHoras + " horas totales");
            }
            // Ver todas las actibvidades
            else if (opcion == 4) {
                for (int i = 0; i < cantRegistros; i++) {
                    System.out.println((i + 1) + ") " + regUsuario[i] + ";" + regFecha[i] + ";" + regHoras[i] + ";" + regActividad[i]);
                }
            }
        }
    }


	
	
	// Leer archivos, return cantidad usuarios
	public static int leerUsuarios(String[] usuarios, String[] contraseñas) {
		int cont = 0;
		try {
			Scanner archivo = new Scanner(new File("Usuarios.txt"));
			while (archivo.hasNextLine()) {
				String[] datos = archivo.nextLine().split(";");
				usuarios[cont] = datos[0];
				contraseñas[cont] = datos[1];
				cont++;
			}
			archivo.close();
		} catch (Exception e) {
			System.out.println("Error leer usuarios");
		} return cont;
	}
	
	public static int leerRegistros(String[] regUsuario, String[] regFecha, int[] regHoras, String[] regActividad) {
		int cont = 0;
		try {
			Scanner archivo = new Scanner(new File("Registros.txt"));
			while (archivo.hasNextLine() && cont < 300) { // limite 300 usuarios
				String[] datos = archivo.nextLine().split(";");
				regUsuario[cont] = datos[0];
				regFecha[cont] = datos[1];
				regHoras[cont] = Integer.parseInt(datos[2]);
				regActividad[cont] = datos[3];
			}
			archivo.close();
		} catch (Exception e) {
			System.out.println("Error leer registros");
		} return cont;	
	} 
		
	
	
	// Escribir archivos
	public static void escribirUsuarios(String[] usuarios, String[] contraseñas, int cantidad) {
		try {
			FileWriter fw = new FileWriter("Usuarios.txt");
			for (int i = 0; i < cantidad; i++) {
				fw.write(usuarios[i] + ";" + contraseñas[i] + "\n");
			}
			fw.close();
		} catch (Exception e) {
			System.out.println("Error guardaar usuario");
		}
	}
	
	public static void escribirRegistros(String[] regUsuario, String[] regFecha, int[] regHoras, String[] regActividad, int cantidad) {
		try {
			FileWriter fw = new FileWriter("Registros.txt");
			for (int i = 0; i < cantidad; i++ ) {
				fw.write(regUsuario[i] + ";" + regFecha[i] + ";" + regHoras[i] + ";" + regActividad[i] + "\n");
			}
			fw.close();
		} catch (Exception e) {
			System.out.println("Error guardar registro");
		}
	}
	// Validar usuario ingrese int
	public static int esEntero(Scanner sc) {
		while (!sc.hasNextInt()) {
			System.out.println("Dato invalido, ingrese un numero: ");
			sc.next();
		}
		return sc.nextInt();
	}
	
}	
