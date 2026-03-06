/*
Primitive  Type	    Format Specifier	Example	            Output
byte, short, int	%d, %i	            printf("%d", 42)	42
long	            %d	                printf("%d", 42L)	42
float	            %f	                printf("%.2f", 3.14f)	3.14
double	            %f	                printf("%f", 3.14159)	3.141590
char	            %c	                printf("%c", 'A')	A
boolean	            %b, %B	            printf("%b", true)	true

 */
public class DemoClass {

    public static void main(String[] args) {
        short number1 = 10, number2 = 15;
        // find the greates of 2 numbers
        // conditional constructs - if, if/else,if/else if/else, nested if
        // ternary operator
        // switch case
        System.out.println("Hello World" + "Welcome to Java Programming... ");
        if (number1 > number2) {
            System.out.println("Number1 is Greater");
        } else {
            System.out.println("Number2 is Greater");
        }
        // solution 2 - use ternary ?:
        int max2 = (number1 > number2) ? number1 : number2;
        System.out.println("Max of 2 numbers is" + max2);
        
    }

}
