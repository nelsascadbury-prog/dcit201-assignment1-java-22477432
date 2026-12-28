# DCIT 201 Assignment 1

Name: Nelsa Cadbury
Student ID:22477432
Repository:https://github.com/nelsascadbury-prog/dcit201-assignment1-java-22477432

## Question 1: Encapsulation
Run: cd q1-encapsulation, then javac *.java, then java WalletTest

Output:
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Withdraw 500: true
Transfer 300: true
More than balance: false
Over daily limit: false
PIN change: true
Caught: Invalid phone number
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

There is no setBalance() because then anyone could put any amount they want without depositing. There is no getPin() because the PIN is supposed to be secret. If balance was public, other code could change it, even to a negative number, and skip all the checks.

## Question 2: Inheritance
Run: cd q2-inheritance, then javac *.java, then java VehicleTest

Output:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare: GHS 21.00
Reg: GT-555-23 | Capacity: 4 | A/C: true
Fare: GHS 48.00
Reg: AS-900-22 | Capacity: 50 | Company: STC
Fare: GHS 80.00
Reg: GW-77-25 | Capacity: 30 | Company: VIP | Wi-Fi: true
Fare: GHS 120.00
```

    Vehicle
    |-- Trotro
    |-- Taxi
    |-- IntercityBus
        |-- VipBus

Compiler error when I tried to override getRegistrationNumber() in Taxi:
```
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

I got this error because the method is final in Vehicle, so a child class is not allowed to override it.

## Question 3: Polymorphism
Run: cd q3-polymorphism, then javac *.java, then java PayrollTest

Output:
```
S001 | Ama Mensah | Salaried | GHS 4000.00
S002 | Kofi Boateng | Hourly | GHS 3500.00
S003 | Esi Owusu | Commission | GHS 2500.00
S004 | Yaw Asare | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.0
Yaw Asare is on a fixed amount
```

Compile-time polymorphism is the two calculateBonus methods. They have the same name but different parameters, so Java picks one when compiling. Run-time polymorphism is calculatePay() and getRole() being overridden. Each employee prints the correct role even though the array is Employee[] because Java looks at the real object when the program runs, not the array type.

## Question 4: Abstraction
Run: cd q4-abstraction, then javac *.java, then java NotificationTest

Output:
```
SMS to 0241234567: Lectures start on Monday. | Cost: GHS 0.05
SMS to 0209876543: Please register your courses. ... | Cost: GHS 0.10
Email to ama@st.ug.edu.gh: Your results are ready to view... | Cost: GHS 0.00
Push to tok_abc123456: Quiz tomorrow | Cost: GHS 0.00
FAILED: invalid recipient wrong-address
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
SMS to 0209876543 scheduled for 2027-01-10 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-10 09:00
```

Compiler error when I tried new Notification(...) in main:
```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

I got this error because Notification is abstract. It is not complete, some methods have no body, so you can't make an object from it.

Notification is an abstract class because all the notifications share fields and the send() method. Schedulable is an interface because it is only an ability, and not every notification has it (push does not).
