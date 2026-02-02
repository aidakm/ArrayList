import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 20 PRACTICE TASKS ===");
        System.out.println();

        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
        task15();
        task16();
        task17();
        task18();
        task19();
        task20();
    }

    // 1. Merge Unique Elements
    public static void task1() {
        System.out.println("1. Merge Unique Elements (Books):");

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Book A");
        books1.add("Book B");
        books1.add("Book C");

        ArrayList<String> books2 = new ArrayList<>();
        books2.add("Book C");
        books2.add("Book D");
        books2.add("Book E");

        ArrayList<String> allBooks = new ArrayList<>();
        allBooks.addAll(books1);
        allBooks.addAll(books2);

        HashSet<String> uniqueSet = new HashSet<>(allBooks);
        ArrayList<String> result = new ArrayList<>(uniqueSet);

        System.out.println("Result: " + result);
        System.out.println();
    }

    // 2. Find Maximum Element
    public static void task2() {
        System.out.println("2. Find Longest Movie Title:");

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Inception");
        movies.add("Titanic");
        movies.add("The Shawshank Redemption");
        movies.add("Avatar");

        String longest = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        System.out.println("Longest movie: " + longest);
        System.out.println();
    }

    // 3. Count Occurrences
    public static void task3() {
        System.out.println("3. Count 'Pizza' Occurrences:");

        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Burger");
        foods.add("Pizza");
        foods.add("Salad");
        foods.add("Pizza");
        foods.add("Pasta");

        int count = 0;
        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }

        System.out.println("Pizza appears " + count + " times");
        System.out.println();
    }

    // 4. Remove All Matching Elements
    public static void task4() {
        System.out.println("4. Remove All 'Banana':");

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Mango");

        // Remove all Bananas
        ArrayList<String> toRemove = new ArrayList<>();
        for (String fruit : fruits) {
            if (fruit.equals("Banana")) {
                toRemove.add(fruit);
            }
        }
        fruits.removeAll(toRemove);

        System.out.println("After removing Banana: " + fruits);
        System.out.println();
    }

    // 5. Replace All Elements
    public static void task5() {
        System.out.println("5. Replace All Colors with 'Black':");

        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");

        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }

        System.out.println("All colors are now: " + colors);
        System.out.println();
    }

    // 6. Check Sublist Presence
    public static void task6() {
        System.out.println("6. Check if Sports Contains ('Football', 'Tennis'):");
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Football");
        sports.add("Basketball");
        sports.add("Tennis");
        sports.add("Swimming");

        boolean hasFootball = sports.contains("Football");
        boolean hasTennis = sports.contains("Tennis");

        System.out.println("Contains both? " + (hasFootball && hasTennis));
        System.out.println();
    }

    // 7. Find Index of Element
    public static void task7() {
        System.out.println("7. Find First and Last Index of 'Rose':");

        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Tulip");
        flowers.add("Rose");
        flowers.add("Lily");
        flowers.add("Rose");
        flowers.add("Daisy");

        int firstIndex = flowers.indexOf("Rose");
        int lastIndex = flowers.lastIndexOf("Rose");

        System.out.println("First Rose at index: " + firstIndex);
        System.out.println("Last Rose at index: " + lastIndex);
        System.out.println();
    }

    // 8. Remove Duplicates
    public static void task8() {
        System.out.println("8. Remove Duplicate Animals:");

        ArrayList<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Elephant");
        animals.add("Dog");
        animals.add("Cat");

        ArrayList<String> uniqueAnimals = new ArrayList<>();
        for (String animal : animals) {
            if (!uniqueAnimals.contains(animal)) {
                uniqueAnimals.add(animal);
            }
        }

        System.out.println("Without duplicates: " + uniqueAnimals);
        System.out.println();
    }

    // 9. Convert ArrayList to Array
    public static void task9() {
        System.out.println("9. Convert ArrayList of Cities to Array:");

        ArrayList<String> cities = new ArrayList<>();
        cities.add("Bishkek");
        cities.add("Almaty");
        cities.add("Tashkent");
        cities.add("Astana");

        String[] cityArray = new String[cities.size()];
        for (int i = 0; i < cities.size(); i++) {
            cityArray[i] = cities.get(i);
        }

        System.out.print("Array: [");
        for (int i = 0; i < cityArray.length; i++) {
            System.out.print(cityArray[i]);
            if (i < cityArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println();
    }

    // 10. Convert Array to ArrayList
    public static void task10() {
        System.out.println("10. Convert Array to ArrayList:");

        int[] numbersArray = {10, 20, 30, 40, 50};
        ArrayList<Integer> numbersList = new ArrayList<>();

        for (int num : numbersArray) {
            numbersList.add(num);
        }

        System.out.println("ArrayList: " + numbersList);
        System.out.println();
    }

    // 11. Find Common Elements
    public static void task11() {
        System.out.println("11. Find Common Countries:");

        ArrayList<String> countries1 = new ArrayList<>();
        countries1.add("Kyrgyzstan");
        countries1.add("Kazakhstan");
        countries1.add("Uzbekistan");
        countries1.add("Russia");

        ArrayList<String> countries2 = new ArrayList<>();
        countries2.add("Kazakhstan");
        countries2.add("Russia");
        countries2.add("China");
        countries2.add("USA");

        ArrayList<String> common = new ArrayList<>();
        for (String country : countries1) {
            if (countries2.contains(country)) {
                common.add(country);
            }
        }

        System.out.println("Common countries: " + common);
        System.out.println();
    }

    // 12. Remove Even-Length Strings
    public static void task12() {
        System.out.println("12. Remove Even-Length Names:");
        ArrayList<String> names = new ArrayList<>();
        names.add("Ali");
        names.add("Aidana");
        names.add("Bek");
        names.add("Chyngyz");
        names.add("Diana");
        names.add("Erlan");

        ArrayList<String> oddLengthNames = new ArrayList<>();
        for (String name : names) {
            if (name.length() % 2 != 0) {
                oddLengthNames.add(name);
            }
        }

        System.out.println("After removing even-length names: " + oddLengthNames);
        System.out.println();
    }

    // 13. Find Smallest Element
    public static void task13() {
        System.out.println("13. Find Shortest Song:");

        ArrayList<String> songs = new ArrayList<>();
        songs.add("Bohemian Rhapsody");
        songs.add("Hello");
        songs.add("Yesterday");
        songs.add("Let it be");

        String shortest = songs.get(0);
        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }

        System.out.println("Shortest song: " + shortest);
        System.out.println();
    }

    // 14. Replace All Vowels
    public static void task14() {
        System.out.println("14. Replace All Vowels with 'aeiou':");

        ArrayList<String> words = new ArrayList<>();
        words.add("apple");
        words.add("banana");
        words.add("cherry");
        words.add("orange");

        ArrayList<String> result = new ArrayList<>();
        for (String word : words) {
            String newWord = "";
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'||ch=='u'||
                        ch == 'A'||ch == 'E'||ch=='I'||ch=='O'||ch=='U') {
                    newWord += "aeiou";
                } else {
                    newWord += ch;
                }
            }
            result.add(newWord);
        }

        System.out.println("After vowel replacement: " + result);
        System.out.println();
    }

    // 15. Partition ArrayList
    public static void task15() {
        System.out.println("15. Split Numbers into Even and Odd:");

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int num : numbers) {
            if (num % 2 == 0) {
                even.add(num);
            } else {
                odd.add(num);
            }
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
        System.out.println();
    }

    // 16. Rotate Elements
    public static void task16() {
        System.out.println("16. Rotate Days by 2 Positions:");

        ArrayList<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // Manual rotation
        for (int i = 0; i < 2; i++) {
            String last = days.remove(days.size() - 1);
            days.add(0, last);
        }

        System.out.println("After rotation: " + days);
        System.out.println();
    }

    // 17. Remove Null Values
    public static void task17() {
        System.out.println("17. Remove Null Values from Student Names:");

        ArrayList<String> students = new ArrayList<>();
        students.add("Aijan");
        students.add(null);
        students.add("Baktygul");
        students.add(null);
        students.add("Cholpon");
        students.add("Dastan");
        students.add(null);

        ArrayList<String> withoutNulls = new ArrayList<>();
        for (String student : students) {
            if (student != null) {
                withoutNulls.add(student);
            }
        }

        System.out.println("Without nulls: " + withoutNulls);
        System.out.println();
    }

    // 18. Find Second Largest Element
    public static void task18() {
        System.out.println("18. Find Second Longest Movie Title:");

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Inception");
        movies.add("Titanic");
        movies.add("The Shawshank Redemption");
        movies.add("Avatar");
        movies.add("Interstellar");

        // Find longest
        String longest = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        // Remove longest and find next longest
        ArrayList<String> moviesCopy = new ArrayList<>(movies);
        moviesCopy.remove(longest);

        String secondLongest = moviesCopy.get(0);
        for (String movie : moviesCopy) {
            if (movie.length() > secondLongest.length()) {
                secondLongest = movie;
            }
        }

        System.out.println("Second longest movie: " + secondLongest);
        System.out.println();
    }

    // 19. Replace Elements with Lengths
    public static void task19() {
        System.out.println("19. Replace Fruits with Their Lengths:");

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");

        ArrayList<Integer> lengths = new ArrayList<>();
        for (String fruit : fruits) {
            lengths.add(fruit.length());
        }

        System.out.println("Lengths: " + lengths);
        System.out.println();
    }

    // 20. Create Nested ArrayList
    public static void task20() {
        System.out.println("20. Nested ArrayList (Departments with Employees):");

        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        // IT Department
        ArrayList<String> itDept = new ArrayList<>();
        itDept.add("Ali");
        itDept.add("Aijan");
        itDept.add("Bek");

        // HR Department
        ArrayList<String> hrDept = new ArrayList<>();
        hrDept.add("Chynara");
        hrDept.add("Diana");

        // Sales Department
        ArrayList<String> salesDept = new ArrayList<>();
        salesDept.add("Erlan");
        salesDept.add("Fatima");
        salesDept.add("Gulmira");

        departments.add(itDept);
        departments.add(hrDept);
        departments.add(salesDept);

        System.out.println("Departments:");
        for (int i = 0; i < departments.size(); i++) {
            System.out.println("  Department " + (i + 1) + ": " + departments.get(i));
        }
        System.out.println();
    }
}