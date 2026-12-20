package OOPs.Practice;

import java.util.*;

public class CalComplex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter real and imaginary part of 1st number : ");
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        System.out.println("Enter real and imaginary part of 2nd number : ");
        float x = sc.nextFloat();
        float y = sc.nextFloat();
        Complex c1 = new Complex(a, b);
        Complex c2 = new Complex(x, y);
        Complex s = c1.add(c2);
        Complex d = c1.diff(c2);
        Complex m = c1.mul(c2);
        s.display();
        d.display();
        m.display();
        sc.close();
    }
}

class Complex {
    float real;
    float imag;

    Complex(float a, float b) {
        this.real = a;
        this.imag = b;
    }

    Complex add(Complex c2) {
        return new Complex((this.real + c2.real), (this.imag + c2.imag));
    }

    Complex diff(Complex c2) {
        return new Complex((this.real - c2.real), (this.imag - c2.imag));
    }

    Complex mul(Complex c2) {
        return new Complex(((this.real * c2.real) - (this.imag * c2.imag)),
                ((this.real * c2.imag) + (this.imag * c2.real)));
    }

    void display() {
        if (imag == 0) {
            System.out.println(real);
        } else if (real == 0) {
            System.out.println(imag);
        } else {
            if (imag < 0) {
                System.out.println(real + " - " + Math.abs(imag) + "i");
            } else {
                System.out.println(real + " + " + imag + "i");
            }
        }
    }
}