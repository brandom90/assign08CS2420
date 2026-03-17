package assign08;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Class creates a binary search tree that automatically sort the object's least
 * greatest using natural ordering.
 * 
 * @author Gia Giang and Brandon Miles
 * @version Mar 15, 2026
 * @param <Type> - The type of elements the object contain.
 */
public class BinarySearchTree<Type extends Comparable<? super Type>> implements SortedSet<Type> {

	/**
	 * Helper class that creates a BinaryNode with a method to find a tree's
	 * successor.
	 * 
	 * @param <Type> - The type of elements the object contain.
	 */
	private static class BinaryNode<Type> {
		private BinaryNode<Type> parent;
		private BinaryNode<Type> left;
		private BinaryNode<Type> right;
		public Type data;

		/**
		 * Constructor that initializes binary node and creates its references to its
		 * data and its left, right children, its parent.
		 * 
		 * @param data   is the element the node stores
		 * @param left   is the left child of the node
		 * @param right  is the right child of the node
		 * @param parent is the parent of the node
		 */
		public BinaryNode(Type data, BinaryNode<Type> left, BinaryNode<Type> right, BinaryNode<Type> parent) {
			this.data = data;
			this.left = left;
			this.right = right;
			this.parent = parent;
		}

		/**
		 * Sets a node's data
		 * 
		 * @param data is the element the node stores
		 */
		private void setData(Type data) {
			this.data = data;
		}

		/**
		 * Driver method for the successor recursion
		 * 
		 * @return the leftmost node in the right subtree of a node
		 */
		public BinaryNode<Type> successor() {
			if (this.right != null) {
				return right.successorRecurse();
			}
			BinaryNode<Type> node = this;
			BinaryNode<Type> p = this.parent;
			while (p != null && node == p.right) {
				node = p;
				p = p.parent;
			}
			return p;
		}

		/**
		 * Successor method finds the leftmost node in the right subtree of a node.
		 * 
		 * @return the leftmost node in the right subtree of a node
		 */
		private BinaryNode<Type> successorRecurse() {
			if (this.left == (null)) {
				return this;
			}
			return left.successorRecurse();
		}

		/**
		 * Recursive method to fins the left most node
		 * 
		 * @return the leftmost node in the tree.
		 */
		public BinaryNode<Type> leftMost() {
			if (this.left == (null)) {
				return this;
			}
			return left.leftMost();
		}

	}

	private BinaryNode<Type> root;
	private int count;

	/**
	 * Constructor that initializes a node's root and element count in the tree.
	 */
	public BinarySearchTree() {
		this.root = null;
		this.count = 0;
	}

	/**
	 * Class that adds a binary node to the tree.
	 * 
	 * @param item is the node to be added to the tree
	 * @return true if we added a new node, false if otherwise.
	 */
	@Override
	public boolean add(Type item) {
		if (count == 0) {
			this.root = new BinaryNode<Type>(item, null, null, null);
			count++;
			return true;
		} else {
			BinaryNode<Type> current = root;
			while (true) {
				if (current.data.compareTo(item) > 0) {
					if (current.left == null) {
						current.left = new BinaryNode<Type>(item, null, null, current);
						count++;
						return true;
					}
					current = current.left;
				} else if (current.data.compareTo(item) < 0) {
					if (current.right == null) {
						current.right = new BinaryNode<Type>(item, null, null, current);
						count++;
						return true;
					}
					current = current.right;
				} else {
					return false;
				}
			}
		}

	}

	/**
	 * Adds all the elements in the given collection to the binary tree.
	 * 
	 * @param items is the list of items to be added to the tree.
	 */
	@Override
	public void addAll(Collection<? extends Type> items) {
		for (Type item : items) {
			add(item);
		}

	}

	/**
	 * Class that checks if an item exists in the instance's binary tree.
	 * 
	 * @param item to check.
	 * @return true if found, false otherwise.
	 */
	@Override
	public boolean contains(Type item) {
		BinaryNode<Type> current = root;
		while (current != null) {
			if (current.data.compareTo(item) > 0) {
				if (current.left == null) {
					return false;
				}
				current = current.left;
			} else if (current.data.compareTo(item) < 0) {
				if (current.right == null) {
					return false;
				}
				current = current.right;
			} else {
				return true;
			}
		}
		return false;
	}

