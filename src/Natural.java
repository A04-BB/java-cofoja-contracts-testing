import com.google.java.contract.Ensures;
import com.google.java.contract.Invariant;
import com.google.java.contract.Requires;

//Add an invariant here.
@Invariant("data >= 0") //data must always be greater than or equal to zero and data must be lower than the integer max value
public class Natural implements Comparable<Natural> {
	private int data;

	// No contracts required for the following methods.

	@Override
	public boolean equals(Object o) {
		if(!(o instanceof Natural)) return false;
		Natural n = (Natural) o;
		return data==n.data;
	}
	
	public int compareTo(Natural n) { 
		return Integer.compare(data, n.data); 
	}
	
	public Natural(Natural n) {
		this(n.data);
	}

	@Override
	public String toString() {
		return Integer.toString(data); 
	}

	// Add contracts to all following methods.
	@Requires("d >= 0") //data must always be greater than or equal to zero
	@Ensures("data == d") // data is set to the provided value d
	public Natural(int d) {
		data = d;
	}
	
	@Requires("data < Integer.MAX_VALUE") // data must be lower than the integer max value
	@Ensures("data == old(data) + 1") // Ensures data is increased by 1
	public void increment() {
		data++; 
	}
	
	@Requires("data > 0") //data must always be greater than or equal to zero
	@Ensures("data == old(data) - 1")// Ensures data is decreased by 1
	public void decrement() {
		data--;
	}
	
	@Requires({"data <= Integer.MAX_VALUE - n.data"}) // makes sure the value stored in data must not cause an overflow 
	@Ensures("data == old(data) + n.data") // data is updated after the old(data) and n.data is added
	public void add(Natural n) {
		data += n.data;
	}
	
	@Requires({"n.data <= data"}) // subtract cannot result in a negative number (must be less than or equal to data)
	@Ensures("data == old(data) - n.data") // data is updated after the old(data) and n.data is subtracted
	public void subtract(Natural n) {
		data -= n.data;
	}
	
	@Requires({"data <= Integer.MAX_VALUE / n.data"}) // makes sure the value stored in data must not cause an overflow (if the there are 2 large integers it can cause an overflow)
	@Ensures("data == old(data) * n.data") // data is updated after the old(data) and n.data is multiplied 
	public void multiply(Natural n) {
		data *= n.data;
	}
	
	@Requires("n.data > 0") //n.data must always be greater than or equal to zero
	@Ensures("data == old(data) / n.data") // data is updated after the old(data) and n.data is divided
	public void divide(Natural n) {
		data /= n.data;
	}
}

//IN ADDITION you could add a data < Integer.MAX_VALUE to the invariant as well 