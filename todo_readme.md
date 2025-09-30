# TodoListApp.java - Code Documentation

## Overview

`TodoListApp.java` is a comprehensive To-Do List application built using Java Swing. This single-file application provides a complete graphical user interface for managing daily tasks with features like task completion tracking, deletion, and automatic counting.

## Code Structure

### Main Classes

#### 1. **TodoListApp** (extends JFrame)
The main application class that creates and manages the entire GUI.

**Key Components:**
- `DefaultListModel<TaskItem> taskListModel` - Stores the list of tasks
- `JList<TaskItem> taskList` - Displays tasks in a scrollable list
- `JTextField taskInputField` - Input field for new tasks
- `JButton addButton` - Adds new tasks
- `JButton deleteButton` - Removes selected tasks
- `JButton clearCompletedButton` - Removes all completed tasks
- `JLabel taskCountLabel` - Displays task statistics

**Constructor:**
```java
public TodoListApp()
```
Initializes the window with title "To-Do List Application", sets size to 500x600 pixels, centers the window on screen, and calls `initComponents()` to build the interface.

#### 2. **TaskItem** (static inner class)
Represents a single task with text and completion status.

**Fields:**
- `String text` - The task description
- `boolean completed` - Whether the task is done

**Methods:**
- `TaskItem(String text)` - Constructor
- `String getText()` - Returns task text
- `boolean isCompleted()` - Returns completion status
- `void setCompleted(boolean completed)` - Updates completion status
- `String toString()` - Returns text representation

#### 3. **TaskCellRenderer** (static inner class, implements ListCellRenderer<TaskItem>)
Custom renderer that displays each task with a checkbox and formatted text.

**Components:**
- `JCheckBox checkbox` - Shows/controls completion status
- `JLabel label` - Displays task text

**Visual Behavior:**
- Completed tasks appear in gray, italic font
- Pending tasks appear in black, regular font
- Selected items have a light blue background

## Key Methods

### GUI Initialization

#### `initComponents()`
Builds the complete user interface by creating and arranging all panels.

#### `createHeaderPanel()`
Creates the top section with:
- Application title "My To-Do List" (24pt bold, blue)
- Task counter showing total and completed tasks

#### `createInputPanel()`
Creates the task entry section with:
- Text field for entering new tasks
- "Add Task" button (blue background, white text)
- Enter key support for quick task addition

#### `createListPanel()`
Creates the main task display area with:
- Scrollable list of tasks with custom rendering
- Each task shown with a clickable checkbox
- Fixed cell height of 45 pixels
- Mouse listener for checkbox interaction
- Action buttons below the list

### Functional Methods

#### `addTask()`
Adds a n