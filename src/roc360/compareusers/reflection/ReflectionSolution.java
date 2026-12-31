package roc360.compareusers.reflection;

import roc360.compareusers.Examples;
import roc360.compareusers.User;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

public class ReflectionSolution {
    public static void main(String[] args) {
        new Examples(ReflectionSolution::compareUsers).run(args);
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

    // Cache the fields once and skip the ID, static fields and synthetic fields.
    private static final Field[] USER_FIELDS = Arrays.stream(User.class.getDeclaredFields())
        .filter(field -> !Modifier.isStatic(field.getModifiers()))
        .filter(field -> !field.isSynthetic() && !field.getName().equals("id"))
        .toArray(Field[]::new);

    static {
        for (Field field : USER_FIELDS) {
            field.setAccessible(true);
        }
    }

    private static boolean hasChanges(User stored, User incoming) {
        try {
            for (Field field : USER_FIELDS) {
                Object original = field.get(stored);
                Object modified = field.get(incoming);
                if (!Objects.equals(original, modified)) {
                    return true;
                }
            }
            return false;
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unable to compare user fields", e);
        }
    }
}
