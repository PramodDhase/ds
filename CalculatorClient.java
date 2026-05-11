/*
Terminal -1 :-
idlj -fall Calculator.idl
javac *.java CalculatorApp/*.java

Terminal - 2 :-
orbd -ORBInitialPort 1050 -ORBInitialHost localhost

Terminal - 3 :-
java CalculatorServer -ORBInitialPort 1050 -ORBInitialHost localhost

Terminal - 4 :-
java CalculatorClient -ORBInitialPort 1050 -ORBInitialHost localhost

*/


import CalculatorApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

import java.util.Scanner;

class CalculatorClient {

    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                orb.resolve_initial_references("NameService");
            NamingContextExt ncRef =
                NamingContextExtHelper.narrow(objRef);

            Calculator calc =
                CalculatorHelper.narrow(ncRef.resolve_str("Calculator"));

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            float a = sc.nextFloat();

            System.out.print("Enter second number: ");
            float b = sc.nextFloat();

            System.out.println("Addition: " + calc.add(a, b));
            System.out.println("Subtraction: " + calc.sub(a, b));
            System.out.println("Multiplication: " + calc.mul(a, b));
            System.out.println("Division: " + calc.div(a, b));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
