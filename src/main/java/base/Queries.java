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
     * Returns the smallest year of all the eruptions.
     *
     * @return the result
     * @throws NoResultException if there are no <i>eruptions</i>
     */
    int query1() throws NoResultException;

    /**
     * Returns the sorted copy of the volcanos using the {@link Comparable} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the elevation in metres of the <i>volcano</i> (ascending)
     *     <li> the activity status of the <i>volcano</i> (ascending)
     *     <li> the name of the <i>volcano</i> (ascending)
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
     * Returns the sorted copy of the volcanos using the {@link java.util.Comparator} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the elevation in metres of the <i>volcano</i> (descending)
     *     <li> the country of the <i>volcano</i> (descending)
     *     <li> the name of the <i>volcano</i> (ascending)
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
     * Returns the eruption that has the greatest year among all the eruptions.
     * If more eruptions have the greatest value, the first one is returned.
     * Returns <code>null</code> if there are no <i>eruptions</i>.
     *
     * @return the result
     */
    U query4();

    /**
     * Returns all the volcanos that have the given type but do not have any eruption with the given code.
     *
     * @param type the type
     * @param code the eruption code of the eruption
     * @return the result
     */
    List<T> query5(
            @NonNull V type,
            @NonNull String code);

    /**
     * Returns a dictionary that maps each type to the name of the first corresponding volcano.
     * The types without volcanos are not included.
     *
     * @return the result
     */
    Map<V, String> query6();
}
