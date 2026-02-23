import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.google.java.contract.ContractImport;
import com.google.java.contract.Ensures;
import com.google.java.contract.Invariant;
import com.google.java.contract.Requires;


//Add an invariant here.
@Invariant({"numbers != null"}) // numbers is never null at any time
public class NaturalList {
	private ArrayList<Natural> numbers;
	
	// No contracts required for the following methods.
	public NaturalList(NaturalList o) { 
		numbers = new ArrayList<Natural>();
		for(Natural n : o.numbers) 
			numbers.add(new Natural(n));
	}
	
	public NaturalList() {
		numbers = new ArrayList<Natural>();
	}
	
	@Override
	public boolean equals(Object o) {
		if(!(o instanceof NaturalList)) return false;
		NaturalList other = (NaturalList) o;
		return numbers.equals(other.numbers);
	}

	@Override
	public String toString() {
		return numbers.toString(); 
	}

	// Add contracts to all following methods.
	@Requires("n != null") // makes sure that none of the values are null 
	@Ensures({"numbers.size() == old(numbers.size()) + 1", //make sure the list size is increased by one
		"numbers.get(numbers.size() - 1) == n"}) //n should be added at the end of the list 
	public void push(Natural n) {
		numbers.add(n);
	}
	
	@Requires("i >= 0 && i < numbers.size()") //index must not be negative and must be less than the size of the list 
	@Ensures({"result == numbers.get(i)"}) // value returned by result is the exact value that that is at the index i
	public Natural get(int i) {
		return numbers.get(i);
	}
	
	
	@Requires({ "i >= 0 && i < numbers.size()"}) //index must not be negative and must be less than the size of the list 
	@Ensures("numbers.get(i) == n") // make sure the value at index i is set to n 
	public void set(int i, Natural n) {
		numbers.set(i, n);
	}
	
	//No requires needed because in dosen't ask for a specific input 
	@Ensures("SortedGood(numbers)") // make sure the list is in ascending order
	public void sort() {
		Collections.sort(numbers);
	}
	
	@Requires("n != null") // when searching n cannot be null 
	@Ensures({"numbers.contains(n) ? result >= 0 : result < 0",  // if the list contains value of n (returns when the in index is found (non-negative))
		                                   //if the list doesn't contain n (returns a negative number which shows where n should be inserted to maintain the order)
		"numbers == old(numbers)", // make sure list is unchanged
		"numbers.size() == old(numbers.size())"}) // Size of the list after sorting must be exactly the same
	public int search(Natural n) {
		return Collections.binarySearch(numbers, n);
	}
	
	private boolean SortedGood(List<Natural> list) {
		// loops through every pair of the elements
        for (int i = 0; i < list.size() - 1; i++) {
        	// current element and the next element are are compared
            if (list.get(i).compareTo(list.get(i + 1)) > 0) {
            	// if the list that has a greater element the list is unsorted 
                return false;
            }
        }
        // if all the values are found in the correct order list is sorted
        return true;
    }

}

//IN Addition you could add a method that checks that there are no values in the list that are null (Invariant)
// You could also add the sort method to the requires for the binary search as list needs to be sorted before searching 
//@Ensures("numbers.size() == old(numbers.size())") can be used for sort as well to check if the list is unchanged 