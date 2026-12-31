package roc360.compareusers.igualdad;

// Java 21 | ROC360 | HackerRank | Java (Intermediate) | Medium | 30 min
// Ejecuta Solution.main para probar los ejemplos o usa --stdin para leer la consola.
// Los imports y el ejecutor se reconstruyeron para practicar en Java 21.
/*
Java: Compare Users List

Problem statement

Implement the backend side of a user management page for a company administrative portal. The admin can add new users, update current users, and save all changes by pressing the save button.

Given two user lists, one from the current database and another with possible changes:

- If the first value in a change record is 0, it is a new user to insert into the database.
- If the value is greater than 0, it is a user ID; compare all user attributes with what is in the database and update if there is any difference.

The implementation should return a two-dimensional list:

- First element: A list of records to update
- Second element: A list of records to insert

Example

Current users in the database, usersListInDB:

- 1 User1
- 2 User2

Users List from UI, newUsersList:

- 1 User4
- 0 User5
- 2 User2

User ID 1 changes username from 'User1' to 'User4'. The second line has user ID 0, creating a new user with username 'User5'. User ID 2 matches the database, so no changes are made.

Return two lists, the updated and added users: [['1 User1'], ['0 User5']].

Function Description

Implement the CompareUsers function with the following parameters:

- List<User> usersListInDB: the current database
- List<User> newUsersList: the new transactions

Return

List<User>[2]: [[updated], [inserted]]

Input Format For Custom Testing

The first line contains an integer n, the count of users in the database.

Each of the next n lines contains the comma-separated user information of one user.

The next line contains an integer m, the number of users to compare.

Each of the next m lines contains the comma-separated user information to process.

Sample Case 0

Sample Input For Custom Testing

4
1,0,First0,Last0,40,1993.05.23,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2016.07.18,656,Active
2,7984,First1,Last1,50,1997.01.05,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2018.10.08,778,Inactive
3,5968,First2,Last2,0,1999.03.20,email2@gmail.com,Male,Country2,City2,Address2,ZipCode2,PhoneNumber2,Department2,Role2,2019.10.16,734,Active
4,3952,First3,Last3,10,1989.04.02,email3@gmail.com,Female,Country3,City3,Address3,ZipCode3,PhoneNumber3,Department3,Role3,2016.11.05,858,Inactive
2
1,0,First0,Last0,40,1993.05.09,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2017.02.24,176,Active
2,7984,First1,Last1,50,1997.01.05,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2018.10.08,778,Inactive

Sample Output

Updated Users:1
Inserted Users:0

Explanation

There are 4 users in the database initially, and there are 2 users to compare.

- The date value "1993.05.23" is updated to "1993.05.09" in the first line. Add the record to the updated list.
- The user in the second line matches the user in the database, so no update or insertion occurs.

Sample Case 1

Sample Input For Custom Testing

4
1,0,First0,Last0,40,2019.01.26,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2018.11.01,637,Active
2,7984,First1,Last1,50,1996.08.22,email1@gmail.com,Female,Country1,City1,Address1,ZipCode1,PhoneNumber1,Department1,Role1,2015.02.14,846,Inactive
3,5968,First2,Last2,0,1989.08.24,email2@gmail.com,Male,Country2,City2,Address2,ZipCode2,PhoneNumber2,Department2,Role2,2016.09.17,508,Active
4,3952,First3,Last3,10,1994.07.14,email3@gmail.com,Female,Country3,City3,Address3,ZipCode3,PhoneNumber3,Department3,Role3,2021.07.02,974,Inactive
2
0,0,First0,Last0,40,2003.01.07,email0@gmail.com,Male,Country0,City0,Address0,ZipCode0,PhoneNumber0,Department0,Role0,2015.01.11,989,Active
0,9760,First15,Last15,10,1996.04.11,email15@gmail.com,Female,Country15,City15,Address15,ZipCode15,PhoneNumber15,Department15,Role15,2017.01.13,606,Inactive

Sample Output

Updated Users:0
Inserted Users:2

Explanation

The two zero ID user records are inserted. Add both to the inserted list.

*/

// Plantilla visible de UserManager. El modelo User está al final del archivo.
// class UserManager
// {
//     /*
//      * Complete the 'CompareUsers' function below.
//      *
//      * The function is expected to return two lists which are updated and inserted.
//      * The function accepts two lists usersListInDB and newUsersList as parameter.
//      */
//     public static List<User>[] compareUsers(List<User> usersListInDB, List<User> newUsersList)
//     {

//     }
// }

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Solution {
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

    private static User parseUser(String line) {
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

    private static List<User> readUsers(Scanner scanner) {
        int count = Integer.parseInt(scanner.nextLine().trim());
        List<User> users = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            users.add(parseUser(scanner.nextLine()));
        }
        return users;
    }

    private static List<User>[] run(Scanner scanner) {
        List<User> usersListInDB = readUsers(scanner);
        List<User> newUsersList = readUsers(scanner);
        List<User>[] result = UserManager.compareUsers(usersListInDB, newUsersList);
        System.out.println("Updated Users:" + result[0].size());
        System.out.println("Inserted Users:" + result[1].size());
        return result;
    }

    private static void sample(String name, String input, int expectedUpdated, int expectedInserted) {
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

    public static void main(String[] args) {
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
    private static void checkOriginalExample() {
        User original = namedUser(1, "User1");
        User unchanged = namedUser(2, "User2");
        User incoming = namedUser(1, "User4");
        User inserted = namedUser(0, "User5");
        List<User>[] result = UserManager.compareUsers(
                List.of(original, unchanged),
                List.of(incoming, inserted, namedUser(2, "User2")));
        if (!result[0].equals(List.of(original)) || !result[1].equals(List.of(inserted))) {
            throw new AssertionError("Original example failed");
        }
        if (UserManager.compareUsers(List.of(original), List.of(namedUser(1, "User1")))[0].size() != 0) {
            throw new AssertionError("Unchanged user must not be updated");
        }
        System.out.println("Original example: PASS");
    }

    private static User namedUser(int id, String name) {
        User user = new User();
        user.setId(id);
        user.setFirstName(name);
        return user;
    }

}

class UserManager {
    @SuppressWarnings("unchecked")
    public static List<User>[] compareUsers(List<User> usersListInDB, List<User> newUsersList) {
        // El ejemplo pide devolver el registro original si cambió algún dato.
        // Se ignoran los ID positivos desconocidos, caso sin regla en el enunciado.
        var usersById = indexUsers(usersListInDB);
        List<User> updated = new ArrayList<>();
        List<User> inserted = new ArrayList<>();

        newUsersList.forEach(user -> {
            if (user.getId() == 0) {
                inserted.add(user);
                return;
            }

            var stored = usersById.get(user.getId());
            if (stored != null && !stored.equals(user)) {
                updated.add(stored);
            }
        });

        return (List<User>[]) new List<?>[]{updated, inserted};
    }

    private static Map<Integer, User> indexUsers(List<User> users) {
        Map<Integer, User> indexed = new HashMap<>();
        users.forEach(user -> indexed.put(user.getId(), user));
        return indexed;
    }
}

class User {
    private int id;
    private String identityNumber;
    private String firstName;
    private String lastName;
    private int age;
    private LocalDate birthDate;
    private String email;
    private String gender;
    private String country;
    private String city;
    private String address;
    private String zipCode;
    private String phoneNumber;
    private String department;
    private String roles;
    private LocalDate joinDate;
    private double credit;
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public void setIdentityNumber(String identityNumber) {
        this.identityNumber = identityNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 3. Código añadido para la variante de igualdad por valor.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User other)) return false;

        return id == other.id
            && Objects.equals(identityNumber, other.identityNumber)
            && Objects.equals(firstName, other.firstName)
            && Objects.equals(lastName, other.lastName)
            && age == other.age
            && Objects.equals(birthDate, other.birthDate)
            && Objects.equals(email, other.email)
            && Objects.equals(gender, other.gender)
            && Objects.equals(country, other.country)
            && Objects.equals(city, other.city)
            && Objects.equals(address, other.address)
            && Objects.equals(zipCode, other.zipCode)
            && Objects.equals(phoneNumber, other.phoneNumber)
            && Objects.equals(department, other.department)
            && Objects.equals(roles, other.roles)
            && Objects.equals(joinDate, other.joinDate)
            && Double.compare(credit, other.credit) == 0
            && Objects.equals(status, other.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, identityNumber, firstName, lastName, age, birthDate,
            email, gender, country, city, address, zipCode, phoneNumber, department,
            roles, joinDate, credit, status);
    }

}
