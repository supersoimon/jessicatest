public class jessica {
    public static void main(String[] args) {
        System.out.println("Hello, 9449 Christmas Party cause its happening soon! (:");

        int min = 18;
        int max = 23;

        for (int age = 15; age <= 26; age++) {
            if (age < min) {
                int MinDif = min - age;
                if (MinDif == 1) {
                    System.out.println("At " + age + ", you need to be 1 year older." );
                } else {
                    System.out.println("At " + age + ", you need to be " + MinDif + " years older." );
                }

            } else if (age <= max) {
                System.out.println("At " + age + ", you are old enough to enter.");

            } else {
                int MaxDif = age - max; 
                System.out.println("At " + age + ", you are too old to enter!");
                if (MaxDif == 1) {
                    System.out.println("You need to grow 1 year younger (:");
                } else {
                    System.out.println("You need to grow " + MaxDif + " years younger (:");
                }
            }
        }
    }
}
