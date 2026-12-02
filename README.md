# Unit Testing Assignment — Parking Slot Booking System

Software Testing & Quality Assurance 
Unit Testing, Defect Detection & Mutation Testing

---

## 📌 Project Overview

This repository contains our **Unit Testing assignment** for the Software Testing and Quality Assurance (STQA) course. We performed unit testing on a Java-based Parking Slot Booking System to verify the correctness of its core functionalities, identify defects, and evaluate the effectiveness of our test cases using Mutation Testing.

Our work includes comprehensive test cases for different classes of the system, defect analysis, and individual mutation testing analysis using PIT.

## 🎯 Objectives

- Verify the functionality of individual classes and methods through unit testing.
- Test normal, boundary, and exceptional scenarios.
- Identify defects in the existing implementation.
- Analyze test results and document discovered defects.
- Evaluate test effectiveness using PIT Mutation Testing.
- Improve software reliability by identifying potential weaknesses in the implementation and test suite.

## 🧪 Modules Tested

We performed unit testing on the following five core classes of the Parking Slot Booking System:

| Class           | Description                                                                                                                                             |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Booking`       | Tests booking initialization, associated vehicle and parking slot, booking details, completion, cancellation and status.                                |
| `Vehicle`       | Tests vehicle initialization, vehicle type, wallet association, balance handling and validation.                                                        |
| `Wallet`        | Tests balance initialization, fund addition, deduction, transfers, invalid amounts and insufficient funds.                                              |
| `ParkingSlot`   | Tests slot availability, time overlap, vehicle compatibility, slot activation/deactivation, wallet and booking management.                              |
| `ParkingSystem` | Tests system initialization, singleton behavior, slot and vehicle management, booking, pricing, payment, completion, cancellation and reset operations. |

## 📂 Repository Contents

| File / Directory                               | Description                                                                                   |
| ---------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `test/java/parking/BookingTest.java`           | Unit tests for Booking functionality.                                                         |
| `test/java/parking/VehicleTest.java`           | Unit tests for Vehicle functionality.                                                         |
| `test/java/parking/WalletTest.java`            | Unit tests for Wallet functionality.                                                          |
| `test/java/parking/ParkingSlotTest.java`       | Unit tests for ParkingSlot functionality.                                                     |
| `test/java/parking/ParkingSystemTest.java`     | Unit tests for ParkingSystem functionality.                                                   |
| `test/java/parking/SampleTest.java`            | Sample test class.                                                                            |
| `pit-reports/`                                 | PIT Mutation Testing HTML report, including class-level reports.                              |
| `0112230944_0112230948_unit_testing_report.md` | Detailed assignment report containing test cases, defects, mutant analysis and contributions. |

## 📊 Test Summary

We designed and executed **97 test cases** covering the system's core functionalities.

| Result           | Count |
| ---------------- | ----: |
| Total Test Cases |    97 |
| Passed           |    92 |
| Failed           |     5 |

\<details> \<summary>Test Result Details\</summary>

- **92 test cases passed**, confirming expected behavior in the tested scenarios.
- **5 test cases failed**, exposing 6 identified defects across the system.

\</details>

## 🔍 Defects Identified

During our testing, we identified the following defects in the implementation:

| Defect ID | Class / Method                  | Description                                                                                                                                                    |
| --------- | ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| D-01      | `Vehicle.Vehicle`               | The constructor accepts a negative initial balance without throwing an `IllegalArgumentException`.                                                             |
| D-02      | `ParkingSystem.book`            | A booking is not properly rolled back when the vehicle has insufficient funds. The booking remains in the slot's booking list, and the booking ID is consumed. |
| D-03      | `ParkingSystem.book`            | Fractional-hour booking durations are incorrectly calculated, resulting in incorrect charges.                                                                  |
| D-04      | `ParkingSystem.completeBooking` | Completing an already completed booking triggers another payment operation instead of handling the repeated request safely.                                    |
| D-05      | `ParkingSystem.cancelBooking`   | Cancelling an already cancelled booking triggers another refund operation instead of handling the repeated request safely.                                     |

\<details> \<summary>Suggested Fixes\</summary>

- **D-01:** Validate the initial balance before creating the wallet or vehicle.
- **D-02:** Ensure failed bookings do not leave partial state changes or consume booking IDs.
- **D-03:** Calculate booking duration using fractional hours instead of integer-hour truncation.
- **D-04:** Process completion only when the booking is in the `ACTIVE` state.
- **D-05:** Process cancellation and refund only when the booking is in the `ACTIVE` state.

\</details>

## 🧬 Mutation Testing (PIT)

We also performed **Mutation Testing using PIT (Pitest)** to evaluate the effectiveness of our unit tests in detecting code changes and potential faults.

| Member           | Mutation Score | Analysis                                                                                       |
| ---------------- | -------------: | ---------------------------------------------------------------------------------------------- |
| Sayma Sultana    |   99% (99/100) | Negative initial balance validation in `Vehicle.Vehicle` was successfully tested and detected. |
| Md. Fazley Rabbi |   99% (99/100) | Booking overlap behavior in `ParkingSlot.isAvailable()` was successfully tested and detected.  |

Each member's mutation analysis showed a **99% mutation score**, with one surviving mutant reported in each analysis.

### Mutation Testing Reports

The generated PIT HTML reports are available in the `pit-reports/` directory.

## 👥 Team Members & Contributions

| Student ID | Name             | Contribution                                                                                                                                   |
| ---------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| 0112230948 | Sayma Sultana    | Developed Booking, Wallet and Vehicle unit tests (T1–T34), investigated Defect D-01, and performed PIT analysis for the corresponding classes. |
| 0112230944 | Md. Fazley Rabbi | Developed ParkingSlot and ParkingSystem unit tests (T35–T97), and performed PIT analysis for the corresponding classes.                        |

## 📑 Detailed Report

For the complete test case list, test observations, defect analysis, suggested fixes, mutation testing results and individual contributions, see:

`0112230944_0112230948_unit_testing_report.md`

## 🛠️ Testing Tools & Technologies

- **Language:** Java
- **Testing Framework:** JUnit
- **Mutation Testing:** PIT (Pitest)
- **Report Format:** Markdown and HTML

## 📚 Course

**Course:** Software Testing & Quality Assurance (STQA)
**Assignment:** Unit Testing

---

*This project was completed as part of our academic coursework to gain practical experience in unit testing, defect detection, test design and mutation testing.*
