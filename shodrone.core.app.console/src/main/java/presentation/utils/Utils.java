package presentation.utils;

import eapli.framework.general.domain.model.EmailAddress;
import shodrone.base.utils.Address;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Utils {
    public final static String RESET = "\033[0m";
    public static final String GREEN = "\033[1;92m";
    public static final String RED = "\033[1;31m";
    public static final String BLUE = "\033[0;34m";
    public static final String STRONGGREEN = "\033[1;32m";
    public static final String ERROR_RED = "\033[0;31m";
    public static final String PURPLE = "\033[0;95m";
    public static final String CYAN = "\033[0;96m";
    public static final String YELLOW = "\033[0;33m";
    public static String MAGENTA = "\u001b[35m";

    /**
     * This method reads a string from terminal
     *
     * @param prompt message displayed before input
     * @return String
     */
    static public String readLineFromConsole(String prompt) {
        try {
            System.out.println("\n" + prompt);

            InputStreamReader converter = new InputStreamReader(System.in);
            BufferedReader in = new BufferedReader(converter);

            return in.readLine();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    static public EmailAddress readEmailFromConsole(String prompt) {
        do {
            try {
                String input = readLineFromConsole(prompt);
                return EmailAddress.valueOf(input);
            } catch (NumberFormatException ex) {
                System.out.println("The address inserted is " + Utils.ERROR_RED + "not" + RESET + " supported. Please insert a valid " + GREEN + "Email Address" + RESET);
            }
        } while (true);
    }

    static public Address readAddressFromConsole(String prompt) {
        do {
            try {
                String street = readLineFromConsole(prompt + "\nStreet: ");
                String city = readLineFromConsole("City: ");
                String state = readLineFromConsole("State: ");
                String postalCode = readLineFromConsole("Postal Code: ");
                String country = readLineFromConsole("Country: ");
                return new Address(street, city, state, postalCode, country);
            } catch (NumberFormatException ex) {
                System.out.println("The address inserted is " + Utils.ERROR_RED + "not" + RESET + " supported. Please insert a valid " + GREEN + "Address" + RESET);
            }
        } while (true);
    }

    /**
     * This method validates typed data to be a int
     *
     * @param prompt message displayed before input
     * @return int
     */
    static public int readIntegerFromConsole(String prompt) {
        do {
            try {
                String input = readLineFromConsole(prompt);

                int value = Integer.parseInt(input);

                return value;
            } catch (NumberFormatException ex) {
                System.out.println("The value inserted is " + Utils.ERROR_RED + "not" + RESET + " supported. Please insert an " + GREEN + "Integer" + RESET);
            }
        } while (true);
    }

    /**
     * This method validates typed data to be a double
     *
     * @param prompt message displayed before input
     * @return double
     */
    static public double readDoubleFromConsole(String prompt) {
        do {
            try {
                String input = readLineFromConsole(prompt);

                double value = Double.parseDouble(input);

                return value;
            } catch (NumberFormatException ex) {

                System.out.println("The value inserted is " + Utils.ERROR_RED + "not" + RESET + " supported. Please insert an " + GREEN + "double" + RESET);
            }
        } while (true);
    }

    /**
     * This method recives a terminal input in the form of date
     *
     * @param prompt message displayed before data inputed
     * @return object tipe Date
     */
    static public Date readDateFromConsole(String prompt) {
        do {
            try {
                String strDate = readLineFromConsole(prompt);

                SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");

                Date date = df.parse(strDate);

                return date;
            } catch (ParseException ex) {
                Logger.getLogger(Utils.class.getName()).log(Level.SEVERE, null, ex);
            }
        } while (true);
    }

    /**
     * his method read an String input and convert in true based on a criteria (true if yes)
     *
     * @param message message displayed before input
     * @return boolean
     */
    static public boolean confirm(String message) {
        String input;
        do {
            input = Utils.readLineFromConsole("\n" + message + "\n");
        } while (!input.equalsIgnoreCase("s")
                && !input.equalsIgnoreCase("n")
                && !input.equalsIgnoreCase("true")
                && !input.equalsIgnoreCase("false")
                && !input.equalsIgnoreCase("yes")
                && !input.equalsIgnoreCase("no")
                && !input.equalsIgnoreCase("y"));

        return input.equalsIgnoreCase("s") || input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("true");
    }

    /**
     * This method read an String input and convert in a boolean based on a criteria (true if yes; false if no)
     *
     * @param message message displayed before asking for input
     * @return true or false
     */
    static public boolean booleanChoice(String message) {
        String input;
        do {
            input = Utils.readLineFromConsole(message);
        } while (!input.equalsIgnoreCase("yes") && !input.equalsIgnoreCase("no") && !input.equalsIgnoreCase("y") && !input.equalsIgnoreCase("n"));
        if (input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("y")) {
            return true;
        } else {
            return false;
        }

    }

    /**
     * This method  displays a list of objects and return the selected one
     *
     * @param list   list of objects
     * @param header message displayed before listing
     * @return chosen object
     */
    static public Object showAndSelectOne(List list, String header, Boolean cancelBollean) {
        showList(list, header, cancelBollean);
        return selectsObject(list);
    }

    /**
     * This method  displays a list of objects and force the user to select
     *
     * @param list
     * @param header
     * @return
     */
    static public Object showAndForceSelectOne(List list, String header) {
        showForceList(list, header);
        return selectsObject(list);
    }

    static public <T> Object showAndForceSelectOneWithFunctionInjection(List list, String header, Function<T, String> formatter) {
        showListWithFunctionInjection(list, header, false, formatter);
        return selectsObject(list);

    }

    /**
     * This method allow the user too se a list content and input one index, oriented for UI
     *
     * @param list
     * @param header
     * @return
     */
    static public int showAndSelectUIS(List list, String header) {
        showListUIS(list, header);
        return selectsIndex(list);
    }

    /**
     * This method displays a list of options in a UI
     *
     * @param list   list of options
     * @param header message displayed before message
     */
    static public void showListUIS(List list, String header) {
        System.out.println(header);

        int index = 0;
        for (Object o : list) {
            index++;

            System.out.println(GREEN + index + ". " + o.toString() + RESET);
        }
        System.out.println();
        System.out.println(ERROR_RED + "0 - LogOut to Main Menu" + RESET);
    }

    /**
     * This method allow the user too se a list content and input one index
     *
     * @param list   list
     * @param header message displayed before listing
     * @return the index choosen
     */
    static public int showAndSelectIndex(List list, String header, Boolean cancelBollean) {
        showList(list, header, cancelBollean);
        return selectsIndex(list);
    }


    /**
     * This method displays a list of objects and give the user the option to cancel
     *
     * @param list   list
     * @param header message displayed before list
     */
    static public void showList(List list, String header, Boolean cancelBollean) {
        System.out.println(header);

        int index = 0;
        for (Object o : list) {
            index++;

            System.out.println(Utils.GREEN + index + RESET + ". " + MAGENTA + o.toString() + RESET);
        }
        System.out.println();
        if (cancelBollean) {
            System.out.println("0 - Cancel");
        }

    }



    static public <T> int showAndSelectIndexWithFunctionInjection(List<T> list, String header, Boolean cancelBollean, Function<T, String> formatter) {
        showListWithFunctionInjection(list, header, cancelBollean, formatter);
        return selectsIndex(list);
    }

    static public <T> void showListWithFunctionInjection(List<T> list, String header, Boolean cancelBollean, Function<T, String> formatter) {
        System.out.println(header);

        int index = 0;
        for (T o : list) {
            index++;

            System.out.println(Utils.GREEN + index + RESET + ". " + formatter.apply(o));
        }
        System.out.println();
        if (cancelBollean) {
            System.out.println("0 - Cancel");
        }
    }

    /**
     * This method displays a list of objects and force the user to select
     *
     * @param list   list of objects
     * @param header String, title before displaying.
     */
    static public void showForceList(List list, String header) {
        System.out.println(header);

        int index = 0;
        for (Object o : list) {
            index++;

            System.out.println(GREEN + index + RESET + ". " + MAGENTA + o.toString() + RESET);
        }
        System.out.println();
    }

    /**
     * This method allow to select an object in a list
     *
     * @param list list of objects
     * @return returns the choosen object
     */
    static public Object selectsObject(List list) {
        String input;
        Integer value;
        do {
            input = Utils.readLineFromConsole(MAGENTA + "Type your option: " + RESET);
            value = Integer.valueOf(input);

        } while (value < 0 || value > list.size());

        if (value == 0) {
            return null;
        } else {
            return list.get(value - 1);
        }
    }

    static public int selectsIndex(List list) {
        String input;
        Integer value;
        do {
            input = Utils.readLineFromConsole(MAGENTA + "Type your option: " + RESET);
            try {
                value = Integer.valueOf(input);
            } catch (NumberFormatException ex) {
                value = -1;
            }
        } while (value < 0 || value > list.size());

        return value - 1;
    }


}
