# 🏦 Universal Web Service -- SOAP Provider

### Java 17 • Spring Boot 3 • SOAP • PostgreSQL • Liquibase • MapStruct

Ushbu loyiha test topshirig'i asosida ishlab chiqilgan bo'lib,\
SOAP orqali quyidagi funksiyalarni taqdim etadi:

- **GetInformation** --- mijoz haqidagi ma'lumot va limitni qaytaradi\
- **PerformTransaction** --- to'lovni amalga oshiradi (TOP-UP)

Loyiha SOLID, KISS, DRY prinsiplari asosida qurilgan.

------------------------------------------------------------------------

# 📚 Mundarija

- Texnologiyalar
- Arxitektura
- Loyihani ishga tushirish
- Database Migrations (Liquibase)
- SOAP Endpointlar
- Biznes Logika
- Validation
- Valid Wallet Numbers (Luhn)
- Qo'shimcha Izohlar
- Author

------------------------------------------------------------------------

# 🛠 Texnologiyalar

Texnologiya Versiya
  ------------------ ----------------
Java 17
Spring Boot 3.4.x
Spring-WS (SOAP)   4.x
JAXB 4.x
PostgreSQL 14+
Liquibase YAML changelog
MapStruct 1.5.x
Maven 3.x

------------------------------------------------------------------------

# 🏗 Arxitektura

    config/                 → SOAP konfiguratsiyasi
    controller/             → SOAP endpointlar (@Endpoint)
    dto/                    → WSDL/JAXB DTO’lari
    entity/                 → JPA entitilari
    exception/              → Xatoliklar (BusinessException, ErrorCode)
    mapper/                 → MapStruct mappers
    repository/             → Spring Data JPA
    service/                → Interfeyslar
    service/impl/           → Biznes logika
    util/                   → Helper funksiyalar
    db/changelog/           → Liquibase YAML migratsiyalar

------------------------------------------------------------------------

# 🚀 Loyihani ishga tushirish

## 1️⃣ PostgreSQL DB yaratish

``` sql
CREATE DATABASE universal_ws;
```

## 2️⃣ application.yml sozlash

``` yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/universal_ws
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true

server:
  port: 8080
```

## 3️⃣ Run

``` bash
mvn clean package
java -jar target/universal-web-service.jar
```

SOAP endpoint manzili:

    http://localhost:8080/ws

------------------------------------------------------------------------

# 🗄 Database Migrations (Liquibase)

    db/changelog/
     ├── 00001-wallet-create.yml
     ├── 00002-wallet-limit-create.yml
     ├── 00003-payment-transaction-create.yml
     └── 00004-insert-wallets.yml

------------------------------------------------------------------------

# 📡 SOAP Endpointlar

Namespace:

    http://uws.provider.com/

URL:

    POST http://localhost:8080/ws

------------------------------------------------------------------------

## 🟦 GetInformation --- Request misol

``` xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
  <soapenv:Body>
    <uws:GetInformationArguments xmlns:uws="http://uws.provider.com/">
      <username>user</username>
      <password>pwd</password>
      <parameters>
        <paramKey>client_id</paramKey>
        <paramValue>634247</paramValue>
      </parameters>
      <serviceId>3</serviceId>
    </uws:GetInformationArguments>
  </soapenv:Body>
</soapenv:Envelope>
```

------------------------------------------------------------------------

## 🟩 PerformTransaction --- Request misol

``` xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
  <soapenv:Body>
    <uws:PerformTransactionArguments xmlns:uws="http://uws.provider.com/">
      <username>user</username>
      <password>pwd</password>
      <amount>150000</amount>

      <parameters>
        <paramKey>wallet</paramKey>
        <paramValue>9990000000000003</paramValue>
      </parameters>

      <serviceId>1</serviceId>
      <transactionId>437</transactionId>
      <transactionTime>2025-01-01T12:00:00</transactionTime>
    </uws:PerformTransactionArguments>
  </soapenv:Body>
</soapenv:Envelope>
```

# 📡 SOAP Endpointlar

Namespace:
http://uws.provider.com/

URL:
POST http://localhost:8080/ws

------------------------------------------------------------------------

# 📮 POSTMAN orqali SOAP yuborish (MUHIM)

SOAP requestni POSTMAN’dan jo‘natish uchun required bo‘lgan headers:

## 🔹 Required Headers
| Key          | Value                      | Majburiy |
|--------------|----------------------------|----------|
| Content-Type | text/xml;charset=UTF-8     | YES      |
| SOAPAction   | "" (bo‘sh bo‘lsa ham bo‘ladi) | NO (optional) |

## 🔹 Body:
- Body → **raw**
- Format → **XML**



------------------------------------------------------------------------

# 🧠 Biznes Logika

## 🟦 GetInformation

- credential tekshiriladi\
- wallet client/phone/walletNumber orqali topiladi\
- oxirgi limit qaytariladi\
- responseda: balance, limit, owner, timestamp

## 🟩 PerformTransaction

- credential tekshiriladi\
- wallet topiladi\
- amount \<= limit\
- balans oshiriladi (TOP-UP)\
- transaction saqlanadi\
- responseda: providerTrnId, balance, date, traffic(25600)

❗ Duplicate transaction check TALAB QILINMAGAN.

------------------------------------------------------------------------

# 🔐 Validation

- Phone → regex\
- Wallet → regex + Luhn\
- Spring Validation → @NotNull ...\
- SOAP Fault → standard format

------------------------------------------------------------------------

# 💳 Valid Wallet Numbers (Luhn)

    9990000000000003
    9990000000000011
    9990000000000029
    9990000000000037
    9990000000000045
    9990000000000052
    9990000000000060
    9990000000000078


------------------------------------------------------------------------

# 📝 Qo'shimcha Izohlar

- `providerTrnId` taskda qanday generatsiya bo'lishi yozilmagan →
  random long ishlatilgan\
- Traffic parametri real emas → static 25600\
- Limit sarflanmaydi (taskda so'ralmagan)\
- serviceId bo'yicha alohida logika talab qilinmagan

------------------------------------------------------------------------

# 👨‍💻 Author

**Saidafzalxon**\
Backend Java Developer\
Telegram: @Saidafzalxon_Doniyorov