	private boolean removeChildCondition(BinaryNode<Type> current) {
		if (current.left == (null) && current.right == (null)) {
			if (current.parent.data.compareTo(current.data) > 0) { // 0 child condition remove
				current.parent.left = null;
				count--;
				return true;
			} else {
				current.parent.right = null;
				count--;
				return true;
			}
		} else if (current.left == (null) || current.right == (null)) { // 1 child condition remove
			BinaryNode<Type> child = (current.left != null) ? current.left : current.right;
			child.parent = current.parent;

			if (current.parent.data.compareTo(current.data) > 0) {
				current.parent.left = child;
			} else {
				current.parent.right = child;
			}
			count--;
			return true;

		} else {
			BinaryNode<Type> temp = current.successor(); // 2 child condition remove
			current.setData(temp.data);

			if (temp.parent.left == temp)
				temp.parent.left = temp.right;
			else
				temp.parent.right = temp.right;

			if (temp.right != null)
				temp.right.parent = temp.parent;

			count--;
			return true;

		}
	}

	/**
	 * Class that removes an element in the binary tree.
	 * 
	 * @param item to be removed
	 * @return true if object was removed, false otherwise.
	 */
	public boolean remove(Type item) {
		if (count == 0 || root == null) {
			return false;
		} else {
			BinaryNode<Type> current = root;
			if (root.data.equals(item)) {
				if (root.left == null && root.right == null) {
					root = null;
				} else if (root.left == null) {
					root = root.right;
					root.parent = null;
				} else if (root.right == null) {
					root = root.left;
					root.parent = null;
				} else {
					BinaryNode<Type> temp = root.successor();
					root.setData(temp.data);
					if (temp.parent.left == temp)
						temp.parent.left = temp.right;
					else
						temp.parent.right = temp.right;
					if (temp.right != null)
						temp.right.parent = temp.parent;
				}
				count--;
				return true;
			}
			while (current != null) {
				if (current.data.compareTo(item) > 0) {
					if (current.left == (null)) {
						return false;
					}
					current = current.left;
				} else if (current.data.compareTo(item) < 0) {
					if (current.right == (null)) {
						return false;
					}
					current = current.right;
				} else {
					return removeChildCondition(current);
				}
			}
			return false;
		}
	}

	/**
	 * Returns the first/smallest element of the binary tree.
	 * 
	 * @return the first element of the binary tree.
	 * @throws NoSuchElementException if tree is empty
	 */
	@Override
	public Type first() throws NoSuchElementException {
		if (count == 0) {
			throw new NoSuchElementException();
		}
		BinaryNode<Type> current = root;
		while (true) {
			if (!(current.left == (null))) {
				current = current.left;
			} else {
				return current.data;
			}
		}
	}

	/**
	 * Returns the last/greatest element in the binary tree.
	 * 
	 * @return Returns the last/greatest element in the binary tree.
	 * @throws NoSuchElementException if tree is empty
	 */
	@Override
	public Type last() throws NoSuchElementException {
		if (count == 0) {
			throw new NoSuchElementException();
		}
		BinaryNode<Type> current = root;
		while (true) {
			if (!(current.right == (null))) {
				current = current.right;
			} else {
				return current.data;
			}
		}
	}

	/**
	 * Returns the size of the binary tree.
	 * 
	 * @return the size of the binary tree.
	 */
	@Override
	public int size() {
		return count;
	}

	/**
	 * Checks if binary tree is empty.
	 * 
	 * @return true if empty, false otherwise.
	 */
	@Override
	public boolean isEmpty() {
		return count == 0;
	}

	/**
	 * Removes all binary nodes in the binary tree.
	 */
	@Override
	public void clear() {
		root = null;
		count = 0;
	}

	/**
	 * Creates an new instance of the BST iterator.
	 * 
	 * @return an instance of BST iterator.
	 */
	@Override
	public Iterator<Type> iterator() {
		return new BinarySearchTreeIterator();
	}

	/**
	 * Helper class that defines the custom generic iterator for BST.
	 * 
	 * @Type - The type of elements the object contain.
	 */
	private class BinarySearchTreeIterator implements Iterator<Type> {
		private BinaryNode<Type> current = (root != null) ? root.leftMost() : null;
		private BinaryNode<Type> lastReturned;

		/**
		 * Checks if there is the next element.
		 * 
		 * @return true if found, false otherwise.
		 */
		@Override
		public boolean hasNext() {
			return current != null;
		}

		/**
		 * Traverses through the binary using the current binary node successor to
		 * check.
		 * 
		 * @return the next largest binary node data.
		 */
		public Type next() {
			if (!hasNext())
				throw new NoSuchElementException();
			lastReturned = current;
			Type data = current.data;
			current = current.successor();
			return data;
		}

		/**
		 * Remove current binary node from the tree depends on how many kids the node
		 * has.
		 */
		public void remove() {
			if (lastReturned == null)
				throw new IllegalStateException();
			removeChildCondition(lastReturned);
			lastReturned = null;
		}

	}
}
