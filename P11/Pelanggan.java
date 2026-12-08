// SUBCLASS dari Orang
public class Pelanggan extends Orang {
    private boolean member;

    public Pelanggan(String nama, String noHp, boolean member) {
        super(nama, noHp);      // exception dari Orang ikut terlempar ke pemanggil
        this.member = member;
    }

    public boolean isMember() { return member; }

    @Override
    public String info() {
        return super.info() + (member ? " [MEMBER]" : " [UMUM]");
    }
}
