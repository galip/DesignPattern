package io.github.galip.creational.factory;

public class FactoryDemo {
	public static void main(String args[]) {

		FaxMachineFactory faxMachineFactory = new FaxMachineFactory();
		faxMachineFactory.print();

		PhotoCopyMachineFactory photoCopyMachineFactory = new PhotoCopyMachineFactory();
		photoCopyMachineFactory.print();

	}
}