SAMPLE OUTPUT:
====== COURSE SCHEDULE GRAPH SYSTEM ======
Enter total number of courses: 4

Enter course name 1: Math
Enter duration (hours) for Math: 8
Enter course name 2: Physics
Enter duration (hours) for Physics: 6
Enter course name 3: Programming
Enter duration (hours) for Programming: 10
Enter course name 4: AI
Enter duration (hours) for AI: 12

Enter number of prerequisite pairs: 3
(Enter each pair as: CourseA CourseB → A must be done before B)
Enter prerequisite 1: Math Physics
Enter prerequisite 2: Physics Programming
Enter prerequisite 3: Programming AI

📚 List of Courses with Duration:
--------------------------------------------
Math                 : 8 hours
Physics              : 6 hours
Programming          : 10 hours
AI                   : 12 hours
--------------------------------------------

🎨 Course Graph Representation (Adjacency List):
--------------------------------------------
Math → Physics
Physics → Programming
Programming → AI
AI → (no dependencies)
--------------------------------------------

🔍 Step-by-Step Trace (Kahn’s Algorithm):
--------------------------------------------
➡️ Processing: Math
   ↳ Physics added to queue (in-degree = 0)
➡️ Processing: Physics
   ↳ Programming added to queue (in-degree = 0)
➡️ Processing: Programming
   ↳ AI added to queue (in-degree = 0)
➡️ Processing: AI
--------------------------------------------
✅ All courses can be completed (No cycle detected).

🧩 Valid Course Completion Order:
1. Math (8 hrs)
2. Physics (6 hrs)
3. Programming (10 hrs)
4. AI (12 hrs)

🧠 Checking Workload Feasibility:
--------------------------------------------
Total Duration of All Courses: 36 hours
✅ Workload is manageable (within 40 hours).
--------------------------------------------
