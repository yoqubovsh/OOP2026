//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//void main() {
//    int a =7;
//    int b =5;
//    float c=a*1.f/b;
//    System.out.print(Math.sqrt(a));
//}
//


// problem 3
//void main(){
//    float w = 4.5f;
//    float h = 7.9f;
//    float a = w*h;
//    float p = 2 * (w+h);
//    System.out.println("Area of the rectangle: "+a );
//    System.out.println("Perimeter of the rectangle: "+p);
//}


// problem 4
//
//void main(){
//    Scanner input = new Scanner(System.in);
//    System.out.print("Enter the radius of the cylinder: ");
//    double radius = input.nextDouble();
//    System.out.print("Enter the length of the cylinder: ");
//    double length = input.nextDouble();
//    double area = radius * radius * Math.PI;
//    double volume = area * length;
//
//    System.out.println("Area of the cylinder: " + area);
//    System.out.println("Volume of the cylinder: " + volume);
//
//}

//   problem 5
//
//void main(){
//    Scanner input = new Scanner(System.in);
//
//    System.out.print("Enter the length of the sides of triangle: ");
//    float side =input.nextFloat();
//    System.out.print("Enter the length of the height of prism: ");
//    float length =input.nextFloat();
//
//    double area = (Math.sqrt(3))/4 *side*side;
//    double volume = area * length;
//    System.out.println("Area of the triangle: " + area);
//    System.out.println("Volume of the prism: " + volume);
//}



//   Problem  6

//void main(){
//    double TAX_RATE = 0.10;
//    double TIP_RATE = 0.18;
//    Scanner input = new Scanner(System.in);
//    System.out.print("Enter the cost of the meal: ");
//    double mealCost = input.nextDouble();
//
//    double tax = mealCost * TAX_RATE;
//    double tip = mealCost * TIP_RATE;
//    double total = mealCost + tax + tip;
//
//    // Display results (formatted to 2 decimal places)
//    System.out.println("Tax: " + tax);
//    System.out.println("Tip: " + tip);
//    System.out.println("Total: " +total);
//
//}


// Problem 7
//
//void main(){
//    Scanner input = new Scanner (System.in);
//
//    System.out.print("Enter the driving distance: ");
//    double distance = input.nextDouble();
//    System.out.print("Enter miles per gallon: ");
//    double mile = input.nextDouble();
//    System.out.print("Enter price per gallon: ");
//    double price = input.nextDouble();
//    double cost =(distance/mile)* price;
//    System.out.println("The cost of driving is $"+cost);
//}


//  Problem 8
//void main() {
//    Scanner input = new Scanner(System.in);
//    System.out.print("Enter the four-digit integer: ");
//    int number = input.nextInt();
//    int digit1 = number/1000;
//    int digit2 = (number/100)%10;
//    int digit3 =(number/10)%10;
//    int digit4 = number%10;
//    int sum= digit1+digit2+digit3+digit4;
//    System.out.println(digit1 + "+" + digit2 + "+" + digit3 + "+" + digit4 + "=" + sum);
//
//}

//   Problem 9

void main() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter first integer: ");
    int a = input.nextInt();
    System.out.print("Enter second integer: ");
    int b = input.nextInt();
    System.out.print("Enter third integer: ");
    int c = input.nextInt();
    int min = Math.min(a, Math.min(b, c));
    int max = Math.max(a, Math.max(b, c));

    int middle = a + b + c - min - max;

    System.out.println("Sorted order (smallest to largest):");
    System.out.println(min + " " + middle + " " + max);

}