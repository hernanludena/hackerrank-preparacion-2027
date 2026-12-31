package roc360.compareusers.lists;

import roc360.compareusers.Examples;
import roc360.compareusers.User;
import java.util.*;

public class ListComparisonSolution {
    public static void main(String[] args) {
        new Examples(ListComparisonSolution::compareUsers).run(args);
    }

    @SuppressWarnings("unchecked")
    public static List<User>[] compareUsers(List<User> usersListInDB, List<User> newUsersList) {
        // Return the original stored record when an attribute changes.
        // Ignore unknown positive IDs because the statement leaves this case unspecified.
        var usersById = indexUsers(usersListInDB);
        List<User> updated = new ArrayList<>();
        List<User> inserted = new ArrayList<>();

        newUsersList.forEach(user -> {
            if (user.getId() == 0) {
                inserted.add(user);
                return;
            }

            var stored = usersById.get(user.getId());
            if (stored != null && hasChanges(stored, user)) {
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

    private static boolean hasChanges(User stored, User incoming) {
        return !attributes(stored).equals(attributes(incoming));
    }

    // Compare all 17 attributes in the same order.
    // Arrays.asList accepts null values. The map already matched the ID.
    private static List<Object> attributes(User u) {
        return Arrays.asList(
            u.getIdentityNumber(), u.getFirstName(),
            u.getLastName(), u.getAge(), u.getBirthDate(),
            u.getEmail(), u.getGender(), u.getCountry(),
            u.getCity(), u.getAddress(), u.getZipCode(),
            u.getPhoneNumber(), u.getDepartment(), u.getRoles(),
            u.getJoinDate(), u.getCredit(), u.getStatus()
        );
    }
}
