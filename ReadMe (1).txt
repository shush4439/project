========================================================================
                                 README
========================================================================
SUBMITTED BY: Uri Levy (ID: 216366633), Sagiv Abutbul (ID: 330816513)


--- PROJECT DESCRIPTION ---
The "College" software is a comprehensive college management system. It is 
designed to manage the registration of lecturers into the system, add various 
committees and departments, and assign lecturers to their respective departments 
and committees. Furthermore, the system displays all necessary administrative 
and structural information about the college and allows users to compare 
different committees, departments, and lecturers based on various parameters.


--- FUNCTIONS AND SUPPORTED FEATURES ---
* DATA PERSISTENCE: The system saves all college data into a binary file, 
  allowing management to resume seamlessly in a new run without losing 
  previously entered data.

* ENTITIES MANAGEMENT: The system supports adding lecturers, committees, 
  and departments to the college. When adding a department, it assigns a 
  department head who must meet the criteria of holding a Ph.D. (Doctor) 
  degree or higher. The system ensures that there are no duplicate names 
  for lecturers, committees, or departments.

* DYNAMIC LECTURER CREATION: When adding a lecturer, beyond basic info 
  (name, ID, degree name, wage, etc.), the system prompts for their degree 
  level (Bachelor's / Master's / Doctor / Professor). Accordingly, it collects 
  additional data, such as the number of written essays (for Doctors and above) 
  or the institution that granted the professor title.

* AFFILIATIONS & RESTRICTIONS: The system assigns lecturers to committees 
  and departments while verifying that they meet the specific degree level 
  requirements of each committee. It also supports replacing a committee head 
  or removing a lecturer from a specific committee.

* FINANCIAL INSIGHTS: The system calculates and displays the average wage of 
  all lecturers college-wide, as well as specifically within a chosen department.

* SORTED INFORMATION DISPLAY: Users can view comprehensive information about 
  all lecturers and committees, sorted by different sorting categories 
  selected by the user.

* RESEARCH COMPARISON: The system can compare the number of written essays 
  between lecturers who hold research-appropriate degrees (Doctor / Professor).

* COMMITTEE DUPLICATION: The software can duplicate an existing committee, 
  creating a new one containing all the original data, with its name 
  appended with "-new".

* DEPARTMENT PERFORMANCE ANALYTICS: The system performs comparisons between 
  departments based on both the total number of essays published by the 
  department's lecturers and the total number of lecturers belonging to the 
  department.


--- EXECUTION INSTRUCTIONS ---
Run the software normally (by clicking the "Play" button or pressing Ctrl + F5) 
and follow the interactive on-screen menu prompts.

========================================================================