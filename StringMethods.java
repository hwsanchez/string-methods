/*Methods for the String class in Java
  import is not necessary, because they are in the java.lang package, 
  which is available by default. */

  public class StringMethods {
    
    

    public static void main(String[] args){
        // .length()
        String str1 = "Hello World";
        String str2 = "Hi!";
        String str3 = "Hola!";

        System.out.println(str1.length()); // 12
        System.out.println(str2.length()); // 3
        System.out.println(str3.length()); // 5

        // .concat()
        String name = "Hugo";
        String lastName = " Sanchez";

        System.out.println(name.concat(lastName));
        // Strings are immutable objects which means that methods like this
        // do not actually change a String object:
        System.out.println(name);

        // .equals()

        String flavor = "Mango";
        String flavor2 = "Mocha";

        System.out.println(flavor.equals("Mango")); // true
        System.out.println(flavor2.equals("Coffee")); // false

        // .equalsIgnoreCase() does not considers Upper or Lower cases.

        // .indexOf()
        String letters = "ABCDEFG";
        System.out.println(letters.indexOf("e")); // -1 = not found
        System.out.println(letters.indexOf("E")); // 4
        System.out.println(letters.indexOf("EFG")); // also 4 (begining of string)

        // .charAt() 
        String ciudad = "Cumana";
        System.out.println(ciudad.charAt(1)); // u
        //Could return an Exception if the index is out of the range!

        // .substring()
        String intro = "Once upon a time, in a galaxy far, far away...";
        System.out.println(intro.substring(17)); // "in a galaxy far, far away..."
        System.out.println(intro.substring(23,30));
        
        // .toUpperCase() .toLowerCase()
        String word = "Bada-Boom!";
        System.out.println(word.toUpperCase());
        System.out.println(word.toLowerCase());
    }   


}
