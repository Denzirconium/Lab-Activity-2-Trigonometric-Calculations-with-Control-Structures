/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2;

import java.util.Scanner;

/**
 *
 * @author student
 */
public class Lab2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input= new Scanner(System.in);
       
         //PROBLEM 1
        //Display menu choices for trigonometric functions
       System.out.println("!!PROBLEM 1:Trigonometric Function Calculator!!");
    System.out.println("Input an angle in degrees:");
    double angle = input.nextDouble();
       System.out.println("Choose a function:");
     System.out.println("1 sine");
    System.out.println("2 cosine");
    System.out.println("3 Tangent");
       System.out.println("4 All three");
       int choice = input.nextInt();
       //Convert the input angle from degress to radians for Java Math methods
       double radians = Math.toRadians(angle);
 //Process the user's choice and print the calculated trigonometric values
       if (choice== 1){
       System.out.println(""+"Sine = "+Math.sin(radians));
 } else if (choice == 2){
     System.out.println(""+"Cosine ="+Math.cos(radians));
 } else if (choice == 3){
     System.out.println(""+"Tangent ="+Math.tan(radians));
 } else if (choice == 4){
      System.out.println(""+"Sine = "+Math.sin(radians));
     System.out.println(""+"Cosine ="+Math.cos(radians));
      System.out.println(""+"Tangent ="+Math.tan(radians));
 } else{
 System.out.println(""+"Invalid choice.");
 }

// CRITICAL QUESTIONS
  
// 1. The main reason we convert degrees to radians is that radians make angle calculations easier, particularly in trigonometry and calculus.
// 2. Because division by zero is undefined and cosine equals zero, the tangent is undefined at some angles.
// 3. You may change the program by automatically converting the specified degrees into radians using Java's Math.toRadians() function. Then, you can use the sine, cosine, and tangent values to compute the reciprocal functions.

 //PROBLEM 2
  System.out.println("!!PROBLEM 2:  Angle Quadrant Detector!!");
        System.out.println("Input an angle in degrees:");
        //Normalize the angle to be withhin the 0 to 359 degree range
        double angle2 = input.nextDouble();
        double normalizedAngle = angle2 % 360;
        if (normalizedAngle < 0) {
            normalizedAngle += 360; 
        }
        
        System.out.println("Normalized angle: " + normalizedAngle);
        
       //Determine axis boundaries or quadrant placement and print sign of trigonometric ratios
     if (normalizedAngle == 0) {
        System.out.println("The angle is on the positive x-axis.");
          System.out.println("Sine: 0");
          System.out.println("Cosine: Positive");
            System.out.println("Tangent: 0");
    } else if (normalizedAngle == 90) {
           System.out.println("The angle is on the positive y-axis.");
     System.out.println("Sine: Positive");
          System.out.println("Cosine: 0");
          System.out.println("Tangent: Undefined");   
    } else if (normalizedAngle == 180) {
            System.out.println("The angle is on the negative x-axis.");
         System.out.println("Sine: 0");
          System.out.println("Cosine: Negative");
           System.out.println("Tangent: 0");
          } else if (normalizedAngle == 270) {
            System.out.println("The angle is on the negative y-axis.");
         System.out.println("Sine: Negative");
        System.out.println("Cosine: 0");
           System.out.println("Tangent: Undefined");
      } else if (normalizedAngle < 90) {
       System.out.println("Quadrant I");
        System.out.println("Sine: Positive");
      System.out.println("Cosine: Positive");
           System.out.println("Tangent: Positive");
     } else if (normalizedAngle < 180) {
        System.out.println("Quadrant II");
       System.out.println("Sine: Positive");
       System.out.println("Cosine: Negative");
            System.out.println("Tangent: Negative");
      } else if (normalizedAngle < 270) {
           System.out.println("Quadrant III");
          System.out.println("Sine: Negative");
    System.out.println("Cosine: Negative");
          System.out.println("Tangent: Positive");
 } else {
       System.out.println("Quadrant IV");
  System.out.println("Sine: Negative");
     System.out.println("Cosine: Positive");
             System.out.println("Tangent: Negative"); 
      }
     
     
// CRITICAL QUESTIONS
  
// 1. Angles can be found in the correct quadrant on a coordinate plane by normalizing them into the standard range of 0° to 360°.
// 2. Depending on whether the x-coordinate (cosine), y-coordinate (sine), or their ratio (tangent) is positive or negative, the signs of trigonometric functions vary throughout the four quadrants.
// 3. Angles exactly on the axes need special consideration because some trigonometric functions can be zero or undefined.

  // PROBLEM 3
System.out.println("!!PROBLEM 3: Right Triangle Solver!!");
System.out.println("What information do you know?");
System.out.println("1. Two legs (a and b)");
System.out.println("2. One leg (a) and Hypotenuse (c)");
System.out.println("3. One leg (a) and acute angle (A)");
System.out.println("4. Hypotenuse (c) and acute angle (A)");
System.out.print("Enter choice (1-4): ");
int choice3 = input.nextInt();
//Declare variables to store side lengths,angle measures, and state tracking
double a = 0, b = 0, c = 0;
  double angleA = 0, angleB = 0;
 double angleC = 90.0;
    boolean isValid = true;
//Perform calculation based on the given information provided by the user
if (choice3 == 1) {
    //Option 1: Given two legs (a and b)
  System.out.print("Enter side a: ");
 a = input.nextDouble();
  System.out.print("Enter side b: ");
   b = input.nextDouble();

    if (a <= 0 || b <= 0) {
     System.out.println("Error: Side lengths must be positive.");
        isValid = false;
    } else {
        c = Math.sqrt(a * a + b * b);
    angleA = Math.toDegrees(Math.atan(a / b));
      angleB = 90.0 - angleA;
    }
} else if (choice3 == 2) {
    //Option 2: Given leg (a) and hypotenuse(c)
 System.out.print("Enter leg side a: ");
 a = input.nextDouble();
 System.out.print("Enter hypotenuse c: ");
    c = input.nextDouble();

    if (a <= 0 || c <= 0) {
     System.out.println("Error: Side lengths must be positive.");
        isValid = false;
    } else if (a >= c) {
     System.out.println("Error: Hypotenuse must be longer than leg a.");
        isValid = false;
    } else {
        b = Math.sqrt(c * c - a * a);
   angleA = Math.toDegrees(Math.asin(a / c));
        angleB = 90.0 - angleA;
    }
} else if (choice3 == 3) {
   // Option 3: Given leg (a) and acute angle (A)
  System.out.print("Enter side a: ");
   a = input.nextDouble();
  System.out.print("Enter acute angle A (in degrees): ");
  angleA = input.nextDouble();

    if (a <= 0) {
     System.out.println("Error: Side length must be positive.");
     isValid = false;
    } else if (angleA <= 0 || angleA >= 90) {
    System.out.println("Error: Acute angle must be strictly between 0° and 90°.");
     isValid = false;
    } else {
        angleB = 90.0 - angleA;
     double radA = Math.toRadians(angleA);
      c = a / Math.sin(radA);
        b = a / Math.tan(radA);
    }
} else if (choice3 == 4) {
    // Option 4: Given hypotenuse (c) and acute angle (A)
  System.out.print("Enter hypotenuse c: ");
    c = input.nextDouble();
  System.out.print("Enter acute angle A (in degrees): ");
    angleA = input.nextDouble();

    if (c <= 0) {
       System.out.println("Error: Hypotenuse must be positive.");
      isValid = false;
    } else if (angleA <= 0 || angleA >= 90) {
        System.out.println("Error: Acute angle must be strictly between 0° and 90°.");
      isValid = false;
    } else {
        angleB = 90.0 - angleA;
    double radA = Math.toRadians(angleA);
      a = c * Math.sin(radA);
     b = c * Math.cos(radA);
    }
} else {
  System.out.println("Invalid choice selection.");
    isValid = false;
}
  // Output complete triangle properties if input values were valid
if (isValid) {
    double area = 0.5 * a * b;

   System.out.println("--- Triangle Solution ---");
   System.out.printf("Side a: %.4f%n", a);
   System.out.printf("Side b: %.4f%n", b);
   System.out.printf("Side c (Hypotenuse): %.4f%n", c);
   System.out.printf("Angle A: %.2f°%n", angleA);
   System.out.printf("Angle B: %.2f°%n", angleB);
   System.out.printf("Angle C: %.2f°%n", angleC);
   System.out.printf("Area: %.4f%n", area);
}

// CRITICAL QUESTIONS
  
// 1. Since the total angle in any triangle is always precisely 180°, we must confirm that the acute angles in a right triangle are less than 90°.
// 2. Using conditional statements, the program computes the missing sides and angles based on the user-entered known values in a variety of scenarios.
// 3. The program should display an error message if the user enters values that do not form a valid right triangle.


        //PROBLEM 4
     System.out.println("PROBLEM 4: Trigonometric Identity Verifier");

     System.out.print("Input an angle in degrees: ");
        // Calculate trigonometric values for testing identities
     double angle4 = input.nextDouble();
     double radians4 = Math.toRadians(angle4);
     double sin = Math.sin(radians4);
     double cos = Math.cos(radians4);
   double tan = Math.tan(radians4);
 // Set margin of error tolerance for floating-point calculations
        double tolerance = 0.000001;
   // Verify Identity 1: sin²θ + cos²θ = 1
     double left1 = sin * sin + cos * cos;
        double right1 = 1;
     double difference1 = Math.abs(left1 - right1);

     System.out.println("Identity 1:");
     System.out.println("sin²θ + cos²θ = 1");
     System.out.println("Left side = " + left1);
     System.out.println("Right side = " + right1);

        if (difference1 <= tolerance) {
     System.out.println("Identity holds TRUE.");

  } else {

       System.out.println("Identity does NOT hold.");
       System.out.println("Difference = " + difference1);
        }
    // Verify Identity 2: 1 + tan²θ = sec²θ
    System.out.println("Identity 2:");
    System.out.println("1 + tan²θ = sec²θ");
   // Check for undefined state when cosine is zero (e.g., 90° or 270°)
      if (Math.abs(cos) < tolerance) {

     System.out.println("Identity is UNDEFINED.");

     } else {

      double sec = 1 / cos;
// Verify Identity 3: sin(2θ) = 2sinθcosθ
        double left2 = 1 + tan * tan;
       double right2 = sec * sec;
         double difference2 = Math.abs(left2 - right2);
        System.out.println("Left side = " + left2);
        System.out.println("Right side = " + right2);

     if (difference2 <= tolerance) {

              System.out.println("Identity holds TRUE.");

         } else {

             System.out.println("Identity does NOT hold.");
             System.out.println("Difference = " + difference2);
            }
        }
    double left3 = Math.sin(2 * radians4);
        double right3 = 2 * sin * cos;
       double difference3 = Math.abs(left3 - right3);

   System.out.println("Identity 3:");
   System.out.println("sin(2θ) = 2sinθcosθ");
   System.out.println("Left side = " + left3);
   System.out.println("Right side = " + right3);
      if (difference3 <= tolerance) {

        System.out.println("Identity holds TRUE.");

    } else {

         System.out.println("Identity does NOT hold.");
         System.out.println("Difference = " + difference3);
        }
    
      // CRITICAL QUESTIONS
   
// 1. Because computers may store decimal numbers with tiny rounding errors, values that should be equal may not be exactly equal, so we need a tolerance when comparing floating-point values.
// 2. The Pythagorean identity can have small precision errors because rounding may cause the calculated values to be slightly different from the expected result.
// 3. Expand the program by incorporating additional trigonometric identities and comparing the computed outcomes with a tolerance.

      //PROBLEM 5
      
     System.out.println("PROBLEM 5: Wave Properties Analyzer");
     System.out.print("Input amplitude: ");
        double amplitude = input.nextDouble();

      System.out.print("Input frequency (Hz): ");
     double frequency = input.nextDouble();
      System.out.print("Input phase shift in degrees: ");
     double phase = input.nextDouble();
      System.out.print("Input time in seconds: ");
     double time = input.nextDouble();
// Validate physical wave property inputs
        if (amplitude < 0 || frequency <= 0) {

            System.out.println("Invalid input.");
        } else {
 // Calculate instantaneous displacement value for a sinusoidal wave
            double phaseRadians = Math.toRadians(phase);
      double angle5 =
                    2 * Math.PI * frequency * time
                 + phaseRadians;
      double wave = amplitude * Math.sin(angle5);

     System.out.println("Wave value = " + wave);
  // Determine current position status of wave (Peak, Trough, or Zero-Crossing)
            if (Math.abs(wave - amplitude) <= tolerance) {
        System.out.println("The wave is at a PEAK.");
            } else if (Math.abs(wave + amplitude) <= tolerance) {
        System.out.println("The wave is at a TROUGH.");
            } else if (Math.abs(wave) <= tolerance) {
        System.out.println("The wave is at a ZERO-CROSSING.");
            } else {
        System.out.println("The wave is between a peak and trough.");
            }
// Calculate exact time when the upcoming peak point occurs
          double peak = Math.PI / 2;
        double k = Math.ceil(
                 (angle5 - peak) / (2 * Math.PI)
            );
       double nextPeakAngle =
                    peak + k * 2 * Math.PI;
         double nextPeakTime =
               (nextPeakAngle - phaseRadians)
                    / (2 * Math.PI * frequency);
        if (nextPeakTime <= time) {
                nextPeakTime += 1 / frequency;
            }
            System.out.println(
                    "Next peak will occur at: "
                    + nextPeakTime
                    + " seconds."
            );
        }
    }
}

// CRITICAL QUESTIONS
  
// 1. By determining whether the wave's value was at its maximum or minimum, I was able to determine whether it was at a peak or trough.
// 2. I used the period of the wave to calculate when the next peak occurs.
// 3. To find peaks and troughs, I would alter the program by adding different formulas for other wave types, like square, triangle, and sawtooth waves, and then using their unique patterns.
