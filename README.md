<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:007396,50:e76f00,100:5382a1&height=190&section=header&text=Java%20Polymorphism&fontSize=44&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Panduan%20dan%20Implementasi%20Object-Oriented%20Programming%20Lanjutan&descAlignY=58&descSize=16" width="100%" alt="Header Banner" />

<br />

![Java Version](https://img.shields.io/badge/Java-17%2B%20LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Paradigm](https://img.shields.io/badge/Paradigm-OOP-007396?style=for-the-badge&logo=java&logoColor=white)
![Concept](https://img.shields.io/badge/Topic-Polymorphism-F89820?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-2EA44F?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-6F42C1?style=for-the-badge)

</div>

---

## Deskripsi Proyek

Repositori ini berisi materi, studi kasus, dan implementasi kode mengenai konsep **Polymorphism** (Polimorfisme) pada bahasa pemrograman Java. Fokus utama pembahasan meliputi bagaimana satu *interface* atau *superclass* dapat merepresentasikan berbagai bentuk objek yang berbeda pada waktu kompilasi maupun waktu eksekusi.

---

## Daftar Isi

- [Konsep Dasar](#konsep-dasar)
- [Jenis-Jenis Polymorphism](#jenis-jenis-polymorphism)
- [Arsitektur Studi Kasus](#arsitektur-studi-kasus)
- [Struktur Direktori](#struktur-direktori)
- [Contoh Implementasi](#contoh-implementasi)
- [Cara Menjalankan Kode](#cara-menjalankan-kode)
- [Lisensi](#lisensi)

---

## Konsep Dasar

Polymorphism berasal dari bahasa Yunani yang berarti "banyak bentuk". Dalam konteks *Object-Oriented Programming* (OOP) di Java, polymorphism memungkinkan sebuah objek untuk berperilaku secara berbeda tergantung pada tipe referensi dan instansi objek aktualnya.

### Keuntungan Utama
- **Reusabilitas Kode**: Mengurangi duplikasi dengan memanfaatkan kontrak dari *superclass* atau *interface*.
- **Fleksibilitas & Skalabilitas**: Memudahkan penambahan tipe objek baru tanpa memodifikasi kode yang sudah ada (*Open/Closed Principle*).
- **Keterbacaan**: Menyederhanakan pengelolaan berbagai objek melalui satu tipe referensi umum.

---

## Jenis-Jenis Polymorphism

| Aspek | Compile-Time Polymorphism | Run-Time Polymorphism |
| :--- | :--- | :--- |
| **Badge** | ![Compile-Time](https://img.shields.io/badge/Static-Compile--Time-007396?style=flat-square) | ![Run-Time](https://img.shields.io/badge/Dynamic-Run--Time-E76F00?style=flat-square) |
| **Nama Lain** | Static Binding / Early Binding | Dynamic Binding / Late Binding |
| **Mekanisme** | Method Overloading | Method Overriding |
| **Waktu Resolusi** | Saat proses kompilasi (`javac`) | Saat program berjalan (`JVM`) |
| **Syarat Utama** | Nama method sama, parameter berbeda | Hubungan *Inheritance* (`extends` / `implements`) |
| **Performa** | Sedikit lebih cepat | Sedikit memiliki *overhead* saat *lookup* method |

---

## Arsitektur Studi Kasus

Berikut adalah diagram kelas (ter-render sebagai SVG di GitHub) untuk contoh implementasi sistem pembayaran:

```mermaid
classDiagram
    class PaymentMethod {
        <<interface>>
        +pay(double amount) void
    }
    class CreditCardPayment {
        -String cardNumber
        +pay(double amount) void
    }
    class BankTransferPayment {
        -String accountNumber
        +pay(double amount) void
    }
    class EWalletPayment {
        -String phoneNumber
        +pay(double amount) void
    }

    PaymentMethod <|.. CreditCardPayment
    PaymentMethod <|.. BankTransferPayment
    PaymentMethod <|.. EWalletPayment
```

---

## Struktur Direktori

<details open>
<summary><img src="https://api.iconify.design/lucide/folder-open.svg?color=%23f59e0b" width="16" height="16" align="center" alt="folder" /> <b>java-polymorphism/</b></summary>
<br />
<ul>
  <li>
    <details open>
      <summary><img src="https://api.iconify.design/lucide/folder-open.svg?color=%233b82f6" width="16" height="16" align="center" alt="folder" /> <b>src/</b></summary>
      <ul>
        <li>
          <details open>
            <summary><img src="https://api.iconify.design/lucide/folder-open.svg?color=%2306b6d4" width="16" height="16" align="center" alt="folder" /> <b>compiletime/</b></summary>
            <ul>
              <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23e76f00" width="15" height="15" align="center" alt="code" /> <code>Calculator.java</code></li>
            </ul>
          </details>
        </li>
        <li>
          <details open>
            <summary><img src="https://api.iconify.design/lucide/folder-open.svg?color=%2310b981" width="16" height="16" align="center" alt="folder" /> <b>runtime/</b></summary>
            <ul>
              <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23e76f00" width="15" height="15" align="center" alt="code" /> <code>PaymentMethod.java</code></li>
              <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23e76f00" width="15" height="15" align="center" alt="code" /> <code>CreditCardPayment.java</code></li>
              <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23e76f00" width="15" height="15" align="center" alt="code" /> <code>BankTransferPayment.java</code></li>
              <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23e76f00" width="15" height="15" align="center" alt="code" /> <code>EWalletPayment.java</code></li>
            </ul>
          </details>
        </li>
        <li><img src="https://api.iconify.design/lucide/code-2.svg?color=%23ef4444" width="15" height="15" align="center" alt="code" /> <code>Main.java</code></li>
      </ul>
    </details>
  </li>
  <li><img src="https://api.iconify.design/lucide/file-text.svg?color=%236b7280" width="15" height="15" align="center" alt="file" /> <code>.gitignore</code></li>
  <li><img src="https://api.iconify.design/lucide/file-text.svg?color=%238b5cf6" width="15" height="15" align="center" alt="file" /> <code>LICENSE</code></li>
  <li><img src="https://api.iconify.design/lucide/file-text.svg?color=%233b82f6" width="15" height="15" align="center" alt="file" /> <code>README.md</code></li>
</ul>
</details>

---

## Contoh Implementasi

### 1. Compile-Time Polymorphism (Method Overloading)

![Method Overloading](https://img.shields.io/badge/Technique-Method%20Overloading-007396?style=flat-square)

```java
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

### 2. Run-Time Polymorphism (Method Overriding)

![Method Overriding](https://img.shields.io/badge/Technique-Method%20Overriding-E76F00?style=flat-square)

```java
public interface PaymentMethod {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.printf("Memproses pembayaran kartu kredit sebesar Rp%.2f%n", amount);
    }
}

public class EWalletPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.printf("Memproses pembayaran e-wallet sebesar Rp%.2f%n", amount);
    }
}
```

### 3. Eksekusi pada Class Main

![Dynamic Method Dispatch](https://img.shields.io/badge/Feature-Dynamic%20Method%20Dispatch-2EA44F?style=flat-square)

```java
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<PaymentMethod> payments = List.of(
            new CreditCardPayment(),
            new EWalletPayment()
        );

        for (PaymentMethod method : payments) {
            method.pay(150000.0);
        }
    }
}
```

---

## Cara Menjalankan Kode

1. Pastikan **JDK 17** atau versi lebih baru sudah terpasang di sistem Anda.
   ```bash
   java -version
   ```
2. Kloning repositori ini.
   ```bash
   git clone [https://github.com/username/java-polymorphism.git](https://github.com/username/java-polymorphism.git)
   cd java-polymorphism
   ```
3. Kompilasi seluruh berkas sumber.
   ```bash
   javac -d out src/**/*.java src/*.java
   ```
4. Jalankan program utama.
   ```bash
   java -cp out Main
   ```

---

## Lisensi

Proyek ini dilisensikan di bawah [MIT License](LICENSE).

<div align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:007396,50:e76f00,100:5382a1&height=100&section=footer" width="100%" alt="Footer Banner" />
</div>