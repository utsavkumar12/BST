public class BST {
    static class Node {
        int data;
        Node left, right;
    }
      

public static Node insert(Node root, int val) {
    if (root == null) {
        Node newNode = new Node();
        newNode.data = val;
        return newNode;
    }
    if (val < root.data) {
        root.left = insert(root.left, val);
    } else {
        root.right = insert(root.right, val);
    }
    return root;
}

// sesrch in BST
    public static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    // delete a naode in bst
   
    public static Node delete(Node root, int val) {
        if (root.data < val) {
            root.right = delete(root.right, val);
        } else if (root.data > val) {
            root.left = delete(root.left, val);
        } else {
            // case 1
            if (root.left == null && root.right == null) {
                return null;
            }
            // case 2
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // case 3
            Node IS = inorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }
    public static Node inorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // print in range

    public class printInRange {
        public static void PrintInRange(Node root, int k1, int k2) {
            if (root == null) {
                return;
            }
            if (root.data >= k1 && root.data <= k2) {
                PrintInRange(root.left, k1, k2);
                System.out.print(root.data + " ");
                PrintInRange(root.right, k1, k2);
            } else if (root.data < k1) {
                PrintInRange(root.right, k1, k2);
            } else {
                PrintInRange(root.left, k1, k2);
            }
        }

    }
//    root to leaf path


public static void rootToLeafPath(Node root, String path) {
    if (root == null) {
        return;
    }
    if (root.left == null && root.right == null) {
        System.out.println(path + root.data);
        return;
    }
    rootToLeafPath(root.left, path + root.data + "->");
    rootToLeafPath(root.right, path + root.data + "->");
}
 
// postorder traversal



     

public static void inorder(Node root) {
    if (root == null) {
        return;
    }
    inorder(root.left);
    System.out.print(root.data + " ");
    inorder(root.right);
}
public static void main(String[] args) {
    int values[] = {5, 1, 3, 4, 2, 7};
    Node root = null;
    for (int i = 0; i < values.length; i++) {
        root = insert(root, values[i]);
    }
    inorder(root);
    System.out.println();
    System.out.println(search(root, 7));
    System.out.println(search(root, 6));
    root = delete(root, 3);
    inorder(root);
    System.out.println();
    printInRange.PrintInRange(root, 2, 5);
    System.out.println();
    rootToLeafPath(root, "");
    System.out.println();
}
}

    