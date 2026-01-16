package com.bpi.M4_ACTIVITY7;

@FunctionalInterface
public interface BankTestOperation {
	
	void execute() throws InvalidAmountException,	InsufficientFundsException;
	

}
