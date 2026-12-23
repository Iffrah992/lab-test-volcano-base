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

## Rules

1. The solution must be compiled using JDK 25. Open the project in IntelliJ IDEA with the *Lombok* plugin enabled.
1. Do not modify the `base` package and `data.json`.
1. Use loops and conditions only: streams, lambda expressions, method references, and any other functional programming tool are forbidden.
1. `getAll()` returns an unmodifiable list: create a new collection for the result, and do not modify the objects either.
1. Only the *Lombok* annotations can be used (`@JsonProperty` can be used only on the enum constants).

## Disclaimer

<div class="alert alert-info">
In this exercise sheet, ChatGPT and/or Claude generated the content of the sample JSON document, and the data is fictional. Thus, we do not have any responsibility for containing unreal examples.
</div>
