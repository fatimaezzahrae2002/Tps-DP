import org.example.I;
import org.junit.*;
import org.junit.runner.RunWith;
import org.mockito.*;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.mockito.AdditionalMatchers.gt;
import static org.mockito.AdditionalMatchers.leq;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class ITestMockitoTest {

    @Mock
    private I mockI;

    @Before
    public void setUp() {}

    // Valeur par défaut pour un int
    @Test
    public void testValeurParDefautInt() throws Exception {
        assertEquals(0, mockI.methodeInt());
    }

    // Retour successif + verify
    @Test
    public void testRetourSuccessifEtVerify() throws Exception {
        when(mockI.methodeInt()).thenReturn(1, 2, 3, 4);

        assertEquals(1, mockI.methodeInt());
        assertEquals(2, mockI.methodeInt());
        assertEquals(3, mockI.methodeInt());
        assertEquals(4, mockI.methodeInt());

        verify(mockI, times(4)).methodeInt();

        // Après épuisement, Mockito retourne la dernière valeur
        assertEquals(4, mockI.methodeInt());
    }

    // Méthode retournant une exception
    @Test(expected = Exception.class)
    public void testMethodeIntException() throws Exception {
        when(mockI.methodeInt()).thenThrow(new Exception("Exception mockée"));
        mockI.methodeInt();
    }

    // Méthode void retournant une exception
    @Test(expected = Exception.class)
    public void testMethodeVoidException() throws Exception {
        doThrow(new Exception("Erreur void")).when(mockI).methodeVoid();
        mockI.methodeVoid();
    }

    // Utilisation de paramètres simples
    @Test
    public void testMethodeParamValeursSpecifiques() {
        when(mockI.methodeParam(3)).thenReturn(3);
        when(mockI.methodeParam(5)).thenReturn(10);

        assertEquals(0, mockI.methodeParam(1));
        assertEquals(3, mockI.methodeParam(3));
        assertEquals(10, mockI.methodeParam(5));
    }

    // Matchers sur les entiers
    @Test
    public void testMatchersEntiers() {
        when(mockI.methodeParam(gt(10))).thenReturn(42);
        when(mockI.methodeParam(leq(10))).thenReturn(0);

        assertEquals(0, mockI.methodeParam(10));
        assertEquals(42, mockI.methodeParam(11));
    }

    // Matchers sur les listes
    @Test
    public void testMatchersArrayList() {

        // Cas générique d'abord
        when(mockI.methodeParamArrayList(any())).thenReturn(0);

        // Cas spécifique ensuite (null-safe)
        when(mockI.methodeParamArrayList(argThat(
                list -> list != null && (list.contains("42") || list.size() == 1)
        ))).thenReturn(42);

        ArrayList<String> l1 = new ArrayList<>();
        l1.add("42");

        ArrayList<String> l2 = new ArrayList<>();
        l2.add("test");

        ArrayList<String> l3 = new ArrayList<>();
        l3.add("a");
        l3.add("b");

        assertEquals(42, mockI.methodeParamArrayList(l1));
        assertEquals(42, mockI.methodeParamArrayList(l2));
        assertEquals(0, mockI.methodeParamArrayList(l3));
    }

}
