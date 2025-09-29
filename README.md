# custom-lists-jacoco

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.org/projects/jdk/21/)
[![JaCoCo Coverage](https://img.shields.io/badge/coverage-95%25-brightgreen.svg)](https://www.jacoco.org/)
[![JUnit](https://img.shields.io/badge/tests-JUnit%205-green.svg)](https://junit.org/junit5/)

Custom implementations of `List<T>` with comprehensive test coverage and automated quality gates.

## 📋 Overview

This project demonstrates professional Java development practices through custom data structure implementations:

- **MyArrayList<T>** - Dynamic array-backed list with automatic capacity management
- **MyLinkedList<T>** - Singly-linked list with efficient head operations
- **Comprehensive Testing** - Full JUnit 5 test suite with detailed Javadoc documentation
- **Quality Gates** - JaCoCo enforced 95% coverage threshold (build fails below)

## ✨ Features

### MyArrayList<T>
- Dynamic array growth with `ensureCapacity()`
- Index-based operations: O(1) get, O(n) add/remove
- Automatic capacity doubling when full
- Iterator support for enhanced for-loops
- Generic type safety

### MyLinkedList<T>
- Node-based storage with no fixed capacity
- O(1) head insertion and removal
- O(n) indexed access and iteration
- Custom iterator implementation
- Memory-efficient for frequent insertions

### Test Suite Highlights
- **30+ test cases** covering all critical paths
- **Exception testing** for boundary conditions
- **Documented test methods** with clear Javadoc explaining purpose
- **Happy path & edge cases** including:
  - Capacity overflow handling
  - Invalid index operations
  - Empty collection scenarios
  - Negative capacity validation

### JaCoCo Coverage Enforcement
- **95% minimum coverage** for both instructions and branches
- Automated coverage report generation
- Build fails if coverage drops below threshold
- HTML reports with line-by-line visualization

## 🧰 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Language runtime |
| Maven | 3.9+ | Build automation |
| JUnit Jupiter | 5.9.2 | Testing framework |
| JaCoCo | 0.8.12 | Code coverage analysis |
| Maven Surefire | 3.2.5 | Test execution |

## 🚀 Getting Started

### Prerequisites
```bash
# Verify Java installation
java -version  # Should show Java 21+

# Verify Maven installation
mvn -version   # Should show Maven 3.9+
```

### Build & Test
```bash
# Run full build with tests and coverage verification
mvn clean verify
```

This single command:
1. Compiles source code
2. Executes all JUnit tests
3. Generates JaCoCo coverage report
4. Validates coverage meets 95% threshold
5. **Fails the build** if coverage is insufficient

### View Coverage Report
```bash
# Open HTML coverage report
open target/site/jacoco/index.html

# On Linux/WSL
xdg-open target/site/jacoco/index.html

# On Windows
start target/site/jacoco/index.html
```

The report shows:
- Line-by-line coverage highlighting
- Branch coverage for conditionals
- Per-class and per-package metrics
- Uncovered code visualization

## 📁 Project Structure

```
custom-lists-jacoco/
├── src/
│   ├── main/java/com/piotrwojnarowski/
│   │   ├── List.java              # Generic list interface
│   │   ├── MyArrayList.java       # Array-backed implementation
│   │   └── MyLinkedList.java      # Linked-node implementation
│   └── test/java/com/piotrwojnarowski/
│       ├── MyArrayListTest.java   # Comprehensive test suite
│       └── MyLinkedListTest.java  # Comprehensive test suite
├── pom.xml                         # Maven configuration
└── target/site/jacoco/            # Generated coverage reports
```

## 🧪 Test Documentation

All test methods include **Javadoc comments** explaining their purpose:

```java
/**
 * Test case for adding an element to the end of the list 
 * when the list is already full. Verifies that MyArrayList 
 * automatically grows its capacity.
 */
@Test
void testAddElementToEndOverCapacity() {
    MyArrayList<String> list = new MyArrayList<>(1);
    list.add("A");
    list.add("B");  // Triggers capacity growth
    
    assertEquals(2, list.size());
    assertEquals("B", list.get(1));
}
```

### Test Categories
- **Constructor validation** - Negative capacity handling
- **Add operations** - End insertion, indexed insertion, bulk operations
- **Get operations** - Valid and invalid index access
- **Remove operations** - Element removal and boundary cases
- **Iteration** - Enhanced for-loop compatibility

## 📊 Coverage Configuration

The `pom.xml` enforces strict coverage rules:

```xml
<minimum.coverage>0.95</minimum.coverage>

<limits>
    <limit>
        <counter>INSTRUCTION</counter>
        <value>COVEREDRATIO</value>
        <minimum>${minimum.coverage}</minimum>
    </limit>
    <limit>
        <counter>BRANCH</counter>
        <value>COVEREDRATIO</value>
        <minimum>${minimum.coverage}</minimum>
    </limit>
</limits>
```

Both **instruction coverage** (line execution) and **branch coverage** (conditional paths) must exceed 95%.

## 🎯 Key Learnings

This project demonstrates:
- Generic type implementation with type safety
- Exception handling and validation patterns
- Comprehensive unit testing strategies
- Code coverage measurement and enforcement
- Maven build lifecycle integration
- Professional documentation practices
