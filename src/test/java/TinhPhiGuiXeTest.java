import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhPhiGuiXeTest {
    private TinhPhiGuiXe tinhPhiGuiXe;
    @BeforeEach
    public void setUp(){
        tinhPhiGuiXe = new TinhPhiGuiXe();
    }

    @Test
    public void HL_bien1(){
        int thucTe = tinhPhiGuiXe.phiGuiXe(1);
        int mongMuon = 5000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien2(){
        int thucTe = tinhPhiGuiXe.phiGuiXe(2);
        int mongMuon = 5000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien24(){
        int thucTe = tinhPhiGuiXe.phiGuiXe(24);
        int mongMuon = 20000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien23(){
        int thucTe = tinhPhiGuiXe.phiGuiXe(23);
        int mongMuon = 20000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void KHL_bien25(){
        assertThrows(IllegalArgumentException.class, () -> tinhPhiGuiXe.phiGuiXe(25));
    }
}