package BT_TH;
import java.util.ArrayList;
import java.util.List;

public class LC_77_Combinations {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        return combini(res, new ArrayList<>(), n, k, 0);
    }

    public List<List<Integer>> combini(List<List<Integer>> res, List<Integer> subRes, int n, int k, int length){
        for (int i = length; i < n+1; i++){
            subRes.add(i);

            if (subRes.size() == k){
                res.add(new ArrayList<>(subRes));
            } else {
                combini(res, subRes, n, k, i + 1);
            }

            subRes.remove(subRes.size() - 1);
        }

        return res;
    }
}
