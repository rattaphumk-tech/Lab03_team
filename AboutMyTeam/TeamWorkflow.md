# Team Workflow

## สมาชิกในทีม

| ลำดับ | ชื่อ | Branch | หน้าที่ |
|---|---|---|---|
| 1 | Rattaphum Kerdprajeen | `Rattaphum_0057` | หัวหน้าทีม / ดูแล Repository, โครงสร้างคลาส `FizzBuzz`, กฎตัวเลขปกติ, ทดสอบผลลัพธ์ 1–100 และ Refactor รอบสุดท้าย |
| 2 | Thanakit Lakonpol | `Thanakit_2690` | กฎ **Fizz** – ผลคูณของ 3 แสดง `Fizz` |
| 3 | Noppavit Wongprasert | `Noppavit_2666` | กฎ **Buzz** – ผลคูณของ 5 แสดง `Buzz` |
| 4 | Kongpob Chokviriya | `Kongpob_0305` | กฎ **FizzBuzz** – ผลคูณของทั้ง 3 และ 5 แสดง `FizzBuzz` |

## การแบ่งงาน

แบ่งงานตาม "กฎ" ของโจทย์ โดยแต่ละคนรับผิดชอบ 1 TDD cycle (Red → Green → Refactor) ของตัวเอง
และเขียน Unit test ของตัวเองแยกไฟล์ใน Folder `Project` เพื่อลดการชนกันของไฟล์

| ลำดับ | ผู้รับผิดชอบ | Test (Red) | Code (Green) | สถานะ |
|---|---|---|---|---|
| 1 | Rattaphum_0057 | `NumberRuleTest` – 1, 2, 4 แสดงเป็นตัวเลข | สร้างคลาส `FizzBuzz` เมธอด `convert()` และ `generate()` | ✅ เสร็จแล้ว |
| 2 | Thanakit_2690 | `FizzRuleTest` – 3, 6, 9 แสดง `Fizz` | เพิ่มเงื่อนไข `number % 3 == 0` | ✅ เสร็จแล้ว |
| 3 | Noppavit_2666 | `BuzzRuleTest` – 5, 10, 20 แสดง `Buzz` | เพิ่มเงื่อนไข `number % 5 == 0` | ✅ เสร็จแล้ว |
| 4 | Kongpob_0305 | `FizzBuzzRuleTest` – 15, 30, 45 แสดง `FizzBuzz` | เพิ่มเงื่อนไข `number % 15 == 0` (ต้องอยู่ก่อน Fizz/Buzz) | ✅ เสร็จแล้ว |
| 5 | Rattaphum_0057 | `GenerateTest` – ผลลัพธ์ 1–100 ครบ 100 ตัวและถูกต้อง | Refactor + ตรวจสอบงานรวม | ✅ เสร็จแล้ว |

## กระบวนการทำงานร่วมกัน

```mermaid
flowchart LR
    A["Clone / Pull main"] --> B["Checkout branch ของตัวเอง"]
    B --> C["RED: เขียน Test ที่ยังไม่ผ่าน"]
    C --> D["GREEN: เขียนโค้ดให้ Test ผ่าน"]
    D --> E["REFACTOR: ปรับโค้ด Test ยังผ่าน"]
    E --> F["Pull main ล่าสุด + แก้ Conflict"]
    F --> G["Push branch + เปิด Pull Request"]
    G --> H["Merge เข้า main"]
    H --> A
```

1. **Clone** Team repository และตั้งค่า `git config user.name` / `user.email` ให้ตรงกับบัญชี GitHub ของตัวเอง
2. **ทำงานบน Branch ของตัวเองเท่านั้น** (ชื่อจริง_รหัส 4 ตัวท้าย) ห้าม commit ลง `main` โดยตรง
3. ทำตามลำดับ TDD
   - **Red** – เขียน Test ก่อน แล้วรันให้เห็นว่า fail → commit `test: ...`
   - **Green** – เขียนโค้ดน้อยที่สุดให้ Test ผ่าน → commit `feat: ...`
   - **Refactor** – ปรับปรุงโค้ดโดย Test ทั้งหมดยังผ่าน → commit `refactor: ...` (ถ้ามี)
4. เพิ่มข้อมูลของตัวเองต่อท้ายไฟล์ `About_Author.md` (copy จาก `Startfile.txt` ในกิจกรรมที่ 3.1)
5. ก่อน Merge ให้ `git pull origin main` เข้า Branch ตัวเองก่อนเสมอ แล้วรัน Test ทั้งหมดให้ผ่าน
6. Push Branch ขึ้น GitHub แล้วเปิด **Pull Request** เข้า `main` ให้สมาชิกอีกคนตรวจ แล้วจึง Merge
7. Merge ตามลำดับ **Fizz → Buzz → FizzBuzz** เพื่อลด Conflict ในเมธอด `convert()`
8. Source code ทั้งหมดเก็บไว้ใน Folder `Project`

## Commit message convention

| Prefix | ใช้เมื่อ |
|---|---|
| `test:` | เพิ่ม/แก้ Unit test |
| `feat:` | เพิ่มความสามารถใหม่ของโปรแกรม |
| `refactor:` | ปรับโครงสร้างโค้ดโดยพฤติกรรมไม่เปลี่ยน |
| `docs:` | แก้เอกสาร (README, TeamWorkflow, About_Author) |

## การแก้ Conflict

- **`FizzBuzz.java`** – เมธอด `convert()` ต้องมีลำดับเงื่อนไขดังนี้ (ตรวจผลคูณของ 15 ก่อนเสมอ)

  ```java
  public String convert(int number) {
      if (number % 15 == 0) return "FizzBuzz";
      if (number % 3 == 0) return "Fizz";
      if (number % 5 == 0) return "Buzz";
      return String.valueOf(number);
  }
  ```

- **`About_Author.md`** – เก็บข้อมูลของ **ทุกคน** ไว้ (ลบแค่เครื่องหมาย `<<<<<<<`, `=======`, `>>>>>>>`)
- หลังแก้ Conflict ให้รัน Test ทั้งหมดให้ผ่านก่อน commit และแจ้งเพื่อนในกลุ่มทุกครั้ง
