import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ZenbakiaTest {
    
    @Test
    public void testbakoitiaAlaBikoitia() {
        assertEquals("Bikoitia", Zenbakia.bakoitiaAlaBikoitia(4));
    }
}