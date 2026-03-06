import java.util.Scanner; 

public class FitPlus{
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Menú interactivo");
        System.out.println("1. Dia del mes en que se realizo la sesión");
        System.out.println("2.Duración de la sesion en minutos.");
        System.out.println("3. Salir. ");
        int opcion = 1; 
        int [] minutosPorDia = new int [31]; 
        int totalSesiones = 0; 
        int totalMinutos = 0; 
        int mayorDuracion = 0; 
        int diaMayor = 0; 


        while (opcion != 3){
            System.out.println("ingrese el día del mes en que realizo la sesion (1 al 31): ");
            int dia = sc.nextInt(); 
            while(dia < 1 || dia > 31) {
                System.out.println("Ingresa un valor válido, para que la sesion pueda registrarse, Intentelo de nuevo. ");
                dia = sc.nextInt();
            }

            System.out.println("Ingrese la duración de la sesion en minutos: ");
            int duracion = sc.nextInt();

            if(duracion <= 0){
                System.out.println("La duración debe ser mayor a cero para poder registrar esta sesion.");   
            }

            else if (minutosPorDia[dia-1] != 0 ){
                System.out.println("Ya existe una sesion registrada en ese día. ");
             
            }else{
                minutosPorDia[dia - 1] = duracion;
                totalSesiones++; 
                totalMinutos += duracion; 
                System.out.println("Sesion registrada correctamente.");
            }

            System.out.println("Digite 3 si desea salir, cualquier otro número para continuar");
            opcion = sc.nextInt();
        }

        int promedio = 0; 
        if (totalSesiones > 0){
            promedio = totalMinutos/totalSesiones; 
        }else{
            System.out.println("el promedio es 0.");
        }

        for (int i = 0; i < minutosPorDia.length; i++){
            if (minutosPorDia[i] > mayorDuracion){
                mayorDuracion = minutosPorDia[i];
                diaMayor = i + 1;
            }
        } 

        System.out.println("=====RESUMEN======"); 
        System.out.println("El total de sesiones son: " + totalSesiones);
        System.out.println("Promedio minutos por sesión: " + promedio);
        System.out.println("Dia con mayor duración: " + diaMayor);
        System.out.println("El número total de minutos entrenados es: " + totalMinutos); 

    }
}