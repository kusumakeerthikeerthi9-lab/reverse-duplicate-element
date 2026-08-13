# Remove Duplicate Elements in Java

## Description

This project is a simple Java program that removes duplicate elements from an array.

The program accepts elements from the user and displays both the original array and the array after removing duplicate elements.

## Features

- Accepts array elements from the user
- Removes duplicate elements
- Maintains the original order
- Displays the original array
- Displays the unique elements

## Technology Used

- Java
- Scanner
- LinkedHashSet
- Arrays

## How It Works

The program stores the input elements in an array.

A LinkedHashSet is then used to remove duplicate elements while maintaining the original insertion order.

## Example

Input:

Enter number of elements: 8

Enter the elements:

10 20 10 30 20 40 30 50

Output:

Original Array:
[10, 20, 10, 30, 20, 40, 30, 50]

Array after removing duplicates:
[10, 20, 30, 40, 50]

## How to Run

Compile:

javac src/RemoveDuplicates.java

Run:

java -cp src RemoveDuplicates

## Author

Java Beginner Project