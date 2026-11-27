
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;

public class GestionAcademica {
   private ArrayList<Estudiante> estudiantes = new ArrayList();

   public GestionAcademica() {
   }

   public boolean registrarEstudiante(Estudiante var1) {
      if (this.buscarEstudiante(var1.getCodigo()) != null) {
         return false;
      } else {
         this.estudiantes.add(var1);
         return true;
      }
   }

   public Estudiante buscarEstudiante(String var1) {
      for(Estudiante var3 : this.estudiantes) {
         if (var3.getCodigo().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public void listarEstudiantes() {
      if (this.estudiantes.isEmpty()) {
         System.out.println("No hay estudiantes registrados.");
      } else {
         for(Estudiante var2 : this.estudiantes) {
            System.out.println("--------------------");
            System.out.println(var2);
         }

      }
   }

   public ArrayList<Estudiante> getEstudiantes() {
      return new ArrayList(this.estudiantes);
   }

   public void generarReporte() {
      if (this.estudiantes.isEmpty()) {
         System.out.println("No existen datos para generar el reporte.");
      } else {
         int var1 = 0;
         double var2 = (double)0.0F;
         Estudiante var4 = (Estudiante)this.estudiantes.get(0);
         Estudiante var5 = (Estudiante)this.estudiantes.get(0);

         for(Estudiante var7 : this.estudiantes) {
            double var8 = var7.calcularPromedio();
            var2 += var8;
            if (var7.obtenerEstado().equals("APROBADO")) {
               ++var1;
            }

            if (var8 > var4.calcularPromedio()) {
               var4 = var7;
            }

            if (var8 < var5.calcularPromedio()) {
               var5 = var7;
            }
         }

         double var11 = var2 / (double)this.estudiantes.size();
         System.out.println("\n===== REPORTE ACADEMICO =====");
         System.out.println("Total estudiantes: " + this.estudiantes.size());
         System.out.println("Aprobados: " + var1);
         System.out.println("Reprobados: " + (this.estudiantes.size() - var1));
         System.out.printf("Promedio general: %.2f%n", var11);
         System.out.printf("Porcentaje aprobados: %.2f%%%n", (double)var1 * (double)100.0F / (double)this.estudiantes.size());
         System.out.println("\nPromedio mas alto:");
         System.out.println(var4);
         System.out.println("\nPromedio mas bajo:");
         System.out.println(var5);
         System.out.println("\nEstudiantes bajo el promedio general:");

         for(Estudiante var9 : this.estudiantes) {
            if (var9.calcularPromedio() < var11) {
               PrintStream var10000 = System.out;
               String var10001 = var9.getNombre();
               var10000.println(var10001 + " - " + var9.calcularPromedio());
            }
         }

         System.out.println("\nOrden de mayor a menor promedio:");
         ArrayList var13 = this.getEstudiantes();
         var13.sort(Comparator.comparingDouble(Estudiante::calcularPromedio).reversed());

         for(Estudiante var10 : var13) {
            System.out.printf("%s - %.2f%n", var10.getNombre(), var10.calcularPromedio());
         }

      }
   }
}

