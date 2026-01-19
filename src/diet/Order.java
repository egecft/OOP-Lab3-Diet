package diet;

import java.util.Map;
import java.util.TreeMap;

/**
 * Represents and order issued by an {@link Customer} for a {@link Restaurant}.
 *
 * When an order is printed to a string is should look like:
 * <pre>
 *  RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : DELIVERY(HH:MM):
 *  	MENU_NAME_1->MENU_QUANTITY_1
 *  	...
 *  	MENU_NAME_k->MENU_QUANTITY_k
 * </pre>
 */
public class Order {
	private Customer customer;         // who placed the order
	private Restaurant restaurant;     // which restaurant will prepare
	private String time;               // scheduled delivery time

	private Map<String, Integer> menus = new TreeMap<>();

	private PaymentMethod paymentMethod = PaymentMethod.CASH;
	private OrderStatus status = OrderStatus.ORDERED;

	private static String normalizeTime(String time) {
		String[] parts = time.split(":");
		int h = Integer.parseInt(parts[0]);
		int m = Integer.parseInt(parts[1]);
		return String.format("%02d:%02d", h, m);
	}

	public Order(Customer customer, Restaurant restaurant, String time) {
		this.customer = customer;
		this.restaurant = restaurant;
		this.time = normalizeTime(time);
	}

	/**
	 * Possible order statuses
	 */
	public enum OrderStatus {
		ORDERED, READY, DELIVERED
	}

	/**
	 * Accepted payment methods
	 */
	public enum PaymentMethod {
		PAID, CASH, CARD
	}

	/**
	 * Set payment method
	 * @param pm the payment method
	 */
	public void setPaymentMethod(PaymentMethod pm) {
		this.paymentMethod = pm;
	}

	/**
	 * Retrieves current payment method
	 * @return the current method
	 */
	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * Set the new status for the order
	 * @param os new status
	 */
	public void setStatus(OrderStatus os) {
		this.status = os;
	}

	/**
	 * Retrieves the current status of the order
	 *
	 * @return current status
	 */
	public OrderStatus getStatus() {
		return status;
	}

	public Customer getCustomer() {
    	return customer;
	}

	public String getTime() {
		return time;
	}

	/**
	 * Add a new menu to the order with a given quantity
	 *
	 * @param menu	menu to be added
	 * @param quantity quantity
	 * @return the order itself (allows method chaining)
	 */
	public Order addMenus(String menu, int quantity) {
		menus.put(menu, quantity);
		return this;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append(restaurant.getName()).append(", ")
		.append(customer.getFirstName()).append(" ")
		.append(customer.getLastName()).append(" : (")
		.append(time).append("):\n");

		for (Map.Entry<String, Integer> entry: menus.entrySet()) {
			sb.append("\t").append(entry.getKey())
			.append("->").append(entry.getValue())
			.append("\n");
		}

		return sb.toString();
	}
	
}
