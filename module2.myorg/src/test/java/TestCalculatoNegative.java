

import java.time.LocalDateTime;


import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import calc.Calculator2;

public class TestCalculatoNegative {
	

	@BeforeClass
	public void beforeTestCalculatorNegative () {
		System.out.println("Executing Before TestClass Activity at " + LocalDateTime.now());
	}
	
	@AfterClass
	public void afterTestCalculatorNegative () {
		System.out.println("Executing After TestClass Activity at " + LocalDateTime.now());
	}
	
	
	
	@Test ( groups = { "smoke"} , expectedExceptions = {ArithmeticException.class} , expectedExceptionsMessageRegExp = "Division by zero *" )
	public void testDivision() {
		
		System.out.println("Executing " +  Thread.currentThread().getStackTrace()[1].getMethodName() + " at " + LocalDateTime.now());
		int quotitent = Calculator2.divide(100,0);
			//Test
	}
	
	//@Test ( expectedExceptions = { ArithmeticException.class} , expectedExceptionsMessageRegExp = "Division by zero"  )
	public void testMod() {
		
		System.out.println("Executing " +  Thread.currentThread().getStackTrace()[1].getMethodName() + " at " + LocalDateTime.now());
		int quotitent = Calculator2.mod(100,0);
			
	}

	@Test ( groups = { "regression"} , expectedExceptions = {IllegalArgumentException.class} ,  expectedExceptionsMessageRegExp ="Negative number not allowed" )
	public void testSqrt() {
		
		System.out.println("Executing " +  Thread.currentThread().getStackTrace()[1].getMethodName() + " at " + LocalDateTime.now());
		double sum = Calculator2.sqrt(-10);
		//Assert.assertTrue(sum == 30, "Add Assertion Failed");
		
	}
	
	@Test ( groups = { "regression"} ) //, expectedExceptions = {IllegalArgumentException.class} ,  expectedExceptionsMessageRegExp ="Negative number not allowed" )
	public void testSqrtInt() {
		
		System.out.println("Executing " +  Thread.currentThread().getStackTrace()[1].getMethodName() + " at " + LocalDateTime.now());
		double sum = Calculator2.sqrt(9);
		//Assert.assertTrue(sum == 30, "Add Assertion Failed");
		
	}


}
