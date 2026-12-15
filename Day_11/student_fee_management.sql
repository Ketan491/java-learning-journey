USE academy_db;
-- Course fees are needed for the balance report.
SET @course_fee_column_exists = (
    SELECT COUNT(*)
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'courses'
      AND column_name = 'course_fee'
  );
SET @course_fee_ddl = IF(
    @course_fee_column_exists = 0,
    'ALTER TABLE courses ADD COLUMN course_fee DECIMAL(10,2) NOT NULL DEFAULT 0.00',
    'SELECT ''course_fee column already exists'' AS setup_status'
  );
PREPARE course_fee_statement
FROM @course_fee_ddl;
EXECUTE course_fee_statement;
DEALLOCATE PREPARE course_fee_statement;
UPDATE courses
SET course_fee = CASE
    course_name
    WHEN 'Java' THEN 25000.00
    WHEN 'Python' THEN 20000.00
    WHEN 'Database' THEN 18000.00
    WHEN 'Database Fundamentals' THEN 22000.00
    WHEN 'Web Development' THEN 30000.00
    WHEN 'Python Programming' THEN 24000.00
    ELSE course_fee
  END
WHERE course_fee = 0.00;
CREATE TABLE IF NOT EXISTS fee_payments (
  payment_id INT NOT NULL AUTO_INCREMENT,
  student_id INT NOT NULL,
  amount DECIMAL(10, 2) NOT NULL,
  payment_date DATE NOT NULL,
  payment_mode VARCHAR(30) NOT NULL,
  PRIMARY KEY (payment_id),
  CONSTRAINT fk_fee_payments_student FOREIGN KEY (student_id) REFERENCES students (student_id) ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE = InnoDB;
-- Twelve example installment payments across eleven different students.
INSERT INTO fee_payments (student_id, amount, payment_date, payment_mode)
SELECT s.student_id,
  seed.amount,
  seed.payment_date,
  seed.payment_mode
FROM (
    SELECT 'ketan@gmail.com' AS email,
      10000.00 AS amount,
      '2026-12-01' AS payment_date,
      'Cash' AS payment_mode
    UNION ALL
    SELECT 'ketan@gmail.com',
      5000.00,
      '2026-12-05',
      'UPI'
    UNION ALL
    SELECT 'rahul@gmail.com',
      8000.00,
      '2026-12-02',
      'UPI'
    UNION ALL
    SELECT 'amit@gmail.com',
      12000.00,
      '2026-12-03',
      'Card'
    UNION ALL
    SELECT 'priya@gmail.com',
      6000.00,
      '2026-12-04',
      'Cash'
    UNION ALL
    SELECT 'rohit@gmail.com',
      9000.00,
      '2026-12-05',
      'Bank Transfer'
    UNION ALL
    SELECT 'sneha@gmail.com',
      18000.00,
      '2026-12-06',
      'UPI'
    UNION ALL
    SELECT 'aarav.shah@example.com',
      12000.00,
      '2026-12-07',
      'Card'
    UNION ALL
    SELECT 'diya.patel@example.com',
      10000.00,
      '2026-12-08',
      'Cash'
    UNION ALL
    SELECT 'kabir.mehta@example.com',
      10000.00,
      '2026-12-09',
      'UPI'
    UNION ALL
    SELECT 'anaya.rao@example.com',
      15000.00,
      '2026-12-10',
      'Bank Transfer'
    UNION ALL
    SELECT 'vivaan.nair@example.com',
      5000.00,
      '2026-12-11',
      'Card'
  ) AS seed
  JOIN students AS s ON s.email = seed.email
WHERE NOT EXISTS (
    SELECT 1
    FROM fee_payments AS existing_payment
    WHERE existing_payment.student_id = s.student_id
      AND existing_payment.amount = seed.amount
      AND existing_payment.payment_date = seed.payment_date
      AND existing_payment.payment_mode = seed.payment_mode
  );
-- Report 1: student, course fee, total paid and remaining balance.
SELECT s.student_id,
  s.full_name AS student_name,
  c.course_name,
  c.course_fee,
  COALESCE(SUM(fp.amount), 0.00) AS total_amount_paid,
  c.course_fee - COALESCE(SUM(fp.amount), 0.00) AS remaining_balance
FROM students AS s
  JOIN courses AS c ON c.course_id = s.course_id
  LEFT JOIN fee_payments AS fp ON fp.student_id = s.student_id
GROUP BY s.student_id,
  s.full_name,
  c.course_name,
  c.course_fee
ORDER BY s.student_id;
-- Report 2: students who have not made any payment.
SELECT s.student_id,
  s.full_name AS student_name,
  c.course_name,
  c.course_fee
FROM students AS s
  JOIN courses AS c ON c.course_id = s.course_id
  LEFT JOIN fee_payments AS fp ON fp.student_id = s.student_id
WHERE fp.payment_id IS NULL
ORDER BY s.student_id;
-- Report 3: total collection and payment count by payment mode.
SELECT payment_mode,
  COUNT(*) AS payment_count,
  SUM(amount) AS total_collection
FROM fee_payments
GROUP BY payment_mode
ORDER BY total_collection DESC,
  payment_mode;
-- Report 4: total collection and payment count by date.
SELECT payment_date,
  COUNT(*) AS payment_count,
  SUM(amount) AS total_collection
FROM fee_payments
GROUP BY payment_date
ORDER BY payment_date;
