# HLPL2 lab test practice: volcano

> Practice version of the lab retake sheet. The real exam uses its own server and Uploader; here you clone this repository instead and work locally.

## Workflow

1. Clone this project using IntelliJ IDEA's integrated VCS support (File > New > Project from Version Control).
1. **Set** a JDK 25 environment for the project. Check your JDK (SDK) version via File > Project Structure.
1. **Check** whether the *Lombok* plugin is enabled via Help > "Find action" > Plugins. Also enable annotation processing (Settings > Build, Execution, Deployment > Compiler > Annotation Processors).
1. **Implement** your solution in the package `volcano` (see Exercise 01 below).
1. **Run** the `main()` method of your `VolcanoRepository` class to check that the JSON document can be read and printed.

Do not modify the `base` package and `data.json`.

## Highlights of the Announcement

This section summarizes the essential rules of the official announcement.

### Minimum requirement

1. The solution must be compiled using JDK 25.
1. You **must** use the given identifiers: the package's name, the names of the top-level class, the static nested class, the enum, the repository class, and the fields. A missing or differently named class makes the solution uncompilable for the tests, and a differently named field makes the JSON document unreadable.
1. The repository class extends the `Repository` class, implements the `Queries` interface (type parameters: your top-level class, your static nested class, your enum), defines the parameterless constructor, and defines the `main()` method that instantiates the class, reading and printing the given JSON document.
1. All the classes must be declared with the given types (top-level, static nested, enum) and annotated using *Lombok*. It is impossible to replace *Lombok*'s annotations by manually added methods.
1. Only the *Lombok* and *Jackson* annotations allowed by the Announcement can be used. `@JsonProperty` can be used only (and must be used) on the enum constants.
1. The original `Queries` interface and `Repository` class are used for testing: changing them has no effect or results in a syntax error.
1. At most five (5) penalty points must be scored.

### Queries

1. The methods are named `query1()` ... `query6()`: the task is given only by the documentation comment, including the sorting criteria, the result in the case of a tie, and the result if there is none (`null` or the given exception).
1. A query is **perfect** if it passes all the unit tests (several arguments and an empty repository) and follows all the instructions. Grade: two (2) perfect queries are needed to pass; 2, 3, 4, and 5-6 perfect queries mean the grades 2, 3, 4, and 5.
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

# Exercise 01

## The input

You will read a JSON document containing an array of *volcano* objects.

### The object describing a *volcano*

Each object has the following properties:

1. `name`: the name of the *volcano* (JSON type: `string`)
1. `country`: the country of the *volcano* (JSON type: `string`)
1. `type`: the type of the *volcano* (JSON type: `string`)

   This property contains one of the following values:

   1. `"Stratovolcano"`
   1. `"Shield"`
   1. `"Caldera"`
   1. `"Cinder Cone"`
   1. `"Lava Dome"`

1. `elevation`: the elevation in metres of the *volcano* (JSON type: `number`, contains integers)
1. `active`: the activity status of the *volcano* (JSON type: `boolean`)
1. `eruptions`: the eruptions of the *volcano* (JSON type: `array`, contains objects, each element represents an *eruption*)

### The object describing an *eruption*

Each object has the following properties:

1. `code`: the eruption code of the *eruption* (JSON type: `string`)
1. `year`: the year of the *eruption* (JSON type: `number`, contains integers)
1. `explosivity`: the volcanic explosivity index of the *eruption* (JSON type: `number`, contains integers)

## Creating the representation

Define the model classes in the package `volcano` to represent the given JSON document using *Lombok*. The names of the classes and the fields are mandatory.

1. Create the class `Volcano` representing a *volcano*. Follow the given instructions:

   1. Define all the fields having private visibility.
   1. Field `type` must be represented as an enum constant (see the details later).
   1. Field `eruptions` must be represented as a list.
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a setter method for each field. Use the protected visibility.
   1. Generate a `toString()` method which contains only the `name` field.
   1. Two objects are identical if their `name` fields are the same.

1. Create the class `Volcano.Eruption` representing an *eruption* as the public static nested class of the class `Volcano`. Follow the given instructions:

   1. Make the class immutable (having the common features).
   1. Generate a constructor having all the parameters. Use the public visibility.
   1. Generate a constructor having no parameter. Use the package-level visibility.
   1. Generate a getter method for each field. Use the public visibility.
   1. Generate a `toString()` method which contains all the fields.
   1. Two objects are identical if their `code` fields are the same.

1. Create the enum class `Volcano.Type` representing the possible values of the field `type` as the public static nested enum class of the class `Volcano`.

## Extending the `Repository` class

You got the abstract `base.Repository<T>` class that is capable of reading a JSON document using the *Jackson* library, and store the objects in the memory.

1. Define the class `VolcanoRepository` in the package `volcano`.
1. Extend the `Repository` class as the following:

   1. provide the class `Volcano` as its generic type parameter
   1. define a parameterless constructor to support the instantiation of your class

1. Test your solution as the following:

   1. you have the `data.json` sample JSON document in your `src/main/resources` folder
   1. define a `main()` method in the `VolcanoRepository` class
   1. instantiate a single instance of the `VolcanoRepository` class to check whether the sample JSON document could be read

## Implementing the `Queries` interface

Implement the `base.Queries<T, U, V>` interface by the `VolcanoRepository` class, follow the documentation comments:

1. Provide the class `Volcano` as the value for the parameter `T`.
1. Provide the class `Volcano.Eruption` as the value for the parameter `U`.
1. Provide the enum class `Volcano.Type` as the value for the parameter `V`.

## Disclaimer

<div class="alert alert-info">
In this exercise sheet, ChatGPT and/or Claude generated the content of the sample JSON document, and the data is fictional. Thus, we do not have any responsibility for containing unreal examples.
</div>

---

## More exercises

- [exercise-02-library](exercise-02-library/README.md): a different example (books, loans, genres). It is a separate Maven project: open the `exercise-02-library` folder in IntelliJ (File > Open).
- [exercise-03-flight](exercise-03-flight/README.md): another example (flights, passengers, aircraft). Also a separate Maven project: open the `exercise-03-flight` folder in IntelliJ (File > Open).
