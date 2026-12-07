# Stat Table Tracker

# Project Goal
Keeping statistics organized manually can be time consuming. 
For oneself it can be annoying using google tools as well if not experienced. 
Whether it's for money, number of items or any other stat, there should be an e
asy way to keep track of it and order based on a category with a table. 

# MVP Scope
- Choose the number of numerical categories.
- Choose whether to include a name column.
- Enter category names separated by spaces.
- Add records containing numerical stats and an optional name.
- Validate input for the correct number and type of values.
- Display records in an aligned table.
- Save and load tables from a file.

Example categories:
Yards Touchdowns Interceptions

Example record with names enabled:
Faris, 350, 4, 1

# Future Plans
Potential additions after the MVP:
- Sort records by a selected numerical category.
- Calculate category totals and averages.
- Edit or delete existing records.
- Add a graphical interface.

# Tech Stack
- Java
- Scanner for terminal input
- ArrayList for storing records
- Files and Path for saving and loading data
- VS Code
- GitHub
- javac and java terminal commands

# Project Structure
- src/: Java source code
- tests/: Test code and sample data
- docs/: Eisenhower Matrix and System Diagram

# Build Milestones
1. Set up the git repository and java project with a basic welcome message.
2. Add table setup prompts for the number of numerical categories and whether to include a name column.
3. Read space separated category names and check that the number matches the users selection.
4. Validate entries to reject nonnumeric stats and incorrect numbers of values without crashing.
6. Display category headings and records in an aligned table and add a menu that lets users add records, view the table, or exit.
7. Add file saving and loading so users can keep their table between sessions.
8. Fix remaining issues and write a README with instructions and example input.

# What changed from the original plan: 
sorting by a category was part of the original idea, but the MVP focuses on setup, entry, validation, display, and saving. Sorting is the Schedule feature, built on its own branch (see Roadmap).

# How It Works
On startup, the app offers to load a saved table if one exists. Otherwise, it asks how many numerical categories you want, whether to include a name column, and what the categories are called. A menu then lets you add records, view the table, save, or exit.

The code is split into four classes:
- StatTableTracker: the entry point. Handles all user input (setup questions and the menu).
- StatTable: holds the categories, the name column setting, and the list of records. Validates new records and formats the aligned table.
- Record: one row: an optional name plus one number per category.
- TableStorage: saves a table to stats.txt and loads it back.

Bad input never crashes the program. Wrong numbers of values, non-numeric stats, blank names, and invalid menu choices are all rejected with a message explaining what was wrong. A broken record line in the save file is skipped with a warning, so the rest of the records still load.

# Tech Stack
- Language: Java (JDK 11 or newer)
- **Libraries: Java standard library only: Scanner, ArrayList, Files and Path (saving and loading)
- Data storage: a plain text file, stats.txt
- Tools: VS Code, Git and GitHub, javac and java


# Example
Starting a new table and adding records:

How many categories do you want to track? 3
Include a name column? (y/n): y
Enter your 3 category names separated by spaces: Yards Touchdowns Ints

1) Add record
2) View table
3) Save table
4) Exit
Choose an option: 1
Enter the record as: Name, Yards, Touchdowns, Ints
> Faris, 350, 2, 1
Added.
Choose an option: 1
Enter the record as: Name, Yards, Touchdowns, Ints
> Ryan, abc, 4, 0
"abc" isn't a number for Yards.

Loading the sample file and viewing the table:

Found a saved table. Load it? (y/n): y
Loaded 3 records.
Choose an option: 2

Name    Yards  Touchdowns  Ints
---------------------------------
Faris   350    2           1
Ryan    120    4           0
Sambav  80     1           2


### Save file format

names=true
Yards Touchdowns Ints
Faris, 350.0, 2.0, 1.0


Line 1 is the name column setting, line 2 holds the category names, and each line after that is one record, written the same way you type it.
