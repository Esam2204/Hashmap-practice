import java.util.*;

public class Second_part {

    public static void main(String[] args) {

        //task 12
        // Word Frequency Counter

        String text = "Java is fun and Java is powerful and fun";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word frequency: " + wordCount);


        //task 13
        // Character Frequency (letters only)

        String str = "Mississippi";
        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char c : str.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        System.out.println("Character frequency: " + charCount);

        char maxChar = ' ';
        int maxFreq = 0;

        for (HashMap.Entry<Character, Integer> entry : charCount.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        System.out.println("Most frequent char: " + maxChar);


        //task 14
        // Group Words by Length

        String[] arr = {"hi","book","java","sun","loop","map"};
        HashMap<Integer, ArrayList<String>> lengthMap = new HashMap<>();

        for (String w : arr) {
            lengthMap.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }

        System.out.println("Grouped by length: " + lengthMap);


        //task 15
        // First Non-Repeating Character

        String s = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char result = 0;

        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) {
                result = c;
                break;
            }
        }

        if (result != 0) {
            System.out.println("First non-repeating char: " + result);
        } else {
            System.out.println("None");
        }


        //task 16
        // Two-Sum (Index Map)

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (indexMap.containsKey(complement)) {
                System.out.println("Two sum indices: " + indexMap.get(complement) + ", " + i);
                break;
            }

            indexMap.put(nums[i], i);
        }


        //task 17
        // Detect Duplicates with Map

        String[] fruits = {"apple","banana","apple","orange","banana","kiwi"};
        HashMap<String, Integer> fruitMap = new HashMap<>();

        for (String f : fruits) {
            fruitMap.put(f, fruitMap.getOrDefault(f, 0) + 1);
        }

        System.out.println("Unique items:");
        for (HashMap.Entry<String, Integer> entry : fruitMap.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }

        System.out.println("Duplicated items:");
        for (HashMap.Entry<String, Integer> entry : fruitMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }


        //task 18
        // Equals & Order-Insensitivity

        HashMap<String,Integer> map1 = new HashMap<>();
        map1.put("A",1);
        map1.put("B",2);

        HashMap<String,Integer> map2 = new HashMap<>();
        map2.put("B",2);
        map2.put("A",1);

        System.out.println("Maps equal: " + map1.equals(map2));
        System.out.println("HashCodes: " + map1.hashCode() + " , " + map2.hashCode());


        //task 19
        // Remove Entries Conditionally

        HashMap<String,Integer> students = new HashMap<>();
        students.put("Aida", 55);
        students.put("Azat", 90);
        students.put("Dana", 40);

        Iterator<HashMap.Entry<String,Integer>> iterator = students.entrySet().iterator();

        while (iterator.hasNext()) {
            HashMap.Entry<String,Integer> entry = iterator.next();
            if (entry.getValue() < 60) {
                iterator.remove();
            }
        }

        System.out.println("After removing <60: " + students);


        //task 20
        // Merge scores

        HashMap<String,Integer> scores1 = new HashMap<>();
        scores1.put("Aida",40);
        scores1.put("Azat",35);
        scores1.put("Dana",50);

        HashMap<String,Integer> scores2 = new HashMap<>();
        scores2.put("Azat",10);
        scores2.put("Dana",5);
        scores2.put("Mira",45);

        for (HashMap.Entry<String,Integer> entry : scores2.entrySet()) {
            scores1.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }

        System.out.println("Merged scores: " + scores1);


        //task 21
        // Invert a Map (Handling Collisions)

        HashMap<String,Integer> studentScore = new HashMap<>();
        studentScore.put("Aida",90);
        studentScore.put("Azat",85);
        studentScore.put("Dana",90);

        HashMap<Integer, ArrayList<String>> inverted = new HashMap<>();

        for (HashMap.Entry<String,Integer> entry : studentScore.entrySet()) {
            inverted
                    .computeIfAbsent(entry.getValue(), k -> new ArrayList<>())
                    .add(entry.getKey());
        }

        System.out.println("Inverted map: " + inverted);


        //task 22
        // Top-2 Frequent Words

        ArrayList<HashMap.Entry<String,Integer>> list =
                new ArrayList<>(wordCount.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Top 2 frequent words:");
        for (int i = 0; i < 2 && i < list.size(); i++) {
            System.out.println(list.get(i).getKey() + " -> " + list.get(i).getValue());
        }
    }
}
