# DCIT 201 Assignment 1 - Java

**Full name:** Okyere Priscilla Oduraa Akosua  
**Student ID:** 22475793  
**Repository:** https://github.com/Loveson-1012/dcit201-assignment1-java-22475793

## Question folders

No Java package statements are used. Compile and run each question from the repository root.

### Q1: Encapsulation

```bash
javac q1-encapsulation/*.java
java -cp q1-encapsulation WalletTest
```

Output:

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdraw beyond balance: false
First withdrawal: true
Withdrawal breaks daily limit: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits and start with 0.
Ama Mensah (024****567): GHS 800.00
Kojo Badu (055****321): GHS 400.00
```

The `MoMoWallet` class has no `setBalance()` and no `getPin()` because the balance and PIN are sensitive parts of the wallet state. Deposits, withdrawals, transfers and PIN changes must pass through methods that check the rules. If `balance` were public, any other class could change it directly, bypass the positive-amount and account-limit checks, create an incorrect balance, and make transaction counts or audit records unreliable. If `pin` had a public getter, it could be read and used for unauthorized withdrawals.

### Q2: Inheritance

```bash
javac q2-inheritance/*.java
java -cp q2-inheritance VehicleTest
```

Output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina
20 km fare: GHS 21.00

Reg: GT-2222-25 | Capacity: 4 | A/C: Yes
20 km fare: GHS 45.60

Reg: GR-3333-24 | Capacity: 45 | Company: MetroLink
20 km fare: GHS 50.00

Reg: GR-4444-24 | Capacity: 36 | Company: VIP Express | Wi-Fi: Yes
20 km fare: GHS 90.00
```

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

I tried adding this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "NEW-" + super.getRegistrationNumber();
}
```

Compiler error:

```text
Taxi.java: cannot override getRegistrationNumber in Vehicle
overridden method is final
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so a subclass cannot change or replace it. This protects the registration-number behaviour and prevents subclasses from bypassing the final method.

### Q3: Polymorphism

```bash
javac q3-polymorphism/*.java
java -cp q3-polymorphism PayrollTest
```

Output:

```text
ID: EMP-001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3500.00
ID: EMP-002 | Name: Kojo Badu | Role: Hourly | Pay: GHS 3500.00
ID: EMP-003 | Name: Esi Doe | Role: Commission | Pay: GHS 3100.00
ID: EMP-004 | Name: Yaw Ofori | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 11300.00
10% bonus for Esi: GHS 310.00
15% bonus for Esi: GHS 465.00
Ama Mensah is on a fixed amount.
Kojo Badu worked 170 hours.
Esi Doe sold GHS 12000.00.
Yaw Ofori is on a fixed amount.
```

Compile-time polymorphism is shown by the two overloads of `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)`. The compiler chooses the overload from the argument list.

Run-time polymorphism is shown because `Employee[] staff` stores `HourlyEmployee`, `CommissionEmployee` and `Intern` objects. Calls to `calculatePay()` and `getRole()` are dispatched to the overriding methods in each actual object type.

Each employee prints the correct role even in an `Employee[]` array because `toString()` calls `getRole()` and `calculatePay()` rather than fixed values or private fields. Java resolves those virtual method calls to the subclass implementations at run time.

### Q4: Abstraction

```bash
javac q4-abstraction/*.java
java -cp q4-abstraction NotificationTest
```

Output:

```text
SMS | 0241234567 | Exam timetable has been publis... | Cost: GHS 0.05
Email | priscilla@ug.edu.gh | Please check the faculty notic... | Cost: GHS 0.00
Push | tok_ugstudent123 | A new assignment has been post... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS
SMS | 0557654321 | This is a deliberately long SM... | Cost: GHS 0.10
Total cost: GHS 0.15
Scheduled SMS for 0241234567 at 2026-12-30 09:00
Scheduled Email for priscilla@ug.edu.gh at 2026-12-30 09:00
Scheduled SMS for 0557654321 at 2026-12-30 09:00
```

I tried this in `main`:

```java
Notification notification = new Notification("0241234567", "Hello");
```

Compiler error:

```text
Notification.java: Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it represents a general notification and provides shared fields, a constructor and the final `send()` method, but channel details differ. It declares abstract channel, recipient-validation and cost operations that subclasses must implement.

`Schedulable` is an interface because scheduling is an optional capability rather than a general property of every notification. SMS and email implement the schedule operation, while push notifications do not.

## AI tool statement

AI tools were used to help write and organize this Java implementation. I reviewed the source code and test outputs and I am able to explain it.
