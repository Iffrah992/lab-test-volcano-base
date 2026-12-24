# HLPL2 lab test practice: library (exercise 2)

> Practice sheet, different example from the volcano exercise. This folder is a **self-contained Maven project**: in IntelliJ use File > Open and select this `exercise-02-library` folder.

## Workflow

1. Clone the repository using IntelliJ IDEA's integrated VCS support, then open the `exercise-02-library` folder as the project.
1. **Set** a JDK 25 environment for the project (File > Project Structure).
1. **Check** whether the *Lombok* plugin is enabled (Help > "Find action" > Plugins) and annotation processing is on.
1. **Implement** your solution in the package `library`.
1. **Run** the `main()` method of your `BookRepository` class to check that the JSON document can be read and printed.

Do not modify the `base` package and `data.json`.

## Highlights of the Announcement

### Minimum requirement

1. The solution must be compiled using JDK 25.
1. You **must** use the given identifiers: the package's name, the names of the top-level class, the static nested class, the enum, the repository class, and the fields. A differently named field makes the JSON document unreadable.
1. The repository class extends the `Repository` class, implements the `Queries` interface (type parameters: your top-level class, your static nested class, your enum), defines the parameterless constructor, and defines the `main()` method that instantiates the class, reading and printing the given JSON document.
1. All the classes must be declared with the given types and annotated using *Lombok*. It is impossible to replace *Lombok*'s annotations by manually added methods.
1. `@JsonProperty` can be used only (and must be used) on the enum constants.
1. The original `Queries` interface and `Repository` class are used for testing: do not change them.
1. At most five (5) penalty points must be scored.

### Queries

1. The methods are named `query1()` ... `query6()`: the task is given only by the documentation comment, including the sorting criteria, the result in the case of a tie, and the result if there is none (`null` or the given exception).
1. A query is **perfect** if it passes all the unit tests (several arguments and an empty repository) and follows all the instructions. Two perfect queries are needed to pass; 2, 3, 4, and 5-6 perfect queries mean the grades 2, 3, 4, and 5.
1. Use loops and conditions only: streams, lambda expressions, method references, and any other functional programming tool are forbidden.
1. `getAll()` returns an unmodifiable `List`: create a new collection for the result, and do not modify the objects either.

### Penalty points

| Type of mistake | Penalty point(s) / occurrence |
|---|---|
| Any mandatory step fails | 100 points |
| A wrong identifier | 2 points |
| A *Lombok*-generated method is missing | 4 points |
| A forbidden *Lombok*-generated method is present | 4 points |
| A *Lombok*-generated method has a wrong body | 2 points |
| A *Lombok*-generated method has a wrong visibility | 2 points |
| A wrong/missing manual modifier | 1 points |
| Raw usage of the `Comparable` or `Comparator` interface | 3 points |

Footnotes:

1. A field of a wrong type (e.g. `String` instead of `int`, or a list instead of an array) counts as a wrong identifier. Wrapper types cannot be used for the fields.
1. Each *Lombok*-generated method counts separately. A method is forbidden if the instructions do not ask for it. Wrong `hashCode()` and `equals()` methods count as one.
1. Each raw usage of `Comparable` or `Comparator` counts separately.

---

# Exercise 02

## The input

You will read a JSON document containing an array of *book* objects.

### The object describing a *book*

Each object has the following properties:

1. `isbn`: the ISBN of the *book* (JSON type: `string`)
1. `title`: the title of the *book* (JSON type: `string`)
1. `author`: the author of the *book* (JSON type: `string`)
1. `genre`: the genre of the *book* (JSON type: `string`)

   This property contains one of the following values:

   1. `"Science Fiction"`
   1. `"Fantasy"`
   1. `"Mystery"`
   1. `"History"`
   1. `"Biography"`

1. `pages`: the number of pages of the *book* (JSON type: `number`, contains integers)
1. `published`: the publication year of the *book* (JSON type: `number`, contains integers)
1. `available`: whether the *book* is available now (JSON type: `boolean`)
1. `loans`: the loans of the *book* (JSON type: `array`, contains objects, each element represents a *loan*)

### The object describing a *loan*

Each object has the following properties:

1. `loanId`: the identifier of the *loan* (JSON type: `string`)
1. `member`: the name of the member who borrowed the *book* (JSON type: `string`)
1. `year`: the year of the *loan* (JSON type: `number`, contains integers)
1. `days`: the duration of the *loan* in days (JSON type: `number`, contains integers)

## Creating the representation

Define the model classes in the package `library` to represent the given JSON document using *Lombok*. The names of the classes and the fields are mandatory.

1. Create the class `Book` representing a *book*. Follow the given instructions:

   1. Define all the fields having private visibility.
   1. Field `genre` must be represented as an enum constant (see the details later).
   1. Field `loans` must be represented as a list.
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a setter method **only for the field `available`**. Use the public visibility.
   1. Generate a `toString()` method which contains all the fields except the `loans` field.
   1. Two objects are identical if their `isbn` fields are the same.

1. Create the class `Book.Loan` representing a *loan* as the public static nested class of the class `Book`. Follow the given instructions:

   1. Make the class immutable (having the common features).
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a `toString()` method which contains all the fields.
   1. Two objects are identical if their `loanId` fields are the same.

1. Create the enum class `Book.Genre` representing the possible values of the field `genre` as the public static nested enum class of the class `Book`.

## Extending the `Repository` class

You got the abstract `base.Repository<T>` class that is capable of reading a JSON document using the *Jackson* library, and store the objects in the memory.

1. Define the class `BookRepository` in the package `library`.
1. Extend the `Repository` class as the following:

   1. provide the class `Book` as its generic type parameter
   1. define a parameterless constructor to support the instantiation of your class

1. Test your solution as the following:

   1. you have the `data.json` sample JSON document in your `src/main/resources` folder
   1. define a `main()` method in the `BookRepository` class
   1. instantiate a single instance of the `BookRepository` class to check whether the sample JSON document could be read

## Implementing the `Queries` interface

Implement the `base.Queries<T, U, V>` interface by the `BookRepository` class, follow the documentation comments:

1. Provide the class `Book` as the value for the parameter `T`.
1. Provide the class `Book.Loan` as the value for the parameter `U`.
1. Provide the enum class `Book.Genre` as the value for the parameter `V`.

## Disclaimer

<div class="alert alert-info">
In this exercise sheet, ChatGPT and/or Claude generated the content of the sample JSON document, and the data is fictional. Thus, we do not have any responsibility for containing unreal examples.
</div>
