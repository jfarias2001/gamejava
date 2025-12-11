package com.gamejava.ranking_avl.datastructure;

import java.util.ArrayList;
import java.util.List;

public class AVLTree<T extends Comparable<T>> {

    private AVLNode<T> root;


    public void insert(T value) {
        root = insert(root, value);
    }

    public void remove(T value) {
        root = remove(root, value);
    }

    public boolean contains(T value) {
        return contains(root, value);
    }

    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // ---------- MÉTODOS PRIVADOS: INSERÇÃO ----------

    private AVLNode<T> insert(AVLNode<T> node, T value) {
        if (node == null) {
            return new AVLNode<>(value);
        }

        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = insert(node.left, value);
        } else if (cmp > 0) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }

        updateHeight(node);
        return balance(node);
    }

    // ---------- MÉTODOS PRIVADOS: REMOÇÃO ----------

    private AVLNode<T> remove(AVLNode<T> node, T value) {
        if (node == null) {
            return null;
        }

        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = remove(node.left, value);
        } else if (cmp > 0) {
            node.right = remove(node.right, value);
        } else {
            if (node.left == null || node.right == null) {
                node = (node.left != null) ? node.left : node.right;
            } else {
                AVLNode<T> sucessor = getMinNode(node.right);
                node.value = sucessor.value;
                node.right = remove(node.right, sucessor.value);
            }
        }

        if (node == null) {
            return null;
        }

        updateHeight(node);
        return balance(node);
    }

    private AVLNode<T> getMinNode(AVLNode<T> node) {
        AVLNode<T> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // ---------- BALANCEAMENTO ----------

    private AVLNode<T> balance(AVLNode<T> node) {
        int balanceFactor = getBalance(node);

        if (balanceFactor > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }

        if (balanceFactor > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        if (balanceFactor < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }

        if (balanceFactor < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    // ---------- ROTAÇÕES ----------

    private AVLNode<T> rotateRight(AVLNode<T> y) {
        AVLNode<T> x = y.left;
        AVLNode<T> T2 = x.right;

        x.right = y;
        y.left = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private AVLNode<T> rotateLeft(AVLNode<T> x) {
        AVLNode<T> y = x.right;
        AVLNode<T> T2 = y.left;

        y.left = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // ---------- ALTURA E FATOR DE BALANCEAMENTO ----------

    private int getHeight(AVLNode<T> node) {
        return (node == null) ? 0 : node.height;
    }

    private void updateHeight(AVLNode<T> node) {
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    private int getBalance(AVLNode<T> node) {
        if (node == null) return 0;
        return getHeight(node.left) - getHeight(node.right);
    }

    // ---------- BUSCA E PERCURSO ----------

    private boolean contains(AVLNode<T> node, T value) {
        if (node == null) return false;
        int cmp = value.compareTo(node.value);
        if (cmp == 0) return true;
        if (cmp < 0) return contains(node.left, value);
        return contains(node.right, value);
    }

    private void inOrder(AVLNode<T> node, List<T> acc) {
        if (node == null) return;
        inOrder(node.left, acc);
        acc.add(node.value);
        inOrder(node.right, acc);
    }
}
