package roc360.compareusers.equality;

import roc360.compareusers.Examples;
import roc360.compareusers.User;
import java.util.*;

public class EqualitySolution {
    public static void main(String[] args) {
        new Examples(EqualitySolution::compareUsers).run(args);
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
            if (stored != null && !new ValueUser(stored).equals(new ValueUser(user))) {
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

    // Keep value equality local to this solution so the starter model stays unchanged.
    private record ValueUser(User user) {
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof ValueUser other)) return false;

            return user.getId() == other.user.getId()
                && Objects.equals(user.getIdentityNumber(), other.user.getIdentityNumber())
                && Objects.equals(user.getFirstName(), other.user.getFirstName())
                && Objects.equals(user.getLastName(), other.user.getLastName())
                && user.getAge() == other.user.getAge()
                && Objects.equals(user.getBirthDate(), other.user.getBirthDate())
                && Objects.equals(user.getEmail(), other.user.getEmail())
                && Objects.equals(user.getGender(), other.user.getGender())
                && Objects.equals(user.getCountry(), other.user.getCountry())
                && Objects.equals(user.getCity(), other.user.getCity())
                && Objects.equals(user.getAddress(), other.user.getAddress())
                && Objects.equals(user.getZipCode(), other.user.getZipCode())
                && Objects.equals(user.getPhoneNumber(), other.user.getPhoneNumber())
                && Objects.equals(user.getDepartment(), other.user.getDepartment())
                && Objects.equals(user.getRoles(), other.user.getRoles())
                && Objects.equals(user.getJoinDate(), other.user.getJoinDate())
                && Double.compare(user.getCredit(), other.user.getCredit()) == 0
                && Objects.equals(user.getStatus(), other.user.getStatus());
        }

        @Override
        public int hashCode() {
            return Objects.hash(user.getId(), user.getIdentityNumber(), user.getFirstName(), user.getLastName(), user.getAge(), user.getBirthDate(),
                user.getEmail(), user.getGender(), user.getCountry(), user.getCity(), user.getAddress(), user.getZipCode(), user.getPhoneNumber(), user.getDepartment(),
                user.getRoles(), user.getJoinDate(), user.getCredit(), user.getStatus());
        }
    }
}
