# Student Fee Management — copied Workbench result grids

Database: academy_db
Source: MySQL Workbench, local server
Sample course fees are test values in the database's currency units.

## Report 1 — Course fee, total paid, and remaining balance

| student_id | student_name | course_name | course_fee | total_amount_paid | remaining_balance |
|---:|---|---|---:|---:|---:|
| 1 | Ketan Dinkar | Java | 25000.00 | 15000.00 | 10000.00 |
| 2 | Rahul Sharma | Python | 20000.00 | 8000.00 | 12000.00 |
| 3 | Amit Patil | Java | 25000.00 | 12000.00 | 13000.00 |
| 4 | Priya Singh | Database | 18000.00 | 6000.00 | 12000.00 |
| 5 | Rohit Kumar | Python | 20000.00 | 9000.00 | 11000.00 |
| 6 | Sneha Joshi | Database | 18000.00 | 18000.00 | 0.00 |
| 8 | Aarav Shah | Database Fundamentals | 22000.00 | 12000.00 | 10000.00 |
| 9 | Diya Patel | Web Development | 30000.00 | 10000.00 | 20000.00 |
| 10 | Kabir Mehta | Database Fundamentals | 22000.00 | 10000.00 | 12000.00 |
| 11 | Anaya Rao | Python Programming | 24000.00 | 15000.00 | 9000.00 |
| 12 | Vivaan Nair | Web Development | 30000.00 | 5000.00 | 25000.00 |
| 13 | Isha Desai | Python Programming | 24000.00 | 0.00 | 24000.00 |

## Report 2 — Students with no payment

| student_id | student_name | course_name | course_fee |
|---:|---|---|---:|
| 13 | Isha Desai | Python Programming | 24000.00 |

## Report 3 — Collection by payment mode

| payment_mode | payment_count | total_collection |
|---|---:|---:|
| UPI | 4 | 41000.00 |
| Card | 3 | 29000.00 |
| Cash | 3 | 26000.00 |
| Bank Transfer | 2 | 24000.00 |

## Report 4 — Collection by date

| payment_date | payment_count | total_collection |
|---|---:|---:|
| 2026-12-01 | 1 | 10000.00 |
| 2026-12-02 | 1 | 8000.00 |
| 2026-12-03 | 1 | 12000.00 |
| 2026-12-04 | 1 | 6000.00 |
| 2026-12-05 | 2 | 14000.00 |
| 2026-12-06 | 1 | 18000.00 |
| 2026-12-07 | 1 | 12000.00 |
| 2026-12-08 | 1 | 10000.00 |
| 2026-12-09 | 1 | 10000.00 |
| 2026-12-10 | 1 | 15000.00 |
| 2026-12-11 | 1 | 5000.00 |
