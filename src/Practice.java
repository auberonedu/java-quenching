import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IllegalFormatCodePointException;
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
        int sum =0;
        if (nums ==null){
            return 0;
        }
            for(int i=0; i<nums.length; i++){
                if (nums[i] % 2 !=0){
                    sum+= nums[i];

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
        String shortest =null;
        int minLength = Integer.MAX_VALUE;
        if (words ==null){
            throw new NullPointerException(); 
       }
        if(words.isEmpty()){
            throw new IllegalArgumentException();
       }
        for(String word:words){
            if(word.length()<minLength){
                minLength=word.length();
                shortest=word;
            }else if(word.length()== minLength){
                //"apple".compareTo("banana") returns negative, because "apple" comes before "banana"
                //"cat".compareTo("bat")   returns positive, because "cat" comes after "bat"
                //"dog".compareTo("dog") returns 0, they are equal
                if(word.compareTo(shortest)<0){   
                    shortest=word;
                }
            }
       }    
        
        return shortest;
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
        int age=0;
        if(ages ==null){
            throw new NullPointerException();
        }
        Set<String> adultNames= new HashSet<>();
        for(String name:ages.keySet()){
            age=ages.get(name);
            if(age>=18){
                adultNames.add(name);
            }

        }
        

        return adultNames;
    }

    /**
     * Returns the biggest number in a linked list.
     * 
     * @param head the head of the linked list
     * @return the biggest number in the list
     * @throws IllegalArgumentException if head is null
     */
    public static int biggestNumber(ListNode<Integer> head) {
        if(head ==null){
            throw new IllegalArgumentException();
        }
        ListNode<Integer> current=head;
        int max = Integer.MIN_VALUE;
        while(current!=null){
            if(current.data>max){
                max=current.data;
                current=current.next;
            }
        }
        

        return max;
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
        Map<T, Integer>freqMap= new HashMap<>();
        if(head==null){
            return freqMap;

        }
        ListNode<T> current=head;
        while(current!=null){
            if(freqMap.containsKey(current.data)){
                //add 1 if we have seen it before
                freqMap.put(current.data, freqMap.get(current.data)+1);
            }else{
                //first time seeing it, add with count of 1
                freqMap.put(current.data, 1);
            }
            current=current.next;
        }
        
        return freqMap;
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
        int levels =0;
        if(root ==null){
            return 0;
        }
        if(root.left ==null && root.right==null){
            return 1;
        }
        if(root.left !=null){
            levels=Math.max(levelCount(root.left), levels);
        }
        if(root.right !=null){
            levels=Math.max(levelCount(root.right), levels);
        }    
        return levels+1;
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
        if(root==null || level<1){
            return 0;
        }
        if(level==1){
            return root.data;
        }
        
        return sumAtLevel(root.left,level-1) + sumAtLevel(root.right, level-1);
        
        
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
        int treeSum=treeSum(root);
        int listSum=listSum(head);
        return treeSum==listSum;
    }
    //helper methods add all value in the tree
    public static int treeSum(BinaryTreeNode<Integer> root){
        if(root==null){
            return 0;
        }
        return root.data + treeSum(root.left) + treeSum(root.right);
    }
    //helper method to add all values in the list
    public static int listSum(ListNode<Integer> head){
        int sum=0;
        ListNode<Integer> current=head;
        while(current!=null){
            sum+=current.data;
            current=current.next;
        }
        return sum;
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
        if(start == null){
            return 0;
        }
        Set<Vertex<Integer>> visited = new HashSet<>();
        return graphSumHelper(start, visited);
    }
    //helper method to do depth first search
    public static int graphSumHelper(Vertex<Integer> vertex, Set<Vertex<Integer>> visited){
        if(visited.contains(vertex)){
            return 0;
        }
        visited.add(vertex);
        //add current vertex data to sum of neighbors
        int sum = vertex.data;
        for(Vertex<Integer> neighbor: vertex.neighbors){
            sum += graphSumHelper(neighbor, visited);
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
        if(start==null){
            return 0;
        }
        Set<Vertex<Integer>> visited = new HashSet<>();
        return sinkCountHelper(start, visited);
    }
    //helper method to do depth first search
    public static int sinkCountHelper(Vertex<Integer> vertex, Set<Vertex<Integer>> visited){
        if(visited.contains(vertex)){
            return 0; 
        }  
        visited.add(vertex);
        int count =0;
        if(vertex.neighbors.isEmpty()){
            count=1;
        }
        for(Vertex<Integer> neighbor: vertex.neighbors){
            count += sinkCountHelper(neighbor, visited);
        }
        return count;
    }
}