# lab-test-volcano-base

Practice project in the style of the HLPL2 lab test: JSON of volcanoes, you write the model, the repository and the queries from scratch.

Open in IntelliJ IDEA with JDK 25 and the Lombok plugin enabled. **Do not modify the `base` package and `data.json`.**

## The input
A JSON array of *volcano* objects:
1. `name` (string), `country` (string)
2. `type` (string): `"Stratovolcano"`, `"Shield"`, `"Caldera"`, `"Cinder Cone"`, `"Lava Dome"`
3. `elevation` (integer, metres), `active` (boolean)
4. `eruptions` (array of *eruption* objects): `code` (string), `year` (integer), `explosivity` (integer)

## Task 1: the model (package `volcano`; names are mandatory)
**`Volcano`**
1. All fields private.
2. `type` is an enum constant; `eruptions` is a **list**.
3. Public all-args constructor; package-level no-args constructor.
4. Public getter for each field; **protected** setter for each field.
5. `toString()` contains only `name`.
6. Two objects are identical if their `name` is the same.

**`Volcano.Eruption`** (public static nested class)
1. Immutable (private final fields, class cannot be extended).
2. Public all-args constructor; package-level no-args constructor.
3. Public getters; `toString()` contains all fields.
4. Identical if `code` is the same.

**`Volcano.Type`** (public static nested enum): the five values above.
Hint: `"Cinder Cone"` and `"Lava Dome"` contain a space, so `@JsonProperty` is needed on those constants (the only allowed use of Jackson annotations).

## Task 2: `VolcanoRepository` (package `volcano`)
1. Extends `Repository<Volcano>`, parameterless constructor.
2. `main()` that instantiates it and prints it, to check the JSON loads.

## Task 3: implement `Queries<Volcano, Volcano.Eruption, Volcano.Type>`
Follow the Javadoc in `base/Queries.java`. Query 3 needs a public top-level `VolcanoComparator` class; query 2 needs `Comparable` on `Volcano`.

## Rules (as in the real test)
- Use loops and conditions only: **no streams, lambdas, method references**.
- `getAll()` is unmodifiable: copy it before sorting; never modify the objects.
- Only Lombok annotations (and `@JsonProperty` on enum constants) are allowed.
