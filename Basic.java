public class Basic {
    public static void main(String[] args) {
        String firstname = "Alok";
        String course = "Java";
        System.out.println(course);
        System.out.println(firstname.length());
        System.out.println(firstname.charAt(2));
        System.out.println(firstname.toUpperCase());
        System.out.println(firstname.toLowerCase());
        System.out.println(firstname.substring(3));
        // System.out.println(firstname.equals());

        //String comparison
        String a = new String("Java");
        String b = new String("Java");
        System.out.println(a == b);
        System.out.println(a.equals(b));

        //String concatenation
        String name = "Aloknath";
        int age = 20;
        String message = "Name: " + name + " , Age: " + age;
        System.out.println(message);


    }
}
