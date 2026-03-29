import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;

    TrieNode() {
        isEnd = false;
    }
}

public class TriePhoneSearch {

    TrieNode root = new TrieNode();

    // Insert word into Trie
    public void insert(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEnd = true;
    }

    // Get node of prefix
    private TrieNode getPrefixNode(String prefix) {
        TrieNode current = root;

        for (char ch : prefix.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                return null;
            }

            current = current.children[index];
        }

        return current;
    }

    // DFS to collect suggestions
    private void dfs(TrieNode node, String word, List<String> result) {
        if (node.isEnd) {
            result.add(word);
        }

        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                char ch = (char) (i + 'a');
                dfs(node.children[i], word + ch, result);
            }
        }
    }

    // Auto-complete function
    public List<String> getSuggestions(String prefix) {
        List<String> result = new ArrayList<>();

        TrieNode prefixNode = getPrefixNode(prefix);

        if (prefixNode == null) {
            return result; // no suggestions
        }

        dfs(prefixNode, prefix, result);
        return result;
    }

    // Main method
    public static void main(String[] args) {

        TriePhoneSearch trie = new TriePhoneSearch();

        // Insert dictionary words
        trie.insert("hello");
        trie.insert("help");
        trie.insert("helmet");
        trie.insert("hi");
        trie.insert("how");

        // User types prefix
        String prefix = "he";

        List<String> suggestions = trie.getSuggestions(prefix);

        System.out.println("Suggestions for \"" + prefix + "\":");
        for (String word : suggestions) {
            System.out.println(word);
        }
    }
}