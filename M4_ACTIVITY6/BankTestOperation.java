package com.bpi.M4_ACTIVITY6;

@FunctionalInterface
public interface BankTestOperation {
	
	void execute() throws InvalidAmountException,	InsufficientFundsException;
	

}
