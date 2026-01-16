package com.bpi.M4_ACTIVITY8;

@FunctionalInterface
public interface BankTestOperation {
	
	void execute() throws InvalidAmountException,	InsufficientFundsException;
	

}
