package com.session15_bai5.store;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// Luu tru user trong bo nho (khong dung database)
@Component
public class UserStore {

    // key: username, value: password da ma hoa
    private Map<String, String> users = new HashMap<>();

    public boolean existsByUsername(String username) {
        return users.containsKey(username);
    }

    public void save(String username, String encodedPassword) {
        users.put(username, encodedPassword);
    }

    public String getEncodedPassword(String username) {
        return users.get(username);
    }
}
