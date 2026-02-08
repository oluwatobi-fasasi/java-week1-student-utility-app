public class StudentUtilityApp {
    void main(String[] args) {
       DisplayMenu();
    }

    void DisplayMenu(){
        System.out.println("===STUDENT UTILITY APP===");
        System.out.println("1. Add two numbers");
        System.out.println("2. Check if a number is EVEN or ODD");
        System.out.println("3. Print number from 1 to N");
        System.out.println("4. Display day of the week");
        System.out.println("5. Exit");
        System.out.println("Enter your choice: ");
    }

    int AddTwoNumbers(int a, int b){
        return a + b;
    }
}








