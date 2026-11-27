
import java.util.Scanner;

public class Main {
   private static Scanner sc;
   private static final double LIMITE_APROBACION = (double)11.0F;

   public Main() {
   }

   public static void main(String[] var0) {
      Estudiante.setLimiteAprobacion((double)11.0F);
      GestionAcademica var1 = new GestionAcademica();
      GestorArchivos.cargar(var1);

      int var2;
      do {
         System.out.println("\n==============================");
         System.out.println("      SISTEMA AULALOGIC");
         System.out.println("==============================");
         System.out.println("1. Registrar estudiante");
         System.out.println("2. Listar estudiantes");
         System.out.println("3. Buscar estudiante");
         System.out.println("4. Generar reporte academico");
         System.out.println("5. Guardar registros");
         System.out.println("6. Salir");
         System.out.println("==============================");
         var2 = leerEntero("Seleccione una opcion: ");
         switch (var2) {
            case 1:
               registrar(var1);
               break;
            case 2:
               var1.listarEstudiantes();
               break;
            case 3:
               buscar(var1);
               break;
            case 4:
               var1.generarReporte();
               break;
            case 5:
               GestorArchivos.guardar(var1.getEstudiantes());
               break;
            case 6:
               GestorArchivos.guardar(var1.getEstudiantes());
               System.out.println("Programa finalizado.");
               break;
            default:
               System.out.println("Opcion incorrecta.");
         }
      } while(var2 != 6);

      sc.close();
   }

   private static void registrar(GestionAcademica var0) {
      System.out.println("\nREGISTRO DE ESTUDIANTE");

      while(true) {
         System.out.print("Codigo: ");
         String var1 = sc.nextLine().trim();
         if (!var1.isEmpty() && !var1.contains(";")) {
            if (var0.buscarEstudiante(var1) == null) {
               while(true) {
                  System.out.print("Nombre completo: ");
                  String var2 = sc.nextLine().trim();
                  if (!var2.isEmpty() && !var2.contains(";")) {
                     int[] var3 = new int[3];

                     for(int var4 = 0; var4 < 3; ++var4) {
                        var3[var4] = leerNota("Ingrese nota " + (var4 + 1) + ": ");
                     }

                     Estudiante var5 = new Estudiante(var1, var2, var3);
                     if (var0.registrarEstudiante(var5)) {
                        System.out.println("Estudiante registrado correctamente.");
                        System.out.println(var5);
                     }

                     return;
                  }

                  System.out.println("Nombre invalido.");
               }
            }

            System.out.println("El codigo ya existe.");
         } else {
            System.out.println("Codigo invalido.");
         }
      }
   }

   private static void buscar(GestionAcademica var0) {
      System.out.print("Ingrese el codigo: ");
      String var1 = sc.nextLine().trim();
      Estudiante var2 = var0.buscarEstudiante(var1);
      if (var2 != null) {
         System.out.println("\nESTUDIANTE ENCONTRADO");
         System.out.println(var2);
      } else {
         System.out.println("Estudiante no encontrado.");
      }

   }

   private static int leerNota(String var0) {
      while(true) {
         int var1 = leerEntero(var0);
         if (var1 >= 0 && var1 <= 20) {
            return var1;
         }

         System.out.println("La nota debe estar entre 0 y 20.");
      }
   }

   private static int leerEntero(String var0) {
      while(true) {
         System.out.print(var0);

         try {
            return Integer.parseInt(sc.nextLine().trim());
         } catch (NumberFormatException var2) {
            System.out.println("Ingrese un numero entero valido.");
         }
      }
   }

   static {
      sc = new Scanner(System.in);
   }
}

