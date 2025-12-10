package com.bpi.M2_ACTIVITY6;

public class Exercise2 {

	public static void main(String[] args) {
	      // instantiate Car and Truck
	      // call their methods
			
			 Vehicle truck = new Truck(8, "Volvo");
			 Vehicle car = new Car(4, "Porsche"); 
		     
			 //truck:
			 runVehicle(truck);
			 refuelVehicle(truck);
			 destroyVehicle(truck);
			 
			 System.out.println("----------------------------------------------");
			 //car:
			 runVehicle(car);
			 refuelVehicle(car);
			 destroyVehicle(car);
			 
			}

			
			private static void runVehicle(Vehicle vehicle) {
				
				vehicle.startEngine();
				
			}
			
			
			private static void refuelVehicle(Vehicle vehicle) {
				
				vehicle.refuel();
				
			}
			
			
			
			private static void destroyVehicle(Vehicle vehicle) {

				vehicle.destroy();

			}
				
				
			
			
		}
