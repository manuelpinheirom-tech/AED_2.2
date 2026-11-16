package dataStructures;

import java.io.Serial;
import java.io.Serializable;

/**
 * Binary Tree Node
 *
 * Space complexity: O(1) per node
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
@SuppressWarnings("serial")
class BTNode<E> implements InfoNode<E>, Serializable {
    // Element stored in the node.
    private E element;
    // (Pointer to) the father.
    private InfoNode<E> parent;
    // (Pointer to) the left child.
    private InfoNode<E> leftChild;
    // (Pointer to) the right child.
    private InfoNode<E> rightChild;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Constructor
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param elem
     */
    BTNode(E elem){
        this(elem,null,null,null);
    }

    /**
     * Constructor
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param elem
     * @param parent
     */
    BTNode(E elem, BTNode<E> parent) {
        this(elem,parent,null,null);
    }

    /**
     * Constructor
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param elem
     * @param parent
     * @param leftChild
     * @param rightChild
     */
    BTNode(E elem, BTNode<E> parent, BTNode<E> leftChild, BTNode<E> rightChild){
        element=elem;
        this.parent=parent;
        this.leftChild=leftChild;
        this.rightChild=rightChild;
    }

    /**
     *  Returns the element of the node
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return
     */
    public E getElement() {
        return element;
    }

    /**
     * Returns the left son of node
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return
     */
    InfoNode<E> getLeftChild(){
        return leftChild;
    }

    /**
     * Returns the right son of node
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return
     */
    InfoNode<E> getRightChild(){
        return rightChild;
    }

    /**
     * Returns the parent of node
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return
     */
    InfoNode<E> getParent(){
        return parent;
    }


    /**
     * Update the element
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param elem
     */
    public void setElement(E elem) {
        element=elem;
    }

    /**
     * Update the left child
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param node
     */
    void setLeftChild(InfoNode<E> node) {
        leftChild=node;
    }

    /**
     * Update the right child
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param node
     */
    void setRightChild(InfoNode<E> node) {
        rightChild=node;
    }

    /**
     * Update the parent
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param node
     */
    void setParent(InfoNode<E> node) {
        parent=node;
    }


    /**
     * Returns the height of the subtree rooted at this node.
     *
     * Time complexity: Best case: O(N), Worst case: O(N) where N is the number of nodes in the subtree
     */
    int getHeight() {
        //TODO: Left as an exercise.
        int leftHeight = 0;
        int rightHeight = 0;

        if (leftChild != null) {
            leftHeight = ((BTNode<E>) leftChild).getHeight();
        }

        if (rightChild != null) {
            rightHeight = ((BTNode<E>) rightChild).getHeight();
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the subtree
     *
     * @return
     */
    BTNode<E> furtherLeftElement() {
        //TODO: Left as an exercise.
        BTNode<E> node = this;
        while (node.leftChild != null)
            node = (BTNode<E>) node.leftChild;
        return node;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the subtree
     */
    BTNode<E> furtherRightElement() {
        //TODO: Left as an exercise.
        BTNode<E> node = this;
        while (node.rightChild != null)
            node = (BTNode<E>) node.rightChild;
        return node;
    }
}