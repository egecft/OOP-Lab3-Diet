package diet;

import java.util.*;


/**
 * Represents a takeaway restaurant chain.
 * It allows managing restaurants, customers, and orders.
 */
public class Takeaway {
	private Map<String, Restaurant> restaurants = new TreeMap<>();
	
	private List<Customer> customers = new ArrayList<>();

	/**
	 * Creates a new restaurant with a given name
	 *
	 * @param restaurantName name of the restaurant
	 * @return the new restaurant
	 */
	public Restaurant addRestaurant(String restaurantName) {
		Restaurant r = new Restaurant(restaurantName);
		restaurants.put(restaurantName, r);
		return r;
	}

	/**
	 * Retrieves the names of all restaurants
	 *
	 * @return collection of restaurant names
	 */
	public Collection<String> restaurants() {
		return new ArrayList<>(restaurants.keySet());
	}

	/**
	 * Creates a new customer for the takeaway
	 * @param firstName first name of the customer
	 * @param lastName	last name of the customer
	 * @param email		email of the customer
	 * @param phoneNumber mobile phone number
	 *
	 * @return the object representing the newly created customer
	 */
	public Customer registerCustomer(String firstName, String lastName, String email, String phoneNumber) {
		Customer c = new Customer(firstName, lastName, email, phoneNumber);
		customers.add(c);
		return c;
	}

	/**
	 * Retrieves all registered customers
	 *
	 * @return sorted collection of customers
	 */
	public Collection<Customer> customers(){
		List<Customer> copy = new ArrayList<>(customers);
		copy.sort(Comparator.comparing(Customer::getLastName).thenComparing(Customer::getFirstName));
		return copy;
	}


	/**
	 * Creates a new order for the chain.
	 *
	 * @param customer		 customer issuing the order
	 * @param restaurantName name of the restaurant that will take the order
	 * @param time	time of desired delivery
	 * @return order object
	 */
	public Order createOrder(Customer customer, String restaurantName, String time) {
		Restaurant r = restaurants.get(restaurantName);
		String deliveryTime = r.isOpenAt(time) ? time : r.nextOpeningTime(time);

		Order o = new Order(customer, r, deliveryTime);

		r.addOrder(o);

		return o;
	}

	/**
	 * Find all restaurants that are open at a given time.
	 *
	 * @param time the time with format {@code "HH:MM"}
	 * @return the sorted collection of restaurants
	 */
	public Collection<Restaurant> openRestaurants(String time){
		List<Restaurant> result = new ArrayList<>();

		for (Restaurant r: restaurants.values()) {
			if (r.isOpenAt(time)) {
				result.add(r);
			}
		}
		result.sort(Comparator.comparing(Restaurant::getName));
		return result;
	}
}
