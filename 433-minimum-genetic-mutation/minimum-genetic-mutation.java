import java.util.*;

class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {

        Set<String> bankSet = new HashSet<>();

        for (String b : bank) {
            bankSet.add(b);
        }

        if (startGene.equals(endGene)) {
            return 0;
        }

        if (!bankSet.contains(endGene)) {
            return -1;
        }

        char[] geneChars = {'A', 'C', 'G', 'T'};

        Queue<String> queue = new LinkedList<>();

        queue.offer(startGene);
        bankSet.remove(startGene);

        int level = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String curr = queue.poll();

                if (curr.equals(endGene)) {
                    return level;
                }

                char[] currList = curr.toCharArray();

                for (int pos = 0; pos < 8; pos++) {

                    char original = currList[pos];

                    for (char c : geneChars) {

                        if (c == original) {
                            continue;
                        }

                        currList[pos] = c;

                        String newGene = new String(currList);

                        if (bankSet.contains(newGene)) {
                            queue.offer(newGene);
                            bankSet.remove(newGene);
                        }
                    }

                    currList[pos] = original;
                }
            }

            level++;
        }

        return -1;
    }
}