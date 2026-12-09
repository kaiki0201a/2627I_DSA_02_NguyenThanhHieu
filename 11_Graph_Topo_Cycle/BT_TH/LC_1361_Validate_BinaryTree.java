package BT_TH;

/*
Kiem tra:
1. Moi con co dung 1 cha
2. Do thi lien thong, chi mot dinh khong co cha
3. Do thi khong co chu trinh, khong con nao tro ve cha.
 */

import java.util.Arrays;

public class LC_1361_Validate_BinaryTree {
    public boolean root(int n, int[] parent, int v){
        if (n == -1 || v == -1) return false;

        while (v != -1){
            if (v == n) return false;
            v = parent[v];
        }
        return true;
    }
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        for (int i = 0; i < n; i++){
            if (leftChild[i] != -1){
                if (parent[leftChild[i]] != -1 ||  !root(leftChild[i], parent, i)){
                    return false;
                }

                parent[leftChild[i]] = i;
            }

            if (rightChild[i] != -1){
                if (parent[rightChild[i]] != -1 || !root(rightChild[i], parent, i)){
                    return false;
                }
                parent[rightChild[i]] = i;
            }

        }
        int count = 0;
        for (int i : parent){
            if (i != -1)
                continue;
            if (count == 0){
                count += 1;
            } else{
                return false;
            }
        }

        return (count == 1) ? true : false;
    }
}
