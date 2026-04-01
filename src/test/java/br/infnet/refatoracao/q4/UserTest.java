package br.infnet.refatoracao.q4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserTest {

    @Test
    void shouldAddAddressWithoutExposingMutableList() {
        User user = new User("Rafael", "rafael@example.com");
        user.addAddress(new Address("Rua A", "Rio de Janeiro", "20000-000"));

        assertEquals(1, user.getAddresses().size());
        assertThrows(UnsupportedOperationException.class, () -> user.getAddresses().clear());
    }
}
