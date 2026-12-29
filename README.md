## Testing

I tested the program using different inputs and checked if it worked correctly.

| Test scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create patients and doctors | Create several objects | Every object has a unique ID | Passed |
| Invalid name or age | Enter invalid value | Invalid value is rejected | Passed |
| Add charge | Add 2000 to balance 5000 | Balance becomes 7000 | Passed |
| Pay bill | Pay 3000 from balance 7000 | Balance becomes 4000 | Passed |
| Invalid payment | Pay 5000 from balance 4000 | Payment rejected, balance unchanged | Passed |
| Invalid amount | Enter 0 or negative amount | Operation rejected | Passed |
| Update specialization | Change doctor's specialization | Updated value is displayed in appointment | Passed |
| Display department | Select departments option | Correct doctors are displayed | Passed |
| Display appointment | Select appointments option | Correct patient, doctor and details are displayed | Passed |
| Search ID | Enter unknown ID 999 | Not found message appears | Passed |
| Invalid menu input | Enter invalid menu option | Error message appears, menu continues | Passed |
| Exit | Enter 0 | Program terminates normally | Passed |
