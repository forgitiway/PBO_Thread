public class Bahan {
    private int id;
    private String namaBahan;
    private int stok;
    private String satuan;

    public Bahan(int id, String namaBahan, int stok, String satuan) {
        this.id = id;
        this.namaBahan = namaBahan;
        this.stok = stok;
        this.satuan = satuan;
    }

    public int getId() {
        return id;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getStok() {
        return stok;
    }

    public String getSatuan() {
        return satuan;
    }
}