# Testing

Manual testing was performed on the running console application. Evidence is in [SCREENSHOTS.md](SCREENSHOTS.md).

**Environment:** Windows PowerShell, compiled with `javac`, run with `java -cp out studentmanagement.Main`.

## Test Results

| # | Test | Expected Result | Observed Result | Evidence |
|---|---|---|---|---|
| 1 | View empty records | Display empty message | Passed: "No student records available." | [02](../screenshots/02-startup-empty-and-add-101.png) |
| 2 | Add student | Student added successfully | Passed: ID 101 added and saved | [02](../screenshots/02-startup-empty-and-add-101.png) |
| 3 | Add multiple students | Multiple records stored | Passed: IDs 101, 104, 100, 109 added | [03](../screenshots/03-add-104-and-menu.png), [05](../screenshots/05-search-found-and-add-100.png), [10](../screenshots/10-add-109.png) |
| 4 | Search existing ID | Display student details | Passed: ID 101 details shown | [05](../screenshots/05-search-found-and-add-100.png) |
| 5 | Search unavailable ID | Display not found message | Passed: "Student not found!" for ID 100 | [12](../screenshots/12-search-not-found-and-update-101.png) |
| 6 | Update student | Updated details displayed | Passed: ID 101 now SANTHOSH, ECE, 89 | [12](../screenshots/12-search-not-found-and-update-101.png), [13](../screenshots/13-sort-after-update.png) |
| 7 | Sort by marks | Descending order | Passed: 85.0, 85.0, 78.0, 59.0 | [11](../screenshots/11-sort-four-students.png) |
| 8 | Display unique courses | Unique course names | Passed: "CSE" shown once | [07](../screenshots/07-save-and-unique-courses.png) |
| 9 | Invalid ID input | Handle input mismatch | Passed: "Invalid input! Please enter correct data types." for ID `ABC` | [04](../screenshots/04-sort-and-invalid-input.png) |
| 10 | Save records | Save to text file | Passed: "Student records saved successfully." | [07](../screenshots/07-save-and-unique-courses.png) |
| 11 | Exit application | Exit successfully | Passed: farewell message, returns to prompt | [14](../screenshots/14-exit.png) |
| 12 | Multithreading | Background thread executes | Passed: "Background Task Running: 1" to "5", then "Background Task Completed." | [09](../screenshots/09-multithreading.png) |

**Summary:** 12 of 12 scenarios passed.

## Notes

- Test 6: the update was observed in two sessions (ID 100 renamed KARTHICK, marks 85; ID 101 changed to SANTHOSH, ECE, 89).
- Test 9: the alphabetic ID was rejected and the menu was shown again.
- Test 12: the background output appears alongside the menu prompt, showing the thread running concurrently with the main thread.
- Test 8: the course list shown contains only `CSE` because all records at that moment used that course.

## Not Covered

- **Delete Student** (menu option 5) has no recorded screenshot or test result, so no result is claimed.
- No automated tests were written; all testing was manual.
