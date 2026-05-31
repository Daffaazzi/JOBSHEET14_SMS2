package Percobaan;

public class BinaryTreeArrayMain08 {
    public static void main(String[] args) {

        BinaryTreeArray08 bta = new BinaryTreeArray08();

        Mahasiswa08 mhs1 = new Mahasiswa08("244160121", "Ali", "A", 3.57);
        Mahasiswa08 mhs2 = new Mahasiswa08("244160185", "Candra", "C", 3.41);
        Mahasiswa08 mhs3 = new Mahasiswa08("244160221", "Badar", "B", 3.75);
        Mahasiswa08 mhs4 = new Mahasiswa08("244160220", "Dewi", "B", 3.35);
        Mahasiswa08 mhs5 = new Mahasiswa08("244160131", "Devi", "A", 3.48);
        Mahasiswa08 mhs6 = new Mahasiswa08("244160205", "Ehsan", "D", 3.61);
        Mahasiswa08 mhs7 = new Mahasiswa08("244160170", "Fizi", "B", 3.86);

        Mahasiswa08[] dataMahasiswas = {mhs1, mhs2, mhs3, mhs4, mhs5, mhs6, mhs7, null, null, null};
        int idxLast = 6;
        bta.populateData(dataMahasiswas, idxLast);

        System.out.println("\nInorder Traversal Mahasiswa:");
        bta.traverseInOrder(0);

        System.out.println("\nPreOrder Traversal Mahasiswa:");
        bta.traversePreOrder(0);

        // TugasPraktikum 4 - Demo add() 
        System.out.println("\n--- TUGAS 4: Demo method add() ---");
        BinaryTreeArray08 bta2 = new BinaryTreeArray08();

        bta2.add(new Mahasiswa08("244160121", "Ali", "A", 3.57));
        bta2.add(new Mahasiswa08("244160185", "Candra", "C", 3.41));
        bta2.add(new Mahasiswa08("244160221", "Badar", "B", 3.75));
        bta2.add(new Mahasiswa08("244160220", "Dewi", "B", 3.35));
        bta2.add(new Mahasiswa08("244160131", "Devi", "A", 3.48));

        System.out.println("\nInorder Traversal setelah add():");
        bta2.traverseInOrder(0);

        System.out.println("\nPreOrder Traversal setelah add():");
        bta2.traversePreOrder(0);
    }
}