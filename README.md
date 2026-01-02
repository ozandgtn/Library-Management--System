# 📚 Library Management System (Kütüphane Yönetim Sistemi)

Bu proje, Java ve Spring Boot kullanılarak geliştirilmiş, modern **Katmanlı Mimari (Layered Architecture)** yapısına sahip bir REST API projesidir.

## 🚀 Kullanılan Teknolojiler

* **Java 17** - Programlama dili.
* **Spring Boot 3.x** - Backend framework'ü.
* **Spring Data JPA (Hibernate)** - Veritabanı ve ORM işlemleri.
* **MySQL** - İlişkisel veritabanı.
* **Maven** - Proje ve bağımlılık yönetimi.
* **OpenAPI (Swagger UI)** - API dokümantasyonu ve testi.

## 🛠️ Mimari ve Teknik Özellikler

Proje,  endüstri standartlarına uygun olarak **Controller -> Service -> Repository** katmanları şeklinde tasarlanmıştır.

* **Katmanlı Mimari:** İş mantığı (Business) ve veri erişimi (DataAccess) birbirinden izole edilmiştir.
* **Constructor Injection:** Bağımlılık yönetimi için modern Spring yaklaşımı kullanılmıştır (Loose Coupling).
* **DTO Pattern:** Ödünç verme (Loan) işlemlerinde, Entity'i doğrudan dışarı açmak yerine `LoanRequest` veri transfer nesnesi kullanılarak güvenlik sağlanmıştır.
* **ORM İlişkileri:** Kitap ve Üye arasındaki bağlantı, Java tarafında JPA `@ManyToOne` ilişkileriyle yönetilmektedir.

### 🧱 Veritabanı Varlıkları ve İlişkileri (Entities)

Proje veritabanı tasarımı, gerçek bir kütüphane operasyonunu simüle edecek şekilde 3 temel yapı üzerine kurulmuştur:

* **1. Book :** Kütüphanenin envanteridir. Kitap adı, yazarı, basım yılı gibi **statik** veriler burada tutulur.
* **2. Member :** Kütüphaneden hizmet alan kullanıcılardır. İsim, e-posta ve telefon gibi iletişim bilgileri burada saklanır.
* **3. Loan (Ödünç İşlemi):** Sistemin beyni ve **karar mekanizmasıdır.**
    * **Görevi:** "Hangi kitap, kimde ve ne zaman alındı?" sorusunun cevabını tutar. Veritabanında `book_id` ve `member_id` üzerinden ilişki kurarak (Foreign Key) veri bütünlüğünü sağlar.

## 🧪 API Kullanım Örnekleri (JSON)

Test ederken aşağıdaki JSON formatlarını kullanabilirsiniz.

### 1. Kitap Ekleme (POST)
**Endpoint:** `/api/books`

```json
{
  "title": "Sefiller",
  "author": "Victor Hugo",
  "barcodeNo": "978975",
  "publicationYear": 1862
}
```
### 2. Üye Ekleme (POST)
**Endpoint:** `/api/members`

```JSON
{
  "firstName": "Ozan",
  "lastName": "Alp",
  "email": "ozan@test.com",
  "phoneNumber": "0532-999-9999"
}
```
###3. Ödünç Verme (POST)
**Endpoint:** `/api/loans`

```JSON
{
  "bookId": 1,
  "memberId": 1
}
```

(Not: bookId ve memberId veritabanında kayıtlı olmalıdır.)
###⚙️ Kurulum
* **Projeyi indirin.
* **MySQL'de library isminde bir database oluşturun.
* **application.properties dosyasındaki veritabanı şifrenizi güncelleyin.
* **Projeyi çalıştırın. Tablolar otomatik oluşacaktır.

###📖 Canlı Dokümantasyon
* **Tüm API uçlarını görmek ve test etmek için tarayıcıdan şuraya gidin:
* **http://localhost:8080/swagger-ui/index.html


###Geliştirici: Ozan Alp Dağıtan