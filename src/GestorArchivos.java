
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {
   private static final String RUTA = "datos/estudiantes.txt";

   public GestorArchivos() {
   }

   public static void guardar(ArrayList<Estudiante> var0) {
      try {
         BufferedWriter var1 = new BufferedWriter(new FileWriter("datos/estudiantes.txt"));

         try {
            for(Estudiante var3 : var0) {
               int[] var4 = var3.getNotas();
               String var10001 = var3.getCodigo();
               var1.write(var10001 + ";" + var3.getNombre() + ";" + var4[0] + ";" + var4[1] + ";" + var4[2]);
               var1.newLine();
            }

            System.out.println("Registros guardados correctamente.");
         } catch (Throwable var6) {
            try {
               var1.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }

            throw var6;
         }

         var1.close();
      } catch (IOException var7) {
         System.out.println("Error al guardar: " + var7.getMessage());
      }

   }

   public static void cargar(GestionAcademica var0) {
      File var1 = new File("datos/estudiantes.txt");
      if (!var1.exists()) {
         System.out.println("Archivo nuevo. No hay registros anteriores.");
      } else {
         try {
            BufferedReader var2 = new BufferedReader(new FileReader(var1));

            try {
               String var3;
               while((var3 = var2.readLine()) != null) {
                  try {
                     String[] var4 = var3.split(";", -1);
                     if (var4.length == 5) {
                        String var5 = var4[0];
                        String var6 = var4[1];
                        int[] var7 = new int[]{Integer.parseInt(var4[2]), Integer.parseInt(var4[3]), Integer.parseInt(var4[4])};
                        if (!var5.isBlank() && !var6.isBlank() && !var5.contains(";") && !var6.contains(";") && var7[0] >= 0 && var7[0] <= 20 && var7[1] >= 0 && var7[1] <= 20 && var7[2] >= 0 && var7[2] <= 20) {
                           var0.registrarEstudiante(new Estudiante(var5, var6, var7));
                        }
                     }
                  } catch (NumberFormatException var9) {
                     System.out.println("Registro incorrecto omitido.");
                  }
               }

               System.out.println("Registros recuperados correctamente.");
            } catch (Throwable var10) {
               try {
                  var2.close();
               } catch (Throwable var8) {
                  var10.addSuppressed(var8);
               }

               throw var10;
            }

            var2.close();
         } catch (IOException var11) {
            System.out.println("Error al leer: " + var11.getMessage());
         }

      }
   }
}

