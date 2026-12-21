public class task5 {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Java Programming");

        System.out.println("Original String: " + sb);

        sb.append(" Language");
        System.out.println("After Append: " + sb);

        sb.insert(5, "Core ");
        System.out.println("After Insert: " + sb);

        sb.replace(0, 4, "Advanced");
        System.out.println("After Replace: " + sb);

        sb.reverse();
        System.out.println("After Reverse: " + sb);
    }
}