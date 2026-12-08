// SUBCLASS dari Orang (single inheritance), menambah atribut sendiri
public class Pelanggan extends Orang {
    private boolean member;

    public Pelanggan(String nama, String noHp, boolean member) {
        super(nama, noHp);          // memanggil constructor superclass
        this.member = member;
    }

    public boolean isMember() { return member; }

    @Override
    public String info() {          // method overriding
        return super.info() + (member ? " [MEMBER]" : " [UMUM]");
    }
}
