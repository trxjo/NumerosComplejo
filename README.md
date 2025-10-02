##Autor 
@trxjo github.com/trxjo
1. Integrante 
a) Trejo Garcia Ozkar Mauricio
 
2. Estructura del funcionamiento de mi codigo. 
 a). Tenenmos la clase Complejo que implementa ServiciosComplejos, que hace operaciones de numeros complejos (+-a +- bi)
    Con atributos
    1. un double real
    2. un double imaginario

 b). Un metodo constructor
     Complejo (double real, double imaginario)

 c). Operaciones aritmeticas (Solo de numeros complejos). 
     1. Suma de complejos
     2. Multiplicacion de complejos 
     3. Cuadrado de  un complejo 
     4. Cubo de complejo
     5. Conjugado de complejos 
     6. Inverso de complejos
     7. Division de complejos
     8. Modulo de un complejo 
     9.Veriffica si dos numeros complejos son iguales

     Todas regresan nuevos valores lo que quiere decir que son inmutables 
     En el inverso y la division verifica que no se pueda divir por cero
     Se anadio los setter por si se quiere modificar alguna parte de los numeros complejos 

3. Inconvenientes
   Pues los que mas se me dificulto hacer fue el inverso y el divir por que tenias que descomponer la formula 
   y separarlos en parte real e imagiaria lo intentaba y no me salia hasta que vi que el denominador era igual, XD.

4. Como usarlo 
   a) Para crear un numero complejo 
      Complejo <complejo> = new Complejo(<Numero real>, <Numero imaginario>)
      EJEMPLO: (Complejo comp1 = new Complejo(3, 4.0);)   // 3, 4i

    b) Operaciones basicas 
      tu_complejo>.<operación_deseada>(<otro_complejo_si_se_requiere>)
      LOS METODOS A CONTINUACION RETORNAN LOS NUEVOS VALORES PERO NO LOS IMPRIME EN LA CONSOLA
       EJEMPLO comp1.cuadrado(); --> Ahi pues es el mismo no invlucro a otro
       EJEMPLO comp1.suma.(comp2) ---> aqui pues como suma a otro complejo se le especifica a que otro complejo

    c) Imprimir en la consola 
       Para imprimie en la consola
       Si quiere , puede hacer directamente este paso y saltarte el B SI SOLO QUIERE VERLO EN LA CONSOLA/
       System.out.println("Texto descriptivo:(Opcional) " + <objetoComplejo>.<operacionDeseada>.muestra());
       EJEMPLO  System.out.println("Suma: " + comp1.suma(comp2).muestra());

5. Para ejecutar 
    a) Si los descargaste, desde la terminal vete a la ruta donde esta el archivo.
       Compilalo con javac *.javac (Compila todos los archivos)
       y ejecuta con 
       java. Complejo.java  
       


  
# NumerosComplejo
