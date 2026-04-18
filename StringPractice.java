public class StringPractice {
    public static void main(String[] args) {

        String str1 = "Hello";
        String str2 = "World";

        System.out.println("Length of str1: " + str1.length());

        String combined = str1.concat(" ").concat(str2);
        System.out.println("Concatenated String: " + combined);

        System.out.println("Uppercase: " + str1.toUpperCase());
        System.out.println("Lowercase: " + str2.toLowerCase());

        String replaced = combined.replace("World", "Java");
        System.out.println("After replace: " + replaced);

        System.out.println("Character at index 1 in str1: " + str1.charAt(1));
    }
}