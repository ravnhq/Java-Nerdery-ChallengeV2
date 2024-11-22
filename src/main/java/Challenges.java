/* (C)2024 */

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* (C)2024 */
public class Challenges {

    /* *****
    Challenge 1

    "Readable Time"

    The function "readableTime" accepts a positive number as argument,
    you should be able to modify the function to return the time from seconds
    into a human readable format.

    Example:

    Invoking "readableTime(3690)" should return "01:01:30" (HH:MM:SS)
    ***** */

    public String readableTime(Integer seconds) {
        long h = TimeUnit.SECONDS.toHours(seconds);
        long m = TimeUnit.SECONDS.toMinutes(seconds) - TimeUnit.HOURS.toMinutes(h);
        long s = seconds - TimeUnit.HOURS.toSeconds(h) - TimeUnit.MINUTES.toSeconds(m);

        return String.format("%02d:%02d:%02d", h, m, s);
    }

    ;

    /* *****
    Challenge 2

    "Circular Array"

    Given the following array "COUNTRY_NAMES", modify the function "circularArray"
    to return an array that meets the following criteria:

    - The index number passed to the function should be the first element in the resulting array
    - The resulting array must have the same length as the initial array
    - The value of the argument "index" will always be a positive number

    Example:

    Invoking "circularArray(2)" should return "["Island", "Japan", "Israel", "Germany", "Norway"]"
    ***** */

    public String[] circularArray(int index) {
        String[] COUNTRY_NAMES = {"Germany", "Norway", "Island", "Japan", "Israel"};

        index = index % COUNTRY_NAMES.length;

        String[] tempArray = new String[COUNTRY_NAMES.length];

        int numberOfElementsToCopy = COUNTRY_NAMES.length - index;

        // for example: if I copy 4 elements that means, based on the index position of arrays,
        // the 4th position will be available because position 0, 1, 2 and 3 are used since I copied 4 elements
        System.arraycopy(COUNTRY_NAMES, index, tempArray, 0, numberOfElementsToCopy);
        System.arraycopy(COUNTRY_NAMES, 0, tempArray, numberOfElementsToCopy, COUNTRY_NAMES.length - numberOfElementsToCopy);

        return tempArray.clone();
    }

    ;

    /* *****
    Challenge 3

    "Own Powers"

    The function "ownPower" accepts two arguments. "number" and "lastDigits".

    The "number" indicates how long is the series of numbers you are going to work with, your
    job is to multiply each of those numbers by their own powers and after that sum all the results.

    "lastDigits" is the length of the number that your function should return, as a string!.
    See example below.

    Example:

    Invoking "ownPower(10, 3)" should return "317"
    because 1^1 + 2^2 + 3^3 + 4^4 + 5^5 + 6^6 + 7^7 + 8^8 + 9^9 + 10^10 = 10405071317
    The last 3 digits for the sum of powers from 1 to 10 is "317"
    ***** */

    public String ownPower(int number, int lastDigits) {
        BigInteger moduloNumber = BigInteger.TEN.pow(lastDigits);
        BigInteger moduloAddition = BigInteger.ZERO;

        for (int i = 1; i <= number; i++) {
            BigInteger resultModuloPow = BigInteger.valueOf(i).modPow(BigInteger.valueOf(i), moduloNumber);

            moduloAddition = moduloAddition.add(resultModuloPow).mod(moduloNumber);
        }

        String result = String.valueOf(moduloAddition);

        return "0".repeat(lastDigits - result.length()).concat(result);
    }

    ;

    /* *****
    Challenge 4

    "Sum of factorial digits"

    A factorial (x!) means x! * (x - 1)... * 3 * 2 * 1.
    For example: 10! = 10 × 9 × ... × 3 × 2 × 1 = 3628800

    Modify the function "digitSum" to return a number that
    equals to the sum of the digits in the result of 10!

    Example:

    Invoking "digitSum(10)" should return "27".
    Since 10! === 3628800 and you sum 3 + 6 + 2 + 8 + 8 + 0 + 0
    ***** */

    public Integer digitSum(int n) {
        BigInteger totalFactorial = BigInteger.ONE;
        BigInteger sum = BigInteger.ZERO;

        for (int i = n; i >= 1; i--) {
            totalFactorial = totalFactorial.multiply(BigInteger.valueOf(i));
        }

        while (totalFactorial.compareTo(BigInteger.ZERO) > 0) {
            sum = sum.add(totalFactorial.mod(BigInteger.TEN));
            totalFactorial = totalFactorial.divide(BigInteger.TEN);
        }

        return sum.intValue();
    }

    /**
     * Decryption.
     * Create a decryption function that takes as parameter an array of ASCII values. The addition between values is the ascii value decrypted.
     * decrypt([ 72, 33, -73, 84, -12, -3, 13, -13, -68 ]) ➞ "Hi there!"
     * H = 72, the sum of H 72 and 33 gives 105 which ascii value is i;
     * The function must return the string encoded using the encryption function below.
     *
     * @param ascivalues hand, player2 hand
     */
    public String decrypt(List<Integer> ascivalues) {
        int number = 0;

        StringBuilder result = new StringBuilder();

        for (Integer num : ascivalues) {
            number += num;
            result.append((char) number);
        }

        return result.toString();
    }

    /**
     * Encryption Function.
     * Create am encryption function that takes a string and converts into an array of ASCII character values.
     * encrypt("Hello") ➞ [72, 29, 7, 0, 3]
     * // H = 72, the difference between the H and e is 29
     * The function must return an array of integer ascii values.
     *
     * @param text hand, player2 hand
     */
    public List<Integer> encrypt(String text) {
        char[] chars = text.toCharArray();
        int value = 0;
        List<Integer> result = new ArrayList<>();

        for (char c : chars) {
            result.add(((int) c) - value);
            value = c;
        }

        return result;
    }
}
