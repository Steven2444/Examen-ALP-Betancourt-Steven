public class Estudiante {
   private String codigo;
   private String nombre;
   private int[] notas;
   private static double limiteAprobacion = (double)11.0F;

   public Estudiante(String var1, String var2, int[] var3) {
      this.codigo = var1;
      this.nombre = var2;
      this.notas = (int[])(([I)var3).clone();
   }

   public String getCodigo() {
      return this.codigo;
   }

   public String getNombre() {
      return this.nombre;
   }

   public int[] getNotas() {
      return (int[])this.notas.clone();
   }

   public static void setLimiteAprobacion(double var0) {
      limiteAprobacion = var0;
   }

   public double calcularPromedio() {
      return (double)(this.notas[0] + this.notas[1] + this.notas[2]) / (double)3.0F;
   }
