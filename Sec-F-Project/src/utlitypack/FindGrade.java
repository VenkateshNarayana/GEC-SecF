/*
Author :
Date :
This is to find the grades using the Average Score of 3 subjects
and the switch case
*/
public class FindGrade {
    public static void main(String[] args) {
        float sub1 = 100.0f, sub2 = 100.0f, sub3 = 100.0f;
        double avgMarks = (sub1 + sub2 + sub3) / 3;
        int myMarks = (int) avgMarks / 10;
        System.out.printf("Your Grade(Average Score=%.2f) is", avgMarks);
        switch (myMarks) {
            case 9, 10:
                System.out.println("O");
                break;
            case 8:
                System.out.println("E");
                break;
            case 7:
                System.out.println("A");
                break;
            case 6:
                System.out.println("B");
                break;
            case 5:
                System.out.println("C");
                break;
            case 4:
                System.out.println("D");
                break;
            default:
                System.out.println("F");
        }
    }
}
