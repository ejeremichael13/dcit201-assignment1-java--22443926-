# DCIT 201 Assignment 1

**Name:** Michael Onyekachi Ejere
**Student ID:** 22443926
**Repository:** https://github.com/ejeremichael13/dcit201-assignment1-java--22443926-

## How to run
Open a terminal in the question's folder, run `javac *.java`, then:
- Q1: `java WalletTest`
- Q2: `java VehicleTest`
- Q3: `java PayrollTest`
- Q4: `java NotificationTest`

## Question 1
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Null receiver: false
Transfer to self: false
More than balance: false
Over daily limit: false
PIN change: true
Bad PIN change: false
Caught: Invalid phone number
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret; the class checks it itself. If balance were public, any code could set it to any value, even a negative one, skipping the PIN, daily limit and transaction count.

## Question 2
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-9999-24 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```
Class hierarchy:
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
Error when Taxi tries to override getRegistrationNumber():
```
Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```
The method is declared final in Vehicle, so no subclass is allowed to override it.

## Question 3
```
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2750.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 11450.0
10% bonus: GHS 400.0
15% bonus: GHS 600.0
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 15000.0
Yaw Darko is on a fixed amount
```
Compile-time polymorphism: the two calculateBonus methods (overloading). The compiler picks one from the arguments.

Run-time polymorphism: calculatePay() and getRole() are overridden, and toString() calls them.

Each employee prints the correct role, even in an Employee[] array, because Java chooses the method using the actual object at run time, not the type of the variable (dynamic method dispatch).

## Question 4
```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder. Reminder. Reminder. ... (GHS 0.10)
Email to student@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc12345: Quiz tomorrow (GHS 0.00)
FAILED: invalid recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```
Error from new Notification(...):
```
NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```
An abstract class cannot be instantiated because it has methods with no body.

Notification is an abstract class because all notifications share fields, a constructor and the send() method. Schedulable is an interface because it only describes an ability that some classes have (SMS and email, but not push).


