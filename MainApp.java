public class MainApp { 
    public static void main(String[] args) { 
        Employee emp = new Employee("Alice", 25, 5000.0); 
        emp.display();   
        emp.showSalary();  
    } 
}

/*
1. Apa Aja Kesalahannya?
- Konstruktor Person gak dipanggil langsung di Employee; Ini udah pake komposisi (bikin objek Person di dalam Employee).

- Kurung kurawal ilang di display() di kode awal; Udah bener di versi baru.

- Format angka desimal di new Employee("Alice", 25, 5.000); salah; Udah bener jadi 5000.0.

- Kurang titik koma ; di showSalary() kode awal; Udah diperbaiki di versi baru.

2. Employee Bisa Panggil Konstruktor Person?
    Udah bisa! Soalnya udah pake:

    person = new Person(n, a);

    Jadi pas Employee dibuat, otomatis Person juga kepanggil.

3. Bisa Cetak Nama, Umur, dan Gaji?
   Di display() udah manggil person.display();, jadi nama & umur langsung keluar dari Person.

    public void display() {  
        person.display(); // Nama & umur dari Person  
        System.out.println("Salary: " + salary); // Gaji  
    }  

    Semuanya bisa dicetak.

 */