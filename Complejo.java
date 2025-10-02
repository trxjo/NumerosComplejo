//Clase complejo que implemeta ServiciosComplejos 
public class Complejo implements ServiciosComplejos {
    //Atributos de la clase 
    double real; 
    double imaginario;


    //Metodo constructor 
    public Complejo(double real, double imaginario){
        this.real = real;
        this.imaginario = imaginario;
    }
    
    //Por si se requiere cambiar un valor del compplejo y teniendo que volver a crear el objeto
    public void setReal(double r){
        real = r;
    }

    public void setImaginario(double imag){
        imaginario = imag;
    }
    //Suma de numeros complejos (a + bi) + (c + di) = (a + c) + (b + d)i
    @Override
    public Complejo suma (Complejo otro){
        double parteReal = this.real + otro.real;
        double parteImaginaria = this.imaginario + otro.imaginario;
        return new Complejo(parteReal, parteImaginaria);
    }


    //Multiplicacion de numeros complejos (a + bi) ∗ (c + di) = (ac − bd) + (ad + bc)i
    @Override
    public Complejo multiplica (Complejo otro){
        double parteReal = (this.real * otro.real) - (this.imaginario* otro.imaginario);
        double parteImaginaria =  (this.real * otro.imaginario) + (this.imaginario* otro.real);
        return new Complejo(parteReal, parteImaginaria);
    }


    //El cuadrado de un numero complejo (a + bi)^2 ====> a^2 + 2abi + bi2
    @Override 
    public Complejo cuadrado (){
        double parteReal = (Math.pow(this.real, 2.0)) + (this.imaginario *this.imaginario) * -1;
        double parteImaginaria = (this.real * this.imaginario) + (this.imaginario * this.real);
        return new Complejo(parteReal, parteImaginaria);
    }


    //El cubo de un numero complejo (a + bi)^3
    @Override
    public Complejo cubo (){
        double parteReal = Math.pow(this.real, 3) - (3 * this.real * Math.pow(this.imaginario, 2.0));
        double parteImaginaria = (3*(this.real * this.real)* this.imaginario) + (Math.pow(-this.imaginario, 3));
        return new Complejo(parteReal, parteImaginaria);
    }


    //El conjugado de un numero complejo a + bi = a − bi
    @Override
    public Complejo conjugado(){
        return new Complejo(this.real, - (this.imaginario));
    }


    //El inverso de un numero complejo (a + bi)^−1 = a + bi / a^2 + bi^2
    @Override
    public Complejo inverso(){
        double denominador = Math.pow(this.real, 2) + Math.pow(this.imaginario, 2);
        if (denominador == 0){System.out.println("No se puede dividir entre cero ");}
        double parteReal = this.real / denominador;
        double parteImaginaria = this.imaginario / denominador;
        return new Complejo(parteReal, parteImaginaria);
    }


    //Division de numeros complejos a+bi/c+bi = (a+bi) * (c + di)^-1
    //Corregir
    @Override 
    public Complejo divide (Complejo otro){
        double denominador = Math.pow(otro.real,2) + Math.pow(otro.imaginario, 2);
        if (denominador == 0){System.out.println("No se puede dividir entre cero ");}
        double parte_real = ((this.real * otro.real) + (otro.imaginario * this.imaginario)) / denominador;
        double parteImaginaria = ((otro.real * this.imaginario) - (otro.imaginario * this.real)) / denominador;
        return new Complejo(parte_real, parteImaginaria);
    }


    //Modulo de un numero complejo |a + bi| = sqrt(a^2 + bi^2) 
    @Override
    public double modulo (){
        return Math.sqrt(Math.pow(this.real, 2.0) + Math.pow(this.imaginario, 2.0));
    
    }
    

    //Verifica si un numero complejo es igual a otro de la forma a = c y b = d ⇒ (a + bi) = (c + di)
    @Override
    public Boolean esIgual(Complejo otro){
        return (this.real == otro.real && this.imaginario == otro.imaginario);
    }


    //String que devuelve bien los numeros complejos de una elegante forma 
    @Override 
    public String muestra(){
        if(imaginario >= 0){
            return "(" + real  + " + " + imaginario + "i" + ")";

        }else{
            return "(" + real + " - " + (-imaginario) + "i" + ")";
        }
    }


    //Metodo main 
    public static void main(String[] args) {
        //Numero Complejo 1
        Complejo comp1 = new Complejo(3, 4.0);

        //Numero Complejo 2
        Complejo comp2 = new Complejo(1, -2.0);

        System.out.println("Complejo 1:" + comp1.muestra() + "     " + "Complejo2: " + comp2.muestra()+ "\n");

        System.out.println("Suma: " + comp1.muestra() + " + " + comp2.muestra() + " = " + comp1.suma(comp2).muestra() + "\n");

        System.out.println("Multiplicacion: " + comp1.muestra() + " x " + comp2.muestra() + " = " + comp1.multiplica(comp2).muestra() + "\n");

        System.out.println("Cuadrado del complejo 1: " + comp1.cuadrado().muestra() +  "\n" + " Cuadrado del complejo 2: " + comp2.cuadrado().muestra() + "\n");
        
        System.out.println("Cubo del complejo 1:  " + comp1.cubo().muestra() + "\n" + " Cubo del complejo 2: " + comp2.cubo().muestra() + "\n");

        System.out.println("Conjugado del complejo 1: " + comp1.conjugado().muestra() + "\n" + " Conjugado del complejo 2: " + comp2.conjugado().muestra() + "\n");

        System.out.println("Inverso de complejo 1: " + comp1.inverso().muestra() + "\n" + " Inverso del complejo 2: " + comp2.inverso().muestra() + "\n");

        System.out.println("Division: " + comp1.muestra() + " / " + comp2.muestra() + " = " + comp1.divide(comp2).muestra() + "\n");

        System.out.println("Modulo del complejo 1: " + comp1.modulo() + "\n" + "Modulo del complejo 2: " + comp2.modulo() + "\n");

        System.out.println("Son iguales? " + comp1.esIgual(comp2));

    }
}
