import org.example.C;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(PowerMockRunner.class)
@PrepareForTest(C.class)
public class CTestPowerMockitoTest {

    @Test
    public void testMockStaticM1() {

        PowerMockito.mockStatic(C.class);

        when(C.m1()).thenReturn(100);

        assertEquals(100, C.m1());
    }

    @Test
    public void testMockFinalM2() {
        C spyC = Mockito.spy(new C());
        Mockito.when(spyC.m2(5)).thenReturn(99);

        assertEquals(99, spyC.m2(5));
        assertEquals(36, spyC.m2(6));
    }
}
