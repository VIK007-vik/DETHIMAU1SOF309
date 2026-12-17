public class TinhPhiGuiXe {
    public int phiGuiXe(int soGio){
        if(soGio <= 0 || soGio > 24){
            throw new IllegalArgumentException("Số giờ phải nằm trong khoảng 0 đến 24");
        }
        if( soGio <=2){
            return 5000;
        }else if( soGio <=8){
            return 10000;
        }else{
            return 20000;
        }
    }
}
