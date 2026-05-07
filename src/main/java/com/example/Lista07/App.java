package com.example.Lista07;

import java.time.format.DateTimeFormatter;

import com.example.Lista07.q1.Quadrado;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	Quadrado q = new Quadrado(10);
        System.out.println( q.calcularArea() );
    }
}
