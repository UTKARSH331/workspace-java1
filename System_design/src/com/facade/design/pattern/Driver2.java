package com.facade.design.pattern;

class CPU{
	public void cpuOperation(){
		System.out.println("it is in cpu");
	}
}
class PowerSupply{
	public void powerSupply(){
		System.out.println("it provides powersupply");
	}
	
}

class Memory {
    public void selfTest() {
        System.out.println("Memory: Self-test passed...");
    }
}

class HardDrive {
    public void spinUp() {
        System.out.println("Hard Drive: Spinning up...");
    }
}
class CoolingSystem {
    public void startFans() {
        System.out.println("Cooling System: Fans started...");
    }
}


class OperatingSystem {
    public void load() {
        System.out.println("Operating System: Loading into memory...");
    }
}

//Facade
class ComputerFacade {
 private PowerSupply powerSupply = new PowerSupply();
 private CoolingSystem coolingSystem = new CoolingSystem();
 private CPU cpu = new CPU();
 private Memory memory = new Memory();
 private HardDrive hardDrive = new HardDrive();
// private BIOS bios = new BIOS();
 private OperatingSystem os = new OperatingSystem();

 public void startComputer() {
     System.out.println("----- Starting Computer -----");
     powerSupply.powerSupply();
     coolingSystem.startFans();
    // bios.boot(cpu, memory);
     hardDrive.spinUp();
     os.load();
     System.out.println("Computer Booted Successfully!");
 }
}

public class Driver2 {
	
	public static void main(String[] args) {
		 ComputerFacade c12 = new  ComputerFacade();
		 c12.startComputer();
	}

}
