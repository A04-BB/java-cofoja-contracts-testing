import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.Test;

import com.google.java.contract.PreconditionError;


public class NaturalListTest {

	
	// Precondition for push 
	@Test
	public void testpushPreconFail() {
	    NaturalList list = new NaturalList(); // empty list 
	    assertThrows(PreconditionError.class, () -> list.push(null)); // Test the requires by violating the rule of !null
	}

	// Postcondition for push 
	@Test
	public void testPushGood() {
		NaturalList list = new NaturalList(); // empty list 
	    Natural n = new Natural(6); // creates the object with the value 5 
	    list.push(n); // adds value 6 to the list  at the end 
	}
	
	// Precondition for get
	@Test
	public void testGetPreconFail() {
	    NaturalList list = new NaturalList(); // empty list
	    assertThrows(PreconditionError.class, () -> list.get(0)); // Requires fails as it looks for 0 and list is empty 
	}
	
	// Postcondition for get
	@Test
	public void testGetGood() {
	    NaturalList list = new NaturalList(); // empty list
	    list.push(new Natural(9)); // adds 5 to the list 

	    list.get(0); // returns 9 from the list as 9 is placed at the index 0 
	}
	
	// Precondition for set
	@Test
	public void testSetPreconFail() {
	    NaturalList list = new NaturalList(); // empty list
	    list.push(new Natural(7)); // adds  7 to the list 

	    assertThrows(PreconditionError.class, () -> list.set(1, new Natural(10))); // should be a precondition fail as the index is invalid

	}
	
	// Postcondition for set
	@Test
	public void testSetGood() {
	    NaturalList list = new NaturalList();// empty list
	    list.push(new Natural(4)); // adds 4 to the list 
	    Natural n = new Natural(10); // creates a new object to 10

	    list.set(0, n); // changes the value at index 0 to 10  
	}
	
	// Postcondition for sort
	@Test
	public void testSortGood() {
	    NaturalList list = new NaturalList();
	    list.push(new Natural(5)); // adds 5 to the list 
	    list.push(new Natural(1)); // adds 1 to the list 
	    list.push(new Natural(3)); // adds 3 to the list 

	    list.sort(); //runs the list sort method (form ascending order) 
	}
	
	// Precondition for search
	@Test
	public void testSearchPreconFail() {
	    NaturalList list = new NaturalList(); // empty list
	    assertThrows(PreconditionError.class, () -> {
	        list.search(null);   // Test the requires by violating the rule of !null
	    });
	}
	
	// Postcondition for Search
	@Test
	public void testSearchGood() {
	    NaturalList list = new NaturalList(); // empty list
	    list.push(new Natural(1)); // adds 1 to the list 
	    list.push(new Natural(3)); // adds 3 to the list
	    list.push(new Natural(5)); // adds 5 to the list

	    list.sort();   // binary search requires sorted list

	    list.search(new Natural(3)); // Valid search as the index  and returns a positive value    
	}



}

