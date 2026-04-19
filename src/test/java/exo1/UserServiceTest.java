package exo1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository);
    }

    @Test
    void getUserById_devraitRetournerUtilisateur() {
        long id = 1L;
        User fakeUser = new User(id, "Alice");
        when(userRepository.findUserById(id)).thenReturn(fakeUser);
        User result = userService.getUserById(id);

        assertNotNull(result);
        assertEquals("Alice", result.getName());

        verify(userRepository, times(1)).findUserById(id);
    }

    @Test
    void getUserById_idInexistant_retourneNull() {
        when(userRepository.findUserById(99L)).thenReturn(null);

        User result = userService.getUserById(99L);

        assertNull(result);
        verify(userRepository).findUserById(99L);
    }
}
