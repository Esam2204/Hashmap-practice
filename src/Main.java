import java.util.HashMap;
public class Main{
    public static void main(String[] args) {

        //task 1-5
HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida",85);
        students.put("Azat",92);
        students.put("Dana",77);
        System.out.println(students.size());
        System.out.println(students);
//
        Integer aidaScore = students.get("Aida");
        if (aidaScore != null) {
            System.out.println("Aida's score: " + aidaScore);
        } else {
            System.out.println("Aida not found.");
        }

        //
        Integer miraScore = students.get("Mira");
        if (students.containsKey("Mira")) {
            System.out.println("Mira's score: " + miraScore);
        } else {
            System.out.println("Mira not found in the map.");
        }
//
        Integer oldValue = students.put("Dana", 80);
        System.out.println("Old value for Dana: " + oldValue);
        System.out.println("Updated map: " + students);
//
        Integer removedAzat = students.remove("Azat");
        if (removedAzat != null) {
            System.out.println("Azat removed successfully.");
        } else {
            System.out.println("Azat was not found.");
        }
//
        Integer removedNon = students.remove("NonExisting");
        if (removedNon != null) {
            System.out.println("NonExisting removed.");
        } else {
            System.out.println("NonExisting was not found.");
        }
//
        System.out.println("Map after removals: " + students);
        System.out.println("Is empty before clear(): " + students.isEmpty());
        students.clear();
        System.out.println("Is empty after clear(): " + students.isEmpty());


        System.out.println("Задание с 6 по 11");
        //task 6-
        //reuploading students
        students.put("Aida",85);
        students.put("Azat",92);
        students.put("Dana",80);

        System.out.println("Map after reinserting: " + students);
        getScore(students, "Mira");
        getScore(students, "Aida");
//
        //
        students.putIfAbsent("Aida", 90);  // НЕ изменится
        students.putIfAbsent("Mira", 88);  // добавится
        System.out.println("After putIfAbsent: " + students);

//
        boolean replaced = students.replace("Aida", 85, 86);
        System.out.println("Conditional replace success: " + replaced);
        System.out.println("After conditional replace: " + students);

        Integer oldValue8 = students.replace("Aida", 91);
        System.out.println("Unconditional replace old value: " + oldValue8);
        System.out.println("After unconditional replace: " + students);

        Integer missingReplace = students.replace("NonExisting", 100);
        System.out.println("Replacing missing key returned: " + missingReplace);

        //
        System.out.println("All keys:");
        for (String key : students.keySet()) {
            System.out.println(key);
        }

        System.out.println("All values:");
        for (Integer value : students.values()) {
            System.out.println(value);
        }

        System.out.println("All entries:");
        for (HashMap.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        //
        int count = 0;
        for (Integer score : students.values()) {
            if (score >= 80) {
                count++;
            }
        }
        System.out.println("Number of students with score >= 80: " + count);

        //
        int maxScore = Integer.MIN_VALUE;
        for (Integer score : students.values()) {
            if (score > maxScore) {
                maxScore = score;
            }
        }

        System.out.print("Student(s) with max score (" + maxScore + "): ");
        for (HashMap.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() == maxScore) {
                System.out.print(entry.getKey() + " ");
            }
        }
        System.out.println();
    }

    public static void getScore(HashMap<String, Integer> map, String name){
        int score = map.getOrDefault(name, -1);
        if (score == -1) {
            System.out.println(name + " → Not found");
        } else {
            System.out.println(name + " → Score: " + score);
        }
    }
}