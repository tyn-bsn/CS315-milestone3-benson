
/**
 * Defines the basics of a hash table class.
 * 
 * @author Dr. Richard S. Stansbury
 *
 */

import java.io.BufferedReader;
import java.io.FileReader;

public class ProbingHashTable<T> {

	int tableSize;
	KeyedItem<T>[] table;

	/**
	 * Constructor
	 * 
	 * @param size - size of the hash table.
	 */
	@SuppressWarnings("unchecked")
	public ProbingHashTable(int size) {
		this.table = new KeyedItem[size];
		this.tableSize = size;
	}

	/**
	 * Returns the hash given a comparable key.
	 * 
	 * @param key - key to hash
	 * @return hash value or -1 if error.
	 */
	public int getHash(Comparable key) {
		if (key instanceof Integer)
			return getIntHash(((Integer) key).intValue());
		else if (key instanceof String)
			return getStringHash((String) key);
		else {
			System.out.println("Invalid key: strings or integers only." + key);
			return -1;
		}
	}

	/**
	 * Converts string into an integer by summing chars
	 * then returns a hash given the resulting integer.
	 * 
	 * @param str - string to hash
	 * @return hash value
	 */
	public int getStringHash(String str) {
		long val = 0;
		int R = 31; // A small prime number
		char[] chars = str.toCharArray();

		for (int i = 0; i < chars.length; i++)
			val = R * val + chars[i];

		int i = (int) (val % tableSize);
		if (i < 0)
			i += tableSize;

		return i;
	}

	/**
	 * Returns a start index into the table given a key
	 * 
	 * @param key - key to hash
	 * @return hash value
	 */
	public int getIntHash(int key) {
		return key % tableSize;
	}

	/**
	 * Prints the items and their location in the table.
	 */
	public void printTable() {
		System.out.println("Table Content:");
		for (int i = 0; i < table.length; i++) {
			// Print if there and valid.
			if ((table[i] != null) && table[i].isValid())
				System.out.println(i + "\t" + table[i]);
		}
	}

	/**
	 * Adds an item to the hash table and returns its index in the table.
	 * -1 implies item not added because duplicate or full.
	 * 
	 * @param item - item to add
	 * @return index of item added or -1 if error.
	 */
	public int add(KeyedItem<T> item) {

		int startHash = getHash(item.getKey());
		int hash = startHash;

		do {
			if ((table[hash] == null) || (!table[hash].isValid())) {
				table[hash] = item;
				return hash;
			} else if (item.compareTo(table[hash]) == 0) {

				// If valid, then fail.
				if (table[hash].isValid()) {

					// Milestone 3 Change
					System.out.println("Item already in table. " + item + "--" + table[hash]);
					return -1;
				}
				// Otherwise, continue.

			}
			// Colision occured at current Hash index. Probe to the next location.
			// System.out.println("Collision occured");
			hash = ((hash + 1) % tableSize); // increment and modulo to handle roll over
		} while (startHash != hash); // Don't want to go full circle.

		System.out.println("Table full.  Could not add item.");
		return -1;
	}

	/**
	 * Deletes an item given a key and returns the item.
	 * 
	 * @param key - key of item being retrieved
	 * @return deleted item.
	 */
	public KeyedItem<T> delete(Comparable key) {
		int startHash = getHash(key);
		int hash = startHash;

		do {
			if (table[hash] == null) {
				System.out.println("Could not find item to delete.");
				return null;
			} else if (key.compareTo(table[hash].getKey()) == 0) {

				// If valid, then set invalid and return the item
				if (table[hash].isValid()) {
					table[hash].setInvalid();
					return table[hash];
				}

				// Otherwise, keep looking just in case it was re-written later.
			}

			// System.out.println("Collision occured");
			hash = ((hash + 1) % tableSize); // increment and modulo to handle roll over

		} while (startHash != hash); // Don't want to go full circle.

		System.out.println("Could not find item to delete.");
		return null;

	}

	/**
	 * Retrieves an item given a key.
	 * 
	 * @param key - key of item being retrieved
	 * @return retrieved item.
	 */
	public KeyedItem<T> get(Comparable key) {

		int startHash = getHash(key);
		int hash = startHash;

		do {
			if (table[hash] == null) {
				return null;
			} else if (key.compareTo(table[hash].getKey()) == 0) {
				// If valid, then return the item
				if (table[hash].isValid())
					return table[hash];

				// Otherwise, keep looking just in case it was re-written later.

			}

			// System.out.println("Collision occured");
			hash = ((hash + 1) % tableSize); // increment and modulo to handle roll over

		} while (startHash != hash); // Don't want to go full circle.

		// System.out.println("Could not find item.");
		return null;
	}

	public static void main(String[] args) {
		ProbingHashTable ht = new ProbingHashTable<Integer>(31);
		String s1, s2, s3;
		String tmpStr;

		KeyedItem<Integer> k1 = new KeyedItem<Integer>("Item 0", 0);
		KeyedItem<Integer> k2 = new KeyedItem<Integer>("Item 1", 1);
		KeyedItem<Integer> k3 = new KeyedItem<Integer>("Item 2", 2);
		ht.add(k1);
		ht.add(k2);
		ht.add(k3);

		try {

			ht.printTable();

			System.out.println("Delete Test:");
			System.out.println(ht.delete("Item 0"));
			System.out.println(ht.delete("Item 2"));

			System.out.println("Retrieve Test");
			System.out.println(ht.get("Item 1"));
			System.out.println(ht.get("Item 2"));

			ht.printTable();

		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

	}

}
