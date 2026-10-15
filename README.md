# 📚 Library Management System (Java)

A streamlined, console-based inventory and loan management system built in Java. The application provides an interactive menu for tracking book inventory, managing borrowings and returns, and categorizing literature efficiently using Java Collections.

---

## 🚀 Features

The application features a command-line interface (CLI) with the following capabilities:

- **Browse Catalog:** Display all available books, their assigned genres/categories, and current stock counts.
- **Add New Books:** Register new book titles, categories, and initial quantities into the library record.
- **Borrow Book:** Decrement stock availability and assign a copy to a specific borrower.
- **Return Book:** Increment stock count upon return and update the borrower's active loans.
- **Prefix Search:** Fast query mechanism to locate titles matching leading characters/prefixes.
- **Dynamic Reclassification:** Move existing titles between categories on the fly.

---

## 🛠️ Architecture & Data Structures

The project relies on standard **Java Collections** to balance memory efficiency and lookup performance:

- **`HashMap`**: Used for book registries and loan indexing, providing average $\mathcal{O}(1)$ time complexity for lookups.
- **`ArrayList`**: Maintains ordered collections of library users and books currently assigned per individual.
- **`HashSet`**: Guarantees uniqueness across dynamic book genres and categories.

---

## 💻 Getting Started

### Prerequisites
- Java Development Kit (JDK 8 or newer) installed.

### Compilation & Execution
1. Clone the repository or download the source files:
   ```bash
   git clone [https://github.com/davidpop27/library-management.git](https://github.com/davidpop27/library-management.git)
   cd library-management
