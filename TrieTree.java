import java.util.HashMap;
import java.util.Map;

// Kelas untuk struktur Node pada Tree
class TrieNode {
    HashMap<Character, TrieNode> children;
    boolean isEndOfWord;

    public TrieNode() {
        children = new HashMap<>();
        isEndOfWord = false;
    }
}

// Kelas utama algoritma Trie
public class TrieTree {
    private TrieNode root;

    public TrieTree() {
        root = new TrieNode();
    }

    // Memasukkan resep
    public void insert(String word) {
        TrieNode node = root;
        // Mengubah huruf menjadi lowercase agar pencarian tidak sensitif huruf besar/kecil
        word = word.toLowerCase(); 
        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.isEndOfWord = true;
    }

    // Fungsi rekursif untuk mengambil semua kata dan memasukkannya ke MyLinearList
    private void findWords(TrieNode node, String currentWord, MyLinearList<String> result) {
        if (node.isEndOfWord) {
            // Menggunakan method pushQ dari MyLinearList
            result.pushQ(currentWord); 
        }
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            findWords(entry.getValue(), currentWord + entry.getKey(), result);
        }
    }

    // Mencari rekomendasi dan mengembalikan tipe MyLinearList
    public MyLinearList<String> searchPrefix(String prefix) {
        TrieNode node = root;
        // Inisialisasi MyLinearList
        MyLinearList<String> result = new MyLinearList<>(); 
        prefix = prefix.toLowerCase();
        
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return result; // Kembalikan list kosong jika tidak ada
            }
            node = node.children.get(c);
        }
        
        findWords(node, prefix, result);
        return result;
    }
}