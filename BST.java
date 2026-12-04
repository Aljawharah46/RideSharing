class BSTNode<K extends Comparable<K>, T> {
	public K key;
	public T data;
	public BSTNode<K, T> left;
	public BSTNode<K, T> right;

	public BSTNode(K k, T val) {
		key = k;
		data = val;
		left = right = null;
	}
}

public class BST<K extends Comparable<K>, T> implements IBST<K, T> {
	private BSTNode<K, T> root;
	private BSTNode<K, T> current;
	private int size;

	public BST() {
		root = current = null;
		size = 0;
	}

	public boolean empty() {
		return root == null;
	}

	public int size() {
		return size;
	}

	public boolean findKey(K key) {
		BSTNode<K, T> temp = root;
		while (temp != null) {
			int res = key.compareTo(temp.key);
			if (res == 0) { // key is found
				current = temp;
				return true;
			} else if (res < 0) // key is smaller; search at the left
				temp = temp.left;
			else if (res > 0) // key is greater; search at the right
				temp = temp.right;
		}
		return false; // key is not in the tree
	}

	public T retrieve() {
		return current.data;
	}

	public boolean insert(K key, T val) {
		if (findKey(key))
			return false;

		BSTNode<K, T> newNode = new BSTNode<K, T>(key, val); // new node

		if (root == null)
			root = current = newNode;
		else {
			BSTNode<K, T> p = root;
			BSTNode<K, T> q = null; // parent of p
			while (p != null) {
				q = p;
				if (key.compareTo(p.key) < 0)
					p = p.left;
				else
					p = p.right;
			}
			if (key.compareTo(q.key) < 0)
				q.left = newNode;
			else
				q.right = newNode;
			current = newNode;
		}
		size++;
		return true;
	}

	public boolean removeKey(K key) {
		BSTNode<K, T> p = root;
		BSTNode<K, T> q = null; // parent of p
		boolean found = false;
		while (p != null && !found) {
			int res = key.compareTo(p.key);
			if (res < 0) { // look at the left
				q = p;
				p = p.left;
			} 
			else if (res > 0) { // look at the right
				q = p;
				p = p.right;
			} 
			else
				found = true; // found the key
		}
		if (found) {
			// node has two children
			if (p.left != null && p.right != null) {
				BSTNode<K, T> min = p.right;
				q = p;
				while (min.left != null) {
					q = min;
					min = min.left;
				}
				p.key = min.key;
				p.data = min.data;
				p = min;
			}
			// node has one or no children
			BSTNode<K, T> child;
			if (p.left != null)
				child = p.left;
			else
				child = p.right;
			if (q == null)
				root = child;
			else if (q.left == p)
				q.left = child;
			else
				q.right = child;

			size--;
			current = root;
			return true;
		} else
			return false;
	}

	public LinkedList<T> inOrder() {
		LinkedList<T> L = new LinkedList<T>();
		inOrder(root, L);
		return L; // returns all the data in increasing order of key
	}

	private void inOrder(BSTNode<K, T> p, LinkedList<T> L) {
		if (p == null) // base case
			return;
		inOrder(p.left, L); // recursion, smaller key inserted first
		L.insert(p.data); // insert this node's data
		inOrder(p.right, L); // recursion, larger keys inserted next
	}

	public LinkedList<T> rangeSearch(K low, K high) {
		LinkedList<T> L = new LinkedList<T>();
		rangeSearch(root, L, low, high);
		return L;
	}

	private void rangeSearch(BSTNode<K, T> p, LinkedList<T> L, K low, K high) { // private helper method
		if (p == null)
			return;
		if (p.key.compareTo(low) < 0) // key is smaller than low; search at right
			rangeSearch(p.right, L, low, high); // recursion
		else if (p.key.compareTo(high) > 0)// key is greater than high; search at left
			rangeSearch(p.left, L, low, high); // recursion
		else {
			rangeSearch(p.left, L, low, high); // recursion, smaller key inserted first
			L.insert(p.data); // insert this node's data
			rangeSearch(p.right, L, low, high); // recursion, larger keys inserted next
		}
	}

	public int height() {
		return height(root);
	}

	private int height(BSTNode<K, T> p) { // private helper method
		if (p == null) // base case
			return 0;
		int left = height(p.left); // height of the left subtree
		int right = height(p.right); // height of the right subtree
		if (left > right) // decide which one is taller
			return 1 + left;
		else
			return 1 + right;
	}

	public int nbKeyComp(K key) {
		return nbKeyComp(root, key);
	}
	
	private int nbKeyComp(BSTNode<K, T> p, K key) { // private helper method
		if (p == null) // base case
			return 0;
		int res = p.key.compareTo(key);
		if (res < 0) // key is greater; count this node, and search at the right
			return 1 + nbKeyComp(p.right, key);
		else if (res > 0) // key is less; count this node, and search at the left
			return 1 + nbKeyComp(p.left, key);
		else
			return 1; // key found, count this node
	}

}
