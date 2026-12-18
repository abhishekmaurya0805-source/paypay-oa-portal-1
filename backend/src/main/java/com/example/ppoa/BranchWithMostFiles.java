package com.example.ppoa;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/** PP-165: version control logs ("switch <branch>", "push <file>"): which branch holds the most unique files. */
public final class BranchWithMostFiles {
    private BranchWithMostFiles() {}

    /**
     * One pass over the logs, keeping a Set of file names per branch (a Set ignores repeated pushes).
     * LinkedHashMap keeps branches in creation order, so on a tie the branch created first wins. O(n) time and space.
     */
    public static String solve(String[] logs) {
        Map<String, Set<String>> filesByBranch = new LinkedHashMap<>();
        String current = null;
        for (String log : logs) {
            if (log.startsWith("switch ")) {
                current = log.substring("switch ".length()).trim();
                filesByBranch.putIfAbsent(current, new HashSet<>()); // creates the branch if needed
            } else if (log.startsWith("push ") && current != null) {
                filesByBranch.get(current).add(log.substring("push ".length()).trim());
            }
        }
        String best = null;
        int bestCount = -1;
        for (Map.Entry<String, Set<String>> entry : filesByBranch.entrySet()) {
            if (entry.getValue().size() > bestCount) { // strict ">" keeps the earlier branch on a tie
                bestCount = entry.getValue().size();
                best = entry.getKey();
            }
        }
        return best;
    }
}
