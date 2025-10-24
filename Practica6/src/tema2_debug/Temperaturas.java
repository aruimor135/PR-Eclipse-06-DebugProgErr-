package tema2_debug;

import java.util.Scanner;

/*
 * Programa con errores para practicar la depuración. El programa pide una
 * temperatura y muestra si hace frío, calor o temperatura templada. Después,
 * repite mientras el usuario quiera continuar.
 */
public class Temperaturas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		mostrarMensajeBienvenida(); // DCS20251024: faltaba punto y coma

		boolean continuar = true;

		while (continuar == true) { // DCS20251024: Faltaba cambiar el false por continuar == true.
			double temperatura = pedirTemperatura(sc); // DCS20251024: faltaba punto y coma
			mostrarResultado(temperatura); // DCS20251024: faltaba punto y coma

			System.out.print("¿Desea introducir otra temperatura? (s/n): ");
			String respuesta = sc.next();

			if (respuesta == "n" || respuesta == "N") // DCS20251024: Le falta el cierre de la llave.
				continuar = false;
		}

		sc.close(); // DCS20251024: faltaba punto y coma
		System.out.println("Programa finalizado."); //// DCS20251024: Tenemos que cambiar el */ por el punto y coma.
	}

	public static void mostrarMensajeBienvenida() {
		System.out.println("Bienvenido al analizador de temperaturas."); // DCS20251024: faltaba punto y coma
		System.out.println("Este programa indica si hace frío, calor o está templado."); // DCS20251024: faltaba punto y coma
	}

	public static double pedirTemperatura(Scanner sc) {
		double t;
		do {
			System.out.print("Introduce la temperatura en grados: ");
			t = sc.nextDouble();
			if (t < -10 || t > 50) { // DCS20251024: usaba && en lugar de || Así nunca entraba al mensaje de error.
				System.out.println("Temperatura fuera del rango permitido (-10 a 50)."); // DCS20251024: faltaba punto y coma
			}
		} while (t < -10 || t > 50); // DCS20251024: cambiado && por || para validar bien
		return t;
	}

	public static void mostrarResultado(double temperatura) {
		if (temperatura < 15)
			System.out.println("Hace frío."); // DCS20251024: faltaba punto y coma
		else if (temperatura >= 15 && temperatura < 30)
			System.out.println("Temperatura templada."); // DCS20251024: faltaba punto y coma
		else if (temperatura >= 30)
			System.out.println("¡Hace mucho calor!"); // DCS20251024: faltaba punto y coma
		else
			System.out.println("Valor no reconocido."); // DCS20251024: faltaba punto y coma
	}
}

/* ¿Piensas que la documentación de un programa es necesaria? Justifica la respuesta
Sí.
Porque la documentación ayuda a que otras personas o a mi misma que entiendan que hace el código y por qué se escribió así.
Si no tiene comentarios o explicaciones, cuesta mas mantener o corregir un programa.
 */
