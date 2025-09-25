import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Practice {
    /**
     * Returns the sum of the odd numbers in the array.
     * 
     * Returns 0 if the array is null or has no odd numbers.
     * 
     * @param nums an array of numbers
     * @return the sum of the odd numbers in the array
     */
    public static int oddSum(int[] nums) {
        int sum = 0;
        if(nums == null){
            return 0;
        }
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] % 2 != 0) {
                sum += nums[i];
            }
        }
        return sum;
    }

    /**
     * Returns the shortest word in the Set.
     * 
     * If multiple words are tied for shortest, returns the one that is smallest
     * lexicographically.
     * 
     * @param words a set of words
     * @return the shortest word in the set with a lexicographic tiebreaker
     * @throws IllegalArgumentException if words is empty
     * @throws NullPointerException if words is null
     */
    public static String shortestWord(Set<String> words) {
        if(words.isEmpty()){
            throw new IllegalArgumentException();
        }
        // unsure how to do this without a long word at the start
        String shortWord = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        for (String string : words) {
            if(string == null){
                throw new NullPointerException();
            }
            if(string.length() < shortWord.length()){
                shortWord = string;
            }
            else if(string.length() == shortWord.length()) {
                for (int i = 0; i < string.length(); i++) {
                    if(string.charAt(i) != shortWord.charAt(i)){
                        if((int) string.charAt(i) < (int) shortWord.charAt(i)){
                            shortWord = string;
                        }
                        break;
                    }
                    continue;
                }
            }
        }
        return shortWord;
    }

    /**
     * Returns a set of all the names of people that are 18 years of age or older.
     * 
     * The input maps name to age in years.
     * 
     * @param ages mapping of name to age
     * @return the set of all names of people >= 18 years old
     * @throws NullPointerException if ages is null
     */
    public static Set<String> adults(Map<String, Integer> ages) {
        if(ages.isEmpty()) {
            throw new NullPointerException();
        }
        
        return null;
    }

    /**
     * Returns the biggest number in a linked list.
     * 
     * @param head the head of the linked list
     * @return the biggest number in the list
     * @throws IllegalArgumentException if head is null
     */
    public static int biggestNumber(ListNode<Integer> head) {
        if(head == null || head.data == null){
            throw new IllegalArgumentException();
        }
        int largest = head.data;
        int prevLarge = Integer.MIN_VALUE;
        if(head.next != null){
            prevLarge = biggestNumber(head.next);
        }
        if(largest < prevLarge){
            largest = prevLarge;
        }
        return largest;
    }

    /**
     * Returns a frequency map counting how frequently items appear in a linked list.
     * 
     * Example:
     *   Input: a -> x -> a -> a -> x -> y
     *   Output: {a:3, x:2, y: 1}
     * 
     * Returns an empty map if head is null
     * 
     * @param <T> the type of data held by the list
     * @param head the head of the list
     * @return a frequency map of values in the list
     */
    public static <T> Map<T, Integer> frequencies(ListNode<T> head) {
        Map<T, Integer> frequency = new HashMap<>();
        frequenciesHelper(head, frequency);
        return frequency;
    }
    public static <T> void frequenciesHelper(ListNode<T> head, Map<T, Integer> frequency) {
        if(head == null) return;
        if(!frequency.containsKey(head.data)) {
            frequency.put(head.data, 1);
        }
        else{
            frequency.put(head.data, frequency.get(head.data) + 1);
        }
        frequenciesHelper(head.next, frequency);
    }


    /**
     * Returns the number of levels in the tree.
     * 
     * An empty tree has 0 levels, a tree with only a root has 1 level.
     * 
     * @param root the root of the tree
     * @return the number of levels in the tree
     */
    public static int levelCount(BinaryTreeNode<?> root) {
        return 0;
    }


    /**
     * Returns the sum at a specified level in a binary tree.
     * 
     * For example, if the given level was 3:
     *       5
     *     /   \
     *    8     4
     *   / \   / 
     *  7  9  2
     *    /
     *   1
     * 
     * Nodes at level 3: 7, 9, and 2
     * Sum of nodes at level 3: 18 
     * 
     * The root is considered to be at level 1.
     * 
     * Returns 0 if the tree is empty or if the level is not present in the tree.
     * 
     * @param root the root of the binary tree
     * @param level the level to sum
     * @return the sum of the nodes at the given level
     */
    public static int sumAtLevel(BinaryTreeNode<Integer> root, int level) {
        return 0;
    }


    /**
     * Returns true if the sum of the values in a given tree is equal to the sum
     * of the values in the given list. 
     * 
     * An empty tree or list is considered to have a sum of 0.
     * 
     * @param root The root of the binary tree
     * @param head The head of the linked list
     * @return true if the sums are equal, false otherwise
     */
    public static boolean sumMatch(BinaryTreeNode<Integer> root, ListNode<Integer> head) {
        return false;
    }

    /**
     * Returns the sum of all the vertices in a graph that are reachable from a given
     * starting vertex.
     * 
     * Returns 0 if the starting vertex is null.
     * 
     * @param start the starting vertex
     * @return the sum of all the vertices
     */
    public static int graphSum(Vertex<Integer> start) {
        Set<Vertex<Integer>> used = new HashSet<>();
        if(start == null) return 0;
        int sum = start.data;
        used.add(start);
        // maybe error if .neighbors is empty
        sum = graphSumHelper(start.neighbors, sum, used);
        return sum;
    }
    public static int graphSumHelper(List<Vertex<Integer>> nums, int sum, Set<Vertex<Integer>> used) {
        for (Vertex<Integer> num : nums) {
            if(!used.contains(num)){
                sum += num.data;
                used.add(num);
                // resets sum
                // could condense but -_-
                sum += graphSumHelper(num.neighbors, 0, used);
            }
        }
        return sum;
    }

    /**
     * Returns the count of vertices in a graph that have an outdegree of 0.
     * 
     * Returns 0 if the starting vertex is null.
     * 
     * @param start the entrypoint to the graph
     * @return the count of vertices with outdegree 0
     */
    public static int sinkCount(Vertex<Integer> start) {
        if(start == null) return 0;
        Set<Vertex<Integer>> used = new HashSet<>();
        used.add(start);
        int total = sinkCountHelper(start.neighbors, used);
        return total;
    }
    public static int sinkCountHelper(List<Vertex<Integer>> nums, Set<Vertex<Integer>> used) {
        int total = 0;
        // Have to use is empty
        // doesn't recognize == null (IDK why)
        if(nums.isEmpty()){
            total = 1;
        }
        for (Vertex<Integer> vertex : nums) {
            if(!used.contains(vertex)){
                used.add(vertex);
                total += sinkCountHelper(vertex.neighbors, used);
            }
        }
        return total;
    }
}