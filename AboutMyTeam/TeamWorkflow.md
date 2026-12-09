# Team Workflow – Naruto_Lab3

## สมาชิกในทีม
| ชื่อ-นามสกุล | รหัสนักศึกษา | Branch |
|---|---|---|
| อนุชา ประมาระตา | 673380607-6 | `Anucha_6076` |
| รัชนาท ประเสริฐศิลป์ | 673380600-0 | `Ratchanat_6000` |
| เกียรติพงษ์ เผดิมศักดิ์ | 673380433-3 | `Kiattiphong_4333` |

## กระบวนการทำงาน (Test-Driven Development)
ทีมทำงานเป็นรอบ ๆ แต่ละรอบผ่าน 3 ขั้นของ TDD ตามลำดับ และ**สลับบทบาทกันทุกรอบ** เพื่อให้สมาชิกทุกคนได้ฝึกครบทั้ง 3 ขั้น

```mermaid
flowchart LR
    A[🔴 Red<br>เขียน test ที่ล้ม] --> B[🟢 Green<br>เขียนโค้ดให้ test ผ่าน]
    B --> C[🔵 Refactor<br>ปรับโค้ด test ยังผ่าน]
    C --> A
```

| รอบ | สิ่งที่ทดสอบ | ผลที่คาดหวัง | 🔴 Red | 🟢 Green | 🔵 Refactor |
|---|---|---|---|---|---|
| 1 | เลขธรรมดา | `convert(1)` → `"1"` | Anucha | Ratchanat | Kiattiphong |
| 2 | หาร 3 ลงตัว | `convert(3)` → `"Fizz"` | Anucha | Ratchanat | Kiattiphong |
| 3 | หาร 5 ลงตัว | `convert(5)` → `"Buzz"` | Kiattiphong | Anucha | Ratchanat |
| 4 | หารทั้ง 3 และ 5 ลงตัว | `convert(15)` → `"FizzBuzz"` | Ratchanat | Kiattiphong | Anucha |

> หมายเหตุ: รอบ 1–2 ใช้บทบาทเดิม และเริ่มสลับบทบาทตั้งแต่รอบ 3 หลังทีมตกลงว่าควรให้ทุกคนได้ทำงานในแต่ละขั้นเท่า ๆ กัน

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
