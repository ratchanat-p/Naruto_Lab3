# Team Workflow – Naruto_Lab3

## สมาชิกในทีม
| ชื่อ-นามสกุล | รหัสนักศึกษา | Branch | บทบาท |
|---|---|---|---|
| อนุชา ประมาระตา | 673380607-6 | `Anucha_6076` | 🔴 Tester – เขียน test |
| รัชนาท ประเสริฐศิลป์ | 673380600-0 | `Ratchanat_6000` | 🟢 Developer – เขียนโค้ดให้ test ผ่าน |
| เกียรติพงษ์ เผดิมศักดิ์ | 673380433-3 | `Kiattiphong_4333` | 🔵 Refactorer – ปรับปรุงโค้ด |

## กระบวนการทำงาน (Test-Driven Development)
ทีมแบ่งงานตาม 3 ขั้นของ TDD และส่งงานต่อกันเป็นรอบ ๆ

```mermaid
flowchart LR
    A[🔴 Tester<br>เขียน test ที่ล้ม] --> B[🟢 Developer<br>เขียนโค้ดให้ test ผ่าน]
    B --> C[🔵 Refactorer<br>ปรับโค้ด test ยังผ่าน]
    C --> A
```

| รอบ | สิ่งที่ทดสอบ | ผลที่คาดหวัง |
|---|---|---|
| 1 | เลขธรรมดา | `convert(1)` → `"1"` |
| 2 | หาร 3 ลงตัว | `convert(3)` → `"Fizz"` |
| 3 | หาร 5 ลงตัว | `convert(5)` → `"Buzz"` |
| 4 | หารทั้ง 3 และ 5 ลงตัว | `convert(15)` → `"FizzBuzz"` |

## กติกาการใช้ Git
1. ทุกคนทำงานบน **branch ของตัวเองเท่านั้น** ห้ามแก้บน main โดยตรง
2. **ก่อนเริ่มงานทุกครั้ง** ต้องดึงงานล่าสุดจาก main
   ```bash
   git switch main
   git pull
   git switch <branch ตัวเอง>
   git merge main
   ```
3. **ก่อน merge เข้า main** ต้องรัน test ให้ผ่านทั้งหมด (ยกเว้นขั้น Red ที่ตั้งใจให้ test ใหม่ล้ม)
4. Merge เข้า main ผ่าน **Pull Request** บน GitHub แล้วแจ้งคนถัดไปในกลุ่มแชต
5. Source code และ test ทั้งหมดเก็บไว้ในโฟลเดอร์ `Project/`

## รูปแบบ Commit Message
ขึ้นต้นด้วยขั้นของ TDD เพื่อให้ดู history ได้ชัดเจน
- `Red: add test for Fizz`
- `Green: make Fizz test pass`
- `Refactor: rename variables in FizzBuzz`

## การจัดการ Conflict
เมื่อ merge แล้วเกิด conflict สมาชิกจะนัดแก้ไขร่วมกัน ตกลงกันว่าจะเก็บโค้ดส่วนไหน แล้ว commit และรัน test ให้ผ่านก่อน merge เข้า main
