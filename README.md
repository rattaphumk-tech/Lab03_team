# FizzBuzz TDD Team Project

Lab#3 – Configuration Management using Git (กิจกรรมที่ 3.3: Working with collaborators)
วิชา CP353004 Software Engineering ปีการศึกษา 2/2569

## เกี่ยวกับโครงการ

พัฒนาโปรแกรม **FizzBuzz** ด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5**
โปรแกรมแสดงตัวเลข 1–100 โดยมีเงื่อนไขดังนี้

| เงื่อนไข | ผลลัพธ์ |
|---|---|
| เป็นผลคูณของ 3 | `Fizz` |
| เป็นผลคูณของ 5 | `Buzz` |
| เป็นผลคูณของทั้ง 3 และ 5 | `FizzBuzz` |
| กรณีอื่น ๆ | ตัวเลขนั้น |

ตัวอย่าง: `1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, 16, ...`

## สมาชิกและหน้าที่

| ลำดับ | Branch | หน้าที่ (TDD cycle) | ไฟล์ |
|---|---|---|---|
| 1 | `Rattaphum_0057` | โครงสร้าง `FizzBuzz` + กฎตัวเลขปกติ, ทดสอบผลลัพธ์ 1–100, ดูแล Repository | `FizzBuzz.java`, `NumberRuleTest.java`, `GenerateTest.java` |
| 2 | `Thanakit_2690` | กฎ **Fizz** (ผลคูณของ 3) | `FizzRuleTest.java` |
| 3 | `Noppavit_2666` | กฎ **Buzz** (ผลคูณของ 5) | `BuzzRuleTest.java` |
| 4 | `Kongpob_0305` | กฎ **FizzBuzz** (ผลคูณของ 3 และ 5) | `FizzBuzzRuleTest.java` |

รายละเอียดขั้นตอนการทำงานร่วมกันอยู่ที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)

## โครงสร้าง Repository

```
Lab03_team/
├── README.md
├── About_Author.md          ข้อมูลผู้เขียน (สมาชิกแต่ละคนเพิ่มส่วนของตัวเอง)
├── AboutMyTeam/
│   └── TeamWorkflow.md      สมาชิก หน้าที่ และกระบวนการทำงานของทีม
└── Project/                 Source code และ Unit test ทั้งหมด
    ├── FizzBuzz.java
    └── *Test.java
```

## วิธีรันโปรแกรมและ Unit test

ต้องมี JDK 11 ขึ้นไป และดาวน์โหลด
[junit-platform-console-standalone-1.10.2.jar](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar)
มาไว้ในโฟลเดอร์ `Project`

```bash
cd Project

# compile
javac -cp junit-platform-console-standalone-1.10.2.jar -d out *.java

# run unit tests
java -jar junit-platform-console-standalone-1.10.2.jar -cp out --scan-classpath

# run program (แสดงผล 1-100)
java -cp out FizzBuzz
```

> ใช้ IDE (IntelliJ IDEA / VS Code / Eclipse) ก็ได้ โดยเพิ่ม JUnit 5 เข้า classpath แล้วกด Run test
