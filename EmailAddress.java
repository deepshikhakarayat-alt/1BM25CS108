import java.util.Scanner;

class EmailAddress {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        System.out.print("Enter character/sequence to search: ");
        String search = sc.nextLine();

        System.out.print("Enter second email address: ");
        String email2 = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

   
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        System.out.println("Lowercase: " + email.toLowerCase());

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");

        System.out.println("Updated Email: " +
        email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        if (email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        System.out.println("Trimmed Email: " + email.trim());
        if (email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}