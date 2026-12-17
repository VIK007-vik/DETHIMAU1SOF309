import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    public List<NhanVien> dsachNV = new ArrayList<>();
    public boolean themDoiTuong(NhanVien nv){
        if( nv == null ){
            throw new IllegalArgumentException("Đối tượng bài hát k đc để trống");
        }
        if(nv.getMaNV() == null || nv.getMaNV().trim().isEmpty() ||
        nv.getTen() == null || nv.getTen().trim().isEmpty() ||
        nv.getPhongBan() == null || nv.getPhongBan().trim().isEmpty()){
            throw new IllegalArgumentException("Các trường k đc để trống");
        }
        if(nv.getTuoi() < 18 || nv.getTuoi() > 60 ){
            throw new IllegalArgumentException("Tuổi phải nằm trong khoảng 18-60");
        }
        dsachNV.add(nv);
        return true;
    }
}
