package dataStructures;
/**
 * RB Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class RBNode<E> extends BTNode<E>{
    //color field
    private boolean isRed;

    /**
     *
     * @param elem
     */
    public RBNode(E elem) {
        super(elem);
        isRed=true;
    }

    /**
     *
     * @param element
     * @param parent
     * @param left
     * @param right
     */
    public RBNode( E element, RBNode<E> parent,
                       RBNode<E> left, RBNode<E> right ){
        super(element, parent,left, right);
        isRed=true;
    }

    public RBNode(E elem, RBNode<E> parent) {
        super(elem,parent,null,null);
        isRed=true;
    }

    //TODO: Left as an exercise.
}
