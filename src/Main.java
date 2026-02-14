//1. Zaproponuj temat, który nadawałby się na utworzenie klasy (z wyjątkiem: Osoba, Pracownik, Auto). Utwórz klasę posiadającą przynajmniej 6 pól różnego typu.
//2. Do klasy utwórz przynajmniej 3 konstruktory.
//3. Skróć zapis przynajmniej jednego konstruktora by wywoływał inny konstruktor przez this().
//4. Utwórz metody dostępowe (getter, setter) dla pól klasy.
//5.  Utwórz 6 obiektów, wywołując różne konstruktory (nie zawsze znamy wartości pól obiektów w momencie ich tworzenia).
//6,  Ustaw za pomocą settera wartości pól, które nie były znane w momencie wywoływania konstruktora.
//7. Utwórz zmienną, która przyjmie wartość przechowywaną przez pole obiektu.

public class Main {
    public static void main(String[] args) {
        Appointment a1 = new Appointment();
        Appointment a2 = new Appointment(1, "Jan Kowalski", "Dr Nowak");
        Appointment a3 = new Appointment(2, "Anna Nowak", "Dr Lis",
                "2026-02-20 10:00", 200.0, true);

        Appointment a4 = new Appointment();
        Appointment a5 = new Appointment(3, "Piotr Zielinski", "Dr Adamski");
        Appointment a6 = new Appointment(4, "Maria Kaczmarek", "Dr Pawlak",
                "2026-02-21 12:30", 180.0, false);

        a1.setId(5);
        a1.setPatientName("Karol Wiśniewski");
        a1.setDoctorName("Dr Mazur");
        a1.setVisitDate("2026-02-22 09:00");
        a1.setPrice(150.0);
        a1.setConfirmed(true);

        a4.setId(6);
        a4.setPatientName("Ola Wójcik");
        a4.setDoctorName("Dr Lewandowski");
        a4.setPrice(220.0);

        String patientFromObject = a3.getPatientName();

        System.out.println("Pacjent wizyty a3: " + patientFromObject);

    }
}