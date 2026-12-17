import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    private NhanVienService nhanVienService;
    @BeforeEach
    public void setUp(){
        nhanVienService = new NhanVienService();
    }
    @Test
    public void HL_bien18(){
        NhanVien nv = new NhanVien("NV01","Thắng",18,10000000,"Tài chính");
        assertTrue(nhanVienService.themDoiTuong(nv));
    }
    @Test
    public void HL_bien19(){
        NhanVien nv = new NhanVien("NV01","Thắng",19,10000000,"Tài chính");
        assertTrue(nhanVienService.themDoiTuong(nv));
    }
    @Test
    public void HL_bien60(){
        NhanVien nv = new NhanVien("NV01","Thắng",60,10000000,"Tài chính");
        assertTrue(nhanVienService.themDoiTuong(nv));
    }
    @Test
    public void HL_bien59(){
        NhanVien nv = new NhanVien("NV01","Thắng",59,10000000,"Tài chính");
        assertTrue(nhanVienService.themDoiTuong(nv));
    }
    @Test
    public void KHL_bien17(){
        NhanVien nv = new NhanVien("NV01","Thắng",17,10000000,"Tài chính");
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.themDoiTuong(nv));
    }

}