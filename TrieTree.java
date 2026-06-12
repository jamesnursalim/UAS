class TrieNode {
    TrieNode[] children; 
    boolean isEndOfWord;
    Resep dataResep;     

    public TrieNode() {
        children = new TrieNode[26]; 
        isEndOfWord = false;
        dataResep = null;
    }
}

public class TrieTree {
    private TrieNode root;

    public TrieTree() {
        root = new TrieNode();
    }

    public void insert(Resep resep) {
        TrieNode node = root;
        String word = resep.getNamaMenu().toLowerCase(); 
        
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c < 'a' || c > 'z') continue; 
            
            int index = c - 'a'; 
            
            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isEndOfWord = true;
        node.dataResep = resep; 
    }

    private void findWords(TrieNode node, MyLinearList<Resep> result) {
        if (node == null) return;

        if (node.isEndOfWord && node.dataResep != null) {
            result.pushQ(node.dataResep); 
        }
        
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                findWords(node.children[i], result);
            }
        }
    }

    public MyLinearList<Resep> searchPrefix(String prefix) {
        TrieNode node = root;
        MyLinearList<Resep> result = new MyLinearList<>(); 
        prefix = prefix.toLowerCase();
        
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if (c < 'a' || c > 'z') continue;
            
            int index = c - 'a';
            if (node.children[index] == null) {
                return result; 
            }
            node = node.children[index];
        }
        
        findWords(node, result);
        return result;
    }

    public void cetakStrukturTrie() {
        System.out.println("[ROOT]");
        printTrieStruktur(root, "", 0);
    }

    private void printTrieStruktur(TrieNode node, String indent, int levelLimit) {
        if (node == null || levelLimit > 3) return; 
        
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                char huruf = (char) ('a' + i);
                System.out.print(indent + "└── [" + huruf + "]");
                if (node.children[i].isEndOfWord) {
                    System.out.print(" -> (Resep Terkunci: " + node.children[i].dataResep.getNamaMenu() + ")");
                }
                System.out.println();
                printTrieStruktur(node.children[i], indent + "    ", levelLimit + 1);
            }
        }
    }
}