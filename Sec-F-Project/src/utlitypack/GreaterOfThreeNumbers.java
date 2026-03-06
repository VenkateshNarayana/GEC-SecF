public class GreaterOfThreeNumbers {
    public static void main(String[] args) {
        long x = 2100, y = 3002, z = 1923;
        // solution 1
        System.out.println("x=" + x + " y=" + y + " z=" + z);
        if (x > y) {
            if (x > z) {
                System.out.println("x is greatest" + x);
            } else {
                System.out.println("z is greatest" + z);
            }
        } else {
            if (y > z) {
                System.out.println("y is greatest" + y);
            } else {
                System.out.println("z is greatest" + z);
            }
        }
        // solution 2 using logical
        if (x > y && x > z) {
            System.out.println("x is greatest" + x);
        } else if (y > z && y > x) {
            System.out.println("y is greatest" + y);
        } else {
            System.out.println("z is greatest" + z);
        }
        // solution 3 using ternary opertor (?:)
        // ? will check for an expression , : check for true and false
        long max2 = (x > y) ? x : y;
        long max3 = (x > y) ? (x > z ? x : z) : (y > z ? y : z);
        System.out.println("Max of 2 is:" + max2);
        System.out.println("Max of 3 is:" + max3);

    }
}
