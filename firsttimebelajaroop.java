class Buku {
    String judul;
    String penulis;
    int tahun;

    void tampilkan(){
        System.out.println(judul + "-" + penulis + "( " + tahun + ") " );
        System.out.println();
    }
}

public class DemoOOP {
    public static void main(String[] args) {
    Buku buku1 = new Buku();
    buku1.judul = "laskar pelangi";
    buku1.penulis = "andrea hirata";
    buku1.tahun = 2005;
    buku1.tampilkan();

    Buku buku2 = new Buku();
    buku2.judul = "Bumi";
    buku2.penulis = "tere liye";
    buku2.tahun = 2014;
    buku2.tampilkan();
    
    Buku buku3 = new Buku();
    buku3.judul = "sesendok gula";
    buku3.penulis = "abizar";
    buku3.tahun = 2008;
    buku3.tampilkan();

    Buku buku4 = new Buku();
    buku4.judul = "semangkok mie ayam";
    buku4.penulis = "belum di ketauhi";
    buku4.tahun = 2025;
    buku4.tampilkan();






    }
}
