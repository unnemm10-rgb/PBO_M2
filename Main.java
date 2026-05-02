public class Main {
    public static void main(String[] args) {
        // Membuat objek Weapon
        Weapon pedangSakti = new Weapon();

        // Mengisi atribut
        pedangSakti.name = "Pedang Excalibur";
        pedangSakti.damage = 150;

        // Memanggil method untuk menampilkan senjata
        pedangSakti.showWeapon();
    }
}
