public class Main {
    public static void main(String[] args) {
        String[] oopsBanner = {
            String.join("", " ****", " ****", " *****", " ****", " "),
            String.join("", "* *", "* *", "* ", "* *"),
            String.join("", "* *", "* *", "* ", "* *"),
            String.join("", "* *", "* *", "*****", "**** "),
            String.join("", "* *", "* *", "* ", "* "),
            String.join("", "* *", "* *", "* ", "* "),
            String.join("", " ****", " ****", "* ", "**** ")
        };

        for (String line : oopsBanner) {
            System.out.println(line);
        }
    }
}