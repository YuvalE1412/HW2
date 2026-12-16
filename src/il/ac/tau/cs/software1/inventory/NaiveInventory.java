package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collection;
	private int n;
	

	public NaiveInventory() {
		collection = new Collectible[INITIAL_CAPACITY];
		n = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int a = collection.length;
		if (n == a){
			Collectible[] bigCollection = new Collectible[2*a];
			for(int i = 0; i<n; i++){
				bigCollection[i] = collection[i];
			}	
			collection = bigCollection;
		}
		collection[n] = collectible;
		n++;
		
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		for(int i = 0; i < n; i++){
			weight += collection[i].getWeight();
		}
		
		return weight;
	}

	@Override
	public int getCurrentCount() {
		
		return n;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		
		return collection;
	}
}
