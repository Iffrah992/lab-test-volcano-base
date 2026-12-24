# HLPL2 lab test practice: flight (exercise 3)

> Practice sheet, a different example from the volcano and library exercises. This folder is a **self-contained Maven project**: in IntelliJ use File > Open and select this `exercise-03-flight` folder.

## Workflow

1. Clone the repository using IntelliJ IDEA's integrated VCS support, then open the `exercise-03-flight` folder as the project.
1. **Set** a JDK 25 environment for the project (File > Project Structure).
1. **Check** whether the *Lombok* plugin is enabled (Help > "Find action" > Plugins) and annotation processing is on.
1. **Implement** your solution in the package `flight`.
1. **Run** the `main()` method of your `FlightRepository` class to check that the JSON document can be read and printed.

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
1. Each *Lombok*-generated method counts separately. A method is forbidden if the instructions do not ask for it (e.g. a setter of an immutable class). Wrong `hashCode()` and `equals()` methods count as one.
1. Each raw usage of `Comparable` or `Comparator` counts separately.

---

# Exercise 03

## The input

You will read a JSON document containing an array of *flight* objects.

### The object describing a *flight*

Each object has the following properties:

1. `code`: the code of the *flight* (JSON type: `string`)
1. `origin`: the departure city of the *flight* (JSON type: `string`)
1. `destination`: the arrival city of the *flight* (JSON type: `string`)
1. `aircraft`: the aircraft of the *flight* (JSON type: `string`)

   This property contains one of the following values:

   1. `"Boeing 737"`
   1. `"Airbus A320"`
   1. `"Airbus A350"`
   1. `"Embraer E190"`
   1. `"ATR 72"`

1. `distance`: the distance in kilometres of the *flight* (JSON type: `number`, contains integers)
1. `delayed`: whether the *flight* is delayed (JSON type: `boolean`)
1. `price`: the ticket price of the *flight* (JSON type: `number`, contains floating-point numbers)
1. `passengers`: the passengers of the *flight* (JSON type: `array`, contains objects, each element represents a *passenger*)

### The object describing a *passenger*

Each object has the following properties:

1. `passport`: the passport number of the *passenger* (JSON type: `string`)
1. `name`: the name of the *passenger* (JSON type: `string`)
1. `age`: the age of the *passenger* (JSON type: `number`, contains integers)
1. `baggage`: the weight of the baggage in kilograms (JSON type: `number`, contains floating-point numbers)

## Creating the representation

Define the model classes in the package `flight` to represent the given JSON document using *Lombok*. The names of the classes and the fields are mandatory.

1. Create the class `Flight` representing a *flight*. Follow the given instructions:

   1. Make the class immutable (guarantee that the fields are invisible from outside of the class and cannot be modified, and the class cannot be extended).
   1. Field `aircraft` must be represented as an enum constant (see the details later).
   1. Field `passengers` must be represented as an array.
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a `toString()` method which contains only the fields `code`, `origin`, and `destination`.
   1. Two objects are identical if their `code` fields are the same.

1. Create the class `Flight.Passenger` representing a *passenger* as the public static nested class of the class `Flight`. Follow the given instructions:

   1. Define all the fields having private visibility.
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a setter method for each field. Use the protected visibility.
   1. Generate a `toString()` method which contains only the `name` field.
   1. Two objects are identical if their `passport` fields are the same.

1. Create the enum class `Flight.Aircraft` representing the possible values of the field `aircraft` as the public static nested enum class of the class `Flight`.

## Extending the `Repository` class

You got the abstract `base.Repository<T>` class that is capable of reading a JSON document using the *Jackson* library, and store the objects in the memory.

1. Define the class `FlightRepository` in the package `flight`.
1. Extend the `Repository` class as the following:

   1. provide the class `Flight` as its generic type parameter
   1. define a parameterless constructor to support the instantiation of your class

1. Test your solution as the following:

   1. you have the `data.json` sample JSON document in your `src/main/resources` folder
   1. define a `main()` method in the `FlightRepository` class
   1. instantiate a single instance of the `FlightRepository` class to check whether the sample JSON document could be read

## Implementing the `Queries` interface

Implement the `base.Queries<T, U, V>` interface by the `FlightRepository` class, follow the documentation comments:

1. Provide the class `Flight` as the value for the parameter `T`.
1. Provide the class `Flight.Passenger` as the value for the parameter `U`.
1. Provide the enum class `Flight.Aircraft` as the value for the parameter `V`.

## Disclaimer

<div class="alert alert-info">
In this exercise sheet, ChatGPT and/or Claude generated the content of the sample JSON document, and the data is fictional. Thus, we do not have any responsibility for containing unreal examples.
</div>
