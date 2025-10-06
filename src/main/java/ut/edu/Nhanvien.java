package ut.edu;

 abstract class Nhanvien {
    protected  String maso;
    protected  String hoten;
    protected  double luongCB;
    protected ITienThuong phuongthucTinhThuong;
    public Nhanvien(){}
    public Nhanvien(String maso, String hoten, double luongCB){
        this.maso= maso;
        this.hoten=hoten;
        this.luongCB = luongCB;

    }

    @Override
    public String toString() {
        return "Nhanvien{" +
                "luongCB=" + luongCB +
                ", hoten='" + hoten + '\'' +
                ", maso='" + maso + '\'' +
                '}';
    }
    public double getTienthuong(){
        return luongCB;
    }

    public String getMaso() {
        return maso;
    }

    public ITienThuong getPhuongthucTinhThuong() {
        return phuongthucTinhThuong;
    }

    public double getLuongCB() {
        return luongCB;
    }

    public String getHoten() {
        return hoten;
    }

    public void setMaso(String maso) {
        this.maso = maso;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public void setLuongCB(double luongCB) {
        this.luongCB = luongCB;
    }
}