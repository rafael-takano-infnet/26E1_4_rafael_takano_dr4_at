package br.infnet.refatoracao.q4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class User {
    private final String name;
    private final String email;
    private final List<Address> addresses = new ArrayList<>();

    public User(String name, String email) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.email = Objects.requireNonNull(email, "email must not be null");
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Address> getAddresses() {
        return Collections.unmodifiableList(addresses);
    }

    public void addAddress(Address address) {
        addresses.add(Objects.requireNonNull(address, "address must not be null"));
    }
}
