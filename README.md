# PROG2004 Assessment 2 - Theme Park System

## Overview

This project is a console-based Java application that models the
backbone of a theme park attraction and visitor management system.
It was written for PROG2004 Assessment 2 and uses the concepts covered
in Modules 3 to 6.

The program does not use a user interface, a database or real users.
`AssignmentTwo` creates objects and runs a scripted simulation so that
the design can be followed from the console output.

## Project structure

```
src/
  AssignmentTwo.java
  Person.java
  Staff.java
  Visitor.java
  Inspectable.java
  Attraction.java
  Ride.java
  Show.java
  Toilet.java
  VisitorNameComparator.java
  Park.java
  ParkFileManager.java
```

## Compile and run

From the project root:

```text
javac -d bin src/*.java
java -cp bin AssignmentTwo
```

The project uses the default package and requires JDK 17 or later.

## Design summary

- `Person` is an abstract class that stores the ID, name and age shared
  by staff and visitors.
- `Staff` adds a job role and can inspect any `Inspectable` object.
- `Visitor` adds a ticket type, implements `Comparable<Visitor>` by age,
  and inherits ID-based `equals()` and `hashCode()` from `Person`.
- `Inspectable` is an interface for objects that can be closed for an
  inspection. `Ride` and `Toilet` implement it; `Show` does not.
- `Attraction` is an abstract class that owns the waiting line, visit
  history, operator, batch size and cycle count. `Ride` and `Show`
  implement their own rules for whether a cycle may run.
- `Toilet` is a stand-alone facility that implements `Inspectable` but
  is not an attraction.
- `Park` stores attractions in a `HashMap` by ID and counts distinct
  visitors with a `HashSet`.
- `ParkFileManager` saves and loads the park using a simple text file.
- `AssignmentTwo` demonstrates the eight parts of the assessment in
  separate sections.

## Main collections

- `Queue<Visitor>` backed by `LinkedList` for the FIFO waiting line.
- `ArrayList<Visitor>` for the visit history, where repeat visits are
  allowed.
- `HashMap<String, Attraction>` for fast attraction lookup by ID.
- `HashSet<Visitor>` for distinct visitors across the park.
- `Comparable<Visitor>` for age ordering.
- `Comparator<Visitor>` for name and ticket-type ordering.

## Report

`A2-代码设计说明报告.docx` explains the design, classes, collection
choices, file format and concurrency approach in Chinese for the
unit assessor.

## Notes

- The waiting line uses FIFO behaviour.
- A ride refuses to run without an operator, without waiting visitors,
  or while it is closed for inspection.
- A show runs whenever it has an operator, even when the queue is empty.
- The park-wide served total uses `AtomicInteger` so concurrent updates
  are not lost.
- `ExecutorService` is used to run two attractions at the same time.
