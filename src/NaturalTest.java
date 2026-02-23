import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.Test;

import com.google.java.contract.PreconditionError;


public class NaturalTest {
	
	// Precondition for Natural
	@Test
	public void testNatrualPreconFail() {
		assertThrows(PreconditionError.class, () -> {
			new Natural(-1);  // precondition fails as the value is a negative number   
          });
	}
	
	// Postcondition for Natural
	@Test
	public void testNatrualGood() {
	    new Natural(5);  // valid object as it is positive  
	}
	
	// Precondition for Increment
	@Test
	public void testIncrementPreconFail() {
	    Natural n = new Natural(Integer.MAX_VALUE); // creates the value as the max value that you can have 
	    assertThrows(PreconditionError.class, () -> {
	    	 n.increment(); // that max value is then used for the increment method and it fails as it cause an overflow  
          });
	}

	// Postcondition for Increment
	@Test
	public void testIncrementGOOD() {
	    Natural n = new Natural(4); // creates the value as 4
	    n.increment();   // value is increased by 1
	}
	
	// Precondition for decrement
	@Test
	public void testDecrementPreconFail() {
	    Natural n = new Natural(0); // value is set to 0 
	    assertThrows(PreconditionError.class, () -> {
	    	n.decrement();  // Value is decreased by 1 meaning it will fail as there are non negative numbers allowed   
         });
	}
	
	// Postcondition for decrement
	@Test
	public void testDecrementGOOD() {
	    Natural n = new Natural(5); // value is 5
	    n.decrement();  // value is decreased by 1 (5-1 = 4) which means it is valid 
	}
	
	// Precondition for Add
	@Test
	public void testAddPreconFail() {
	    Natural a = new Natural(Integer.MAX_VALUE); // value a is the max value 
	    Natural b = new Natural(1); // value b is 1
	    assertThrows(PreconditionError.class, () -> {
	    	a.add(b);   //adds both values a and b which causes an overflow   
         });    
	}
	
	// Postcondition for ADD
	@Test
	public void testAddGood() {
	    Natural a  = new Natural(6); // value is set to 6 
	    Natural b = new Natural(3); // value is set to 3
	    a.add(b);   // adds 6 and 3
	}
	
	// Precondition for Subtract 
	@Test
	public void testSubtractPreconFail() {
	    Natural n = new Natural(3); // value is set to 3
	    assertThrows(PreconditionError.class, () -> {
	    	n.subtract(new Natural(4));  // Subtracts 3 by 5 which is a negative number returned which violates the requires
         });
	}
	
	// Postcondition for Subtract
	@Test
	public void testSubtractGood() {
	    Natural a  = new Natural(5); // value is set to 5
	    Natural b = new Natural(4); // value is set to 4
	    a.subtract(b);  // subtracts 5 - 4 which gives 1  
	}
	
	// Precondition for multiply
	@Test
	public void testMultiplyPreconFail() {
	    Natural a = new Natural(Integer.MAX_VALUE); // value is set to the max value
	    Natural b = new Natural(2); // value is set 2 
	    assertThrows(PreconditionError.class, () -> {
	    	a.multiply(b);  // causes an overflow 
	    });
	};
	
	// Postcondition for multiply
	@Test
	public void testMultiplyGood() {
	    Natural a = new Natural(6); // value is set to 6 
	    Natural b = new Natural(7); // value is set to 7 
	    a.multiply(b);  // multiples 6 and 7 which means that it it less than the max value
	}

	// Precondition for divide
	@Test
	public void testDividePreconFail() {
	    Natural a = new Natural(10); // set the value to 10
	    Natural b = new Natural(0); // set the value to 0 
	    assertThrows(PreconditionError.class, () -> {
	    	a.divide(b);  // 10 dived by 0 
	    });
	}
	
	// Postcondition for divide
	@Test
	public void testDivideGood() {
	    Natural a = new Natural(20); // value is set to 20 
	    Natural b = new Natural(4); // value is set to 4
	    a.divide(b); // 20 dived by 4 which is 5   
	}


	
	
	
}
