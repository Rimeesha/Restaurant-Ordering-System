
Restaurant Orders - Cleaned & Tested Project
===========================================

This is a Maven Java project prepared for NetBeans or any Maven-capable IDE.
It contains a simple Restaurant Orders system and a broad JUnit 5 test suite
that includes 100+ test invocations (parameterized tests included).

How to open in NetBeans:
1. Download and unzip 'restaurant-orders-tested.zip' from the provided link.
2. In NetBeans: File -> Open Project... -> select the 'restaurant-orders-tested' folder.
   NetBeans will recognize it as a Maven project.
3. To run tests: Right-click the project -> Test.
   Alternatively, use terminal: mvn test

Project structure:
- src/main/java/com/restaurant
  - Drink.java
  - AlcoholicDrink.java
  - JuiceDrink.java
  - Food.java
  - OrderItem.java
  - Order.java
  - Customer.java
  - Employee.java
- src/test/java/com/restaurant/tests
  - AlcoholicDrinkTest.java
  - JuiceDrinkTest.java
  - FoodTest.java
  - OrderTest.java
  - CustomerTest.java
  - EmployeeTest.java

Notes:
- JUnit 5 is used. If NetBeans does not show Test actions, ensure Maven updated.
- The tests include many parameterized cases to reach >100 test executions as required.
