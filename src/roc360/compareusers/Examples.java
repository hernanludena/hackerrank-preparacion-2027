package roc360.compareusers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;


// Run the same examples against a student's answer or a reference solution.
public final class Examples {
    @FunctionalInterface
    public interface Answer {
        List<User>[] compareUsers(List<User> stored, List<User> incoming);
    }

    private final Answer answer;

    public Examples(Answer answer) {
        this.answer = answer;
    }

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy.MM.dd");

    private static final String SAMPLE_0 = """
        4
        1,0,First0,Last0,40,1993.05.23,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2016.07.18,656,Active
        2,7984,First1,Last1,50,1997.01.05,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2018.10.08,778,Inactive
        3,5968,First2,Last2,0,1999.03.20,email2@gmail.com,Male,Country2,City2,Address2,ZipCode2,PhoneNumber2,Department2,Role2,2019.10.16,734,Active
        4,3952,First3,Last3,10,1989.04.02,email3@gmail.com,Female,Country3,City3,Address3,ZipCode3,PhoneNumber3,Department3,Role3,2016.11.05,858,Inactive
        2
        1,0,First0,Last0,40,1993.05.09,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2017.02.24,176,Active
        2,7984,First1,Last1,50,1997.01.05,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2018.10.08,778,Inactive
        """;

    private static final String SAMPLE_1 = """
        4
        1,0,First0,Last0,40,2019.01.26,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2018.11.01,637,Active
        2,7984,First1,Last1,50,1996.08.22,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2015.02.14,846,Inactive
        3,5968,First2,Last2,0,1989.08.24,email2@gmail.com,Male,Country2,City2,Address2,ZipCode2,PhoneNumber2,Department2,Role2,2016.09.17,508,Active
        4,3952,First3,Last3,10,1994.07.14,email3@gmail.com,Female,Country3,City3,Address3,ZipCode3,PhoneNumber3,Department3,Role3,2021.07.02,974,Inactive
        2
        0,0,First0,Last0,40,2003.01.07,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2015.01.11,989,Active
        0,9760,First15,Last15,10,1996.04.11,email15@gmail.com,Female,Country15,City15,Address15,ZipCode15,PhoneNumber15,Department15,Role15,2017.01.13,606,Inactive
        """;

    private User parseUser(String line) {
        String[] values = line.split(",", -1);
        if (values.length != 18) {
            throw new IllegalArgumentException("Expected 18 comma-separated fields: " + line);
        }
        User user = new User();
        user.setId(Integer.parseInt(values[0]));
        user.setIdentityNumber(values[1]);
        user.setFirstName(values[2]);
        user.setLastName(values[3]);
        user.setAge(Integer.parseInt(values[4]));
        user.setBirthDate(LocalDate.parse(values[5], DATE_FORMAT));
        user.setEmail(values[6]);
        user.setGender(values[7]);
        user.setCountry(values[8]);
        user.setCity(values[9]);
        user.setAddress(values[10]);
        user.setZipCode(values[11]);
        user.setPhoneNumber(values[12]);
        user.setDepartment(values[13]);
        user.setRoles(values[14]);
        user.setJoinDate(LocalDate.parse(values[15], DATE_FORMAT));
        user.setCredit(Double.parseDouble(values[16]));
        user.setStatus(values[17]);
        return user;
    }

    private List<User> readUsers(Scanner scanner) {
        int count = Integer.parseInt(scanner.nextLine().trim());
        List<User> users = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            users.add(parseUser(scanner.nextLine()));
        }
        return users;
    }

    private List<User>[] run(Scanner scanner) {
        List<User> usersListInDB = readUsers(scanner);
        List<User> newUsersList = readUsers(scanner);
        List<User>[] result = answer.compareUsers(usersListInDB, newUsersList);
        System.out.println("Updated Users:" + result[0].size());
        System.out.println("Inserted Users:" + result[1].size());
        return result;
    }

    private void sample(String name, String input, int expectedUpdated, int expectedInserted) {
        System.out.println(name);
        try (Scanner scanner = new Scanner(input)) {
            List<User>[] result = run(scanner);
            boolean passed = result[0].size() == expectedUpdated
                    && result[1].size() == expectedInserted;
            System.out.println("Expected: Updated Users:" + expectedUpdated
                    + ", Inserted Users:" + expectedInserted);
            if (!passed) throw new AssertionError(name + " failed");
            System.out.println("PASS");
        }
        System.out.println();
    }

    public void run(String[] args) {
        if (args.length > 0 && "--stdin".equals(args[0])) {
            try (Scanner scanner = new Scanner(System.in)) {
                run(scanner);
            }
        } else {
            checkOriginalExample();
            sample("Sample Case 0", SAMPLE_0, 1, 0);
            sample("Sample Case 1", SAMPLE_1, 0, 2);
        }
    }

    // Verify the exact objects returned, not only the number of records.
    private void checkOriginalExample() {
        User original = namedUser(1, "User1");
        User unchanged = namedUser(2, "User2");
        User incoming = namedUser(1, "User4");
        User inserted = namedUser(0, "User5");
        List<User>[] result = answer.compareUsers(
                List.of(original, unchanged),
                List.of(incoming, inserted, namedUser(2, "User2")));
        if (result[0].size() != 1 || result[0].get(0) != original
                || result[1].size() != 1 || result[1].get(0) != inserted) {
            throw new AssertionError("Original example failed");
        }
        if (answer.compareUsers(List.of(original), List.of(namedUser(1, "User1")))[0].size() != 0) {
            throw new AssertionError("Unchanged user must not be updated");
        }
        System.out.println("Original example: PASS");
    }

    private User namedUser(int id, String name) {
        User user = new User();
        user.setId(id);
        user.setFirstName(name);
        return user;
    }

}
