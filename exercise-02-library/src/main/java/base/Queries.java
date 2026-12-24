package base;

import lombok.NonNull;

import java.util.List;
import java.util.Map;

/**
 * Defines queries for your {@link Repository} implementation.
 *
 * @param <T> the type of your top-level class
 * @param <U> the type of your static nested class
 * @param <V> the type of your enumerated class
 */
public interface Queries<T, U, V extends Enum<V>> {

    /**
     * Returns the total number of pages of all the books that are available.
     *
     * @return the result
     * @throws EmptyResultException if there are no <i>books</i>
     */
    int query1() throws EmptyResultException;

    /**
     * Returns the sorted copy of the books using the {@link Comparable} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the genre of the <i>book</i> (descending)
     *     <li> the number of pages of the <i>book</i> (ascending)
     *     <li> the title of the <i>book</i> (ascending)
     * </ol>
     * </p>
     *
     * <p>
     * Notes:
     * <ol>
     *     <li>The method cannot modify the original list.
     *     <li>This task includes the implementation of the {@link Comparable} interface in your model class due to its nature.
     * </ol>
     * </p>
     *
     * @return the result
     */
    List<T> query2();

    /**
     * Returns the sorted copy of the books using the {@link java.util.Comparator} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the publication year of the <i>book</i> (descending)
     *     <li> the author of the <i>book</i> (descending)
     *     <li> the title of the <i>book</i> (ascending)
     * </ol>
     * </p>
     *
     * <p>
     * Notes:
     * <ol>
     *     <li>The method cannot modify the original list.
     *     <li>The {@link java.util.Comparator} interface must be implemented as a public top-level class in its own source file.
     * </ol>
     * </p>
     *
     * @return the result
     */
    List<T> query3();

    /**
     * Returns the loan that has the longest duration (in days) among all the loans of all the books.
     * If more loans have the longest duration, the last one is returned.
     *
     * @return the result
     * @throws NotFoundException if there are no <i>loans</i>
     */
    U query4() throws NotFoundException;

    /**
     * Returns all the books that have the given genre and have been borrowed at least once by the given member.
     *
     * @param genre the genre
     * @param member the name of the member
     * @return the result
     */
    List<T> query5(
            @NonNull V genre,
            @NonNull String member);

    /**
     * Returns a dictionary that maps each genre to the total number of pages of its books.
     * The genres without books are not included.
     *
     * @return the result
     */
    Map<V, Integer> query6();
}
