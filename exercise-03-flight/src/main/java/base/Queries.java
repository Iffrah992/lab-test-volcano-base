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
     * Returns the highest ticket price among the flights that are delayed.
     *
     * @return the result
     * @throws NoResultException if there are no delayed <i>flights</i>
     */
    double query1() throws NoResultException;

    /**
     * Returns the sorted copy of the flights using the {@link Comparable} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the distance in kilometres of the <i>flight</i> (descending)
     *     <li> the origin of the <i>flight</i> (ascending)
     *     <li> the code of the <i>flight</i> (ascending)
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
     * Returns the sorted copy of the flights using the {@link java.util.Comparator} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the destination of the <i>flight</i> (ascending)
     *     <li> the ticket price of the <i>flight</i> (descending)
     *     <li> the code of the <i>flight</i> (descending)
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
     * Returns the oldest passenger among the passengers of all the flights.
     * If more passengers have the greatest age, the first one is returned.
     * Returns <code>null</code> if there are no <i>passengers</i>.
     *
     * @return the result
     */
    U query4();

    /**
     * Returns all the flights that use the given aircraft and have at least one passenger
     * whose baggage is heavier than the given weight (strictly).
     *
     * @param aircraft the aircraft
     * @param weight the weight limit in kilograms
     * @return the result
     */
    List<T> query5(
            @NonNull V aircraft,
            double weight);

    /**
     * Returns a dictionary that maps each destination to the total number of passengers
     * of the flights going to that destination.
     * The destinations of the flights without passengers are also included (with the value 0, if no other flight goes there).
     *
     * @return the result
     */
    Map<String, Integer> query6();
}
