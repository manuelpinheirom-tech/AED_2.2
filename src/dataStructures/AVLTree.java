package dataStructures;

import java.io.Serial;

/**
 * AVL Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLTree<K extends Comparable<K>,V> extends AdvancedBSTree<K,V>{

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * Constructor
     */
    public AVLTree(){
        super();
    }
    public AVLTree(Comparator<K> compare){
        super(compare);
    }
    /**
     * If exists an entry with this Key, update the node with new element
     * and return the old value of the entry
     * otherwise, insert the newNode, "rebalance"
     * from the insertion position and return value
     *
     * @param key
     * @param value
     * @return
     */
    public V put(K key, V value) {
        //TODO: Left as an exercise.
        if (root == null) {
            return insertRoot(key, value);
        }

        AVLNode<Entry<K, V>> target = findInsertionPoint(key);
        int cmp = compare(key, target.getElement().key());

        if (cmp == 0) {
            V oldValue = target.getElement().value();
            target.setElement(new Entry<>(key, value));
            return oldValue;
        }

        return insertChild(target, key, value, cmp);
    }

    /**
     * Inserts the first node into an empty tree.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    private V insertRoot(K key, V value) {
        root = new AVLNode<>(new Entry<>(key, value));
        currentSize++;
        invariant();
        return null;
    }

    /**
     * Finds the node with the given key, or the parent where the key should be inserted.
     *
     * Time complexity: Best case: O(1), Worst case: O(log N)
     */
    private AVLNode<Entry<K, V>> findInsertionPoint(K key) {
        AVLNode<Entry<K, V>> current = (AVLNode<Entry<K, V>>) root;
        AVLNode<Entry<K, V>> parent = null;

        while (current != null) {
            parent = current;
            int cmp = compare(key, current.getElement().key());
            if (cmp == 0) {
                return current;
            } else if (cmp < 0) {
                current = (AVLNode<Entry<K, V>>) current.getLeftChild();
            } else {
                current = (AVLNode<Entry<K, V>>) current.getRightChild();
            }
        }
        return parent;
    }

    /**
     * Inserts a new child under the given parent and rebalances the tree.
     *
     * Time complexity: Best case: O(1), Worst case: O(log N)
     */
    private V insertChild(AVLNode<Entry<K, V>> parent, K key, V value, int cmp) {
        AVLNode<Entry<K, V>> newNode = new AVLNode<>(new Entry<>(key, value), parent);
        if (cmp < 0) {
            parent.setLeftChild(newNode);
        } else {
            parent.setRightChild(newNode);
        }
        currentSize++;
        rebalance(parent);
        invariant();
        return null;
    }

    /**
     * If does not exist a entry with this Key, return null
     * otherwise, remove the node where is the element with this key,
     * "rebalance" from the removal position and return value
     * @param key whose entry is to be removed from the map
     * @return
     */
    public V remove(K key) {
        //TODO: Left as an exercise.
        AVLNode<Entry<K, V>> node = findNode(key);
        if (node == null) {
            return null;
        }

        V oldValue = node.getElement().value();
        AVLNode<Entry<K, V>> nodeToRemove = resolveNodeToRemove(node);
        AVLNode<Entry<K, V>> parent = unlinkNode(nodeToRemove);

        currentSize--;
        if (parent != null) {
            rebalance(parent);
        }
        invariant();
        return oldValue;
    }

    /**
     * Finds and returns the node with the specified key, or null if not found.
     *
     * Time complexity: Best case: O(1), Worst case: O(log N)
     *
     * @param key key to search for
     * @return the matching node, or null if absent
     */
    private AVLNode<Entry<K, V>> findNode(K key) {
        AVLNode<Entry<K, V>> current = (AVLNode<Entry<K, V>>) root;
        while (current != null) {
            int cmp = compare(key, current.getElement().key());
            if (cmp == 0) {
                return current;
            } else if (cmp < 0) {
                current = (AVLNode<Entry<K, V>>) current.getLeftChild();
            } else {
                current = (AVLNode<Entry<K, V>>) current.getRightChild();
            }
        }
        return null;
    }

    /**
     * Resolves the node to be physically unlinked.
     * If the target node has two children, copies its in-order successor's
     * element into it and returns the successor; otherwise returns the node itself.
     *
     * Time complexity: Best case: O(1), Worst case: O(log N)
     *
     * @param node node to remove
     * @return node with at most one child to be physically removed
     */
    private AVLNode<Entry<K, V>> resolveNodeToRemove(AVLNode<Entry<K, V>> node) {
        if (node.getLeftChild() != null && node.getRightChild() != null) {
            AVLNode<Entry<K, V>> successor = (AVLNode<Entry<K, V>>)
                    ((BTNode<Entry<K, V>>) node.getRightChild()).furtherLeftElement();
            node.setElement(successor.getElement());
            return successor;
        }
        return node;
    }

    /**
     * Unlinks a node that has at most one child (leaf, single child, or root)
     * and returns its parent node.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param node node with at most one child
     * @return parent of the unlinked node, or null if root was removed
     */
    private AVLNode<Entry<K, V>> unlinkNode(AVLNode<Entry<K, V>> node) {
        AVLNode<Entry<K, V>> child = (node.getLeftChild() != null)
                ? (AVLNode<Entry<K, V>>) node.getLeftChild()
                : (AVLNode<Entry<K, V>>) node.getRightChild();
        AVLNode<Entry<K, V>> parent = (AVLNode<Entry<K, V>>) node.getParent();

        if (child != null) {
            child.setParent(parent);
        }

        if (parent == null) {
            root = child;
        } else if (parent.getLeftChild() == node) {
            parent.setLeftChild(child);
        } else {
            parent.setRightChild(child);
        }

        return parent;
    }

    /**
     * Rebalance method called by insert and remove.  Traverses the path from
     * zPos to the root. For each node encountered, we recompute its height
     * and perform a trinode restructuring "restructure" if it's unbalanced.
     * the rebalance is completed with O(log n)running time
     */
    void rebalance(AVLNode<Entry<K,V>> zPos) {
        //TODO: Left as an exercise.
        while (zPos != null) {
            zPos.updateHeight();

            if (!zPos.isBalanced()) {
                zPos = rebalanceNode(zPos);
            }

            zPos = (AVLNode<Entry<K, V>>) zPos.getParent();
        }
    }

    /**
     * Restructures an unbalanced node using trinode restructuring (single or double rotation)
     * and updates the heights of the affected nodes.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param zPos the unbalanced node
     * @return the new root of the restructured subtree
     */
    private AVLNode<Entry<K, V>> rebalanceNode(AVLNode<Entry<K, V>> zPos) {
        AVLNode<Entry<K, V>> y = zPos.tallerChild();
        AVLNode<Entry<K, V>> x = y.tallerChild();

        AVLNode<Entry<K, V>> newRoot = (AVLNode<Entry<K, V>>) restructure(x);
        updateSubtreeHeights(newRoot);
        return newRoot;
    }

    /**
     * Updates the heights of the restructured subtree from bottom to top
     * (children first, then the new subtree root).
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param node the root of the restructured subtree
     */
    private void updateSubtreeHeights(AVLNode<Entry<K, V>> node) {
        if (node.getLeftChild() != null) {
            ((AVLNode<Entry<K, V>>) node.getLeftChild()).updateHeight();
        }
        if (node.getRightChild() != null) {
            ((AVLNode<Entry<K, V>>) node.getRightChild()).updateHeight();
        }
        node.updateHeight();
    }

    /**
     * Asserts that the tree satisfies the AVL balance and height invariants.
     *
     * Time complexity: Best case: O(1) (assertions disabled or tree size &lt;= 1),
     * Worst case: O(N), where N is the number of entries in the tree
     */
    private void invariant(){
        assert isAVL(): " AVL tree";
    }

    /**
     * Checks whether the tree satisfies the AVL balance and height invariants.
     *
     * Time complexity: Best case: O(1) (tree is empty, has size 1, or root violates invariant),
     * Worst case: O(N), where N is the number of entries in the tree
     *
     * @return true if the tree is a valid AVL tree, false otherwise
     */
    private boolean isAVL() {
        if (isEmpty() || size()==1)
            return true;
        return isAVL((AVLNode<Entry<K,V>>)root);
    }

    /**
     * Recursively checks whether the subtree rooted at the given node satisfies
     * the AVL balance and height invariants.
     *
     * Time complexity: Best case: O(1) (null node or invariant violation at root),
     * Worst case: O(N), where N is the number of nodes in the subtree
     *
     * @param node the root of the subtree to validate
     * @return true if the subtree is a valid AVL subtree, false otherwise
     */
    private boolean isAVL(AVLNode<Entry<K,V>> node) {
        //TODO: Left as an exercise.
        if (node == null) {
            return true;
        }
        if (!node.isBalanced()) {
            return false;
        }
        AVLNode<Entry<K, V>> left = (AVLNode<Entry<K, V>>) node.getLeftChild();
        AVLNode<Entry<K, V>> right = (AVLNode<Entry<K, V>>) node.getRightChild();

        int leftHeight = (left == null) ? -1 : left.getHeight();
        int rightHeight = (right == null) ? -1 : right.getHeight();

        if (node.getHeight() != 1 + Math.max(leftHeight, rightHeight)) {
            return false;
        }

        return isAVL(left) && isAVL(right);
    }

}
