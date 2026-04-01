package bra.dwbk.aula3;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private List<User> db = new ArrayList<>();

    @Override
    public void add(User newUser) {
        db.add(newUser);
    }

    @Override
    public User find(String login) {
        List<User> result = db.stream().filter(user -> user.getLogin().equals(login)).toList();
        if (result.size() > 0)
            return result.get(0);
        return null;
    }

    @Override
    public boolean remove(String login) {
        User user = find(login);

        if (user != null) {
            db.remove(user);
            return true;
        }

        return false;
    }
}