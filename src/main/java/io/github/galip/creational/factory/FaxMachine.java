package io.github.galip.creational.factory;

public class FaxMachine implements Printer {
	@Override
	public void print() {
		System.out.println("Fax machine is working.");
	}
}