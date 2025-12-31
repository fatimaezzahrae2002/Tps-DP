import org.example.A;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class ATestMockitoTest {

    @Test
    public void testSpyComportementNormalEtVerify() {

        // Création du spy
        A spyA = spy(new A());

        // Appels réels
        int r1 = spyA.m1();
        int r2 = spyA.m2(5);

        // Vérification du comportement réel
        assertEquals(42, r1);
        assertEquals(25, r2);

        // Vérification des appels
        verify(spyA, times(1)).m1();
        verify(spyA, times(1)).m2(5);
    }

    @Test
    public void testMockPartielM2() {

        A spyA = spy(new A());

        // Mock partiel
        doReturn(0).when(spyA).m2(42);

        assertEquals(4, spyA.m2(2));     // comportement réel
        assertEquals(0, spyA.m2(42));    // comportement mocké
        assertEquals(9, spyA.m2(3));     // réel

        verify(spyA).m2(42);
    }
}
