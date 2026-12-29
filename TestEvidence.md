# Test Evidence

The program was tested using the console menu.

| Test | Input | Expected Result | Actual Result |
|---|---|---|---|
| Display patients | Menu option 1 | All patients are displayed | All patients were displayed |
| Display doctors | Menu option 2 | All doctors are displayed | All doctors were displayed |
| Search person | ID 1 | Person with ID 1 is found | Person was found |
| Invalid ID | ID 999 | Person not found message | Person not found message appeared |
| Add charge | Patient ID 1, amount 100 | Patient balance increases | Balance increased |
| Pay bill | Patient ID 1, amount 50 | Balance decreases | Balance decreased |
| Invalid payment | Amount greater than balance | Payment is rejected | Payment was rejected |
| Update specialization | Doctor ID 4 | Specialization is updated | Specialization was updated |
| Exit | Menu option 0 | Program terminates | Program terminated |

