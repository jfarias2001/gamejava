package com.gamejava.ranking_avl.datastructure;

class AVLNode<T> {
    T value;
    AVLNode<T> left;
    AVLNode<T> right;
    int height;

    AVLNode(T value) {
        this.value = value;
        this.height = 1;
    }
}
