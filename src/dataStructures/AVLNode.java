package dataStructures;

import java.io.Serial;

/**
 * AVL Tree Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
    @Serial
    private static final long serialVersionUID = 0L;

    // Height of the node
    int height;

    public AVLNode(E elem) {
        super(elem);
        height=0;
    }
    //TODO: Left as an exercise.

    public AVLNode(E element, AVLNode<E> parent) {
        super(element, parent);
        height = 0;
    }

    public AVLNode(E element, AVLNode<E> parent, AVLNode<E> left, AVLNode<E> right) {
        super(element, parent, left, right);
        updateHeight();
    }

    private int height(AVLNode<E> node) {
        if (node == null) return -1;
        return node.getHeight();
    }

    int getHeight() {
        return height;
    }

    void updateHeight() {
        int leftHeight = height((AVLNode<E>) getLeftChild());
        int rightHeight = height((AVLNode<E>) getRightChild());
        height = 1 + Math.max(leftHeight, rightHeight);
    }

    int getBalanceFactor() {
        return height((AVLNode<E>) getLeftChild()) - height((AVLNode<E>) getRightChild());
    }

    boolean isBalanced() {
        int balance = getBalanceFactor();
        return balance >= -1 && balance <= 1;
    }

    AVLNode<E> tallerChild() {
        AVLNode<E> left = (AVLNode<E>) getLeftChild();
        AVLNode<E> right = (AVLNode<E>) getRightChild();
        int leftHeight = height(left);
        int rightHeight = height(right);

        if (leftHeight > rightHeight) return left;
        if (leftHeight < rightHeight) return right;

        AVLNode<E> parent = (AVLNode<E>) this.getParent();
        if (parent != null && this == parent.getLeftChild()) {
            return left;
        }
        return right;
    }
    
}
