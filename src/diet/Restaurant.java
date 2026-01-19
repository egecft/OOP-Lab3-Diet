package diet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant {
	private String name;

	private Map<String, Menu> menus = new TreeMap<>();     // store menus by name

	private List<TimeInterval> hours = new ArrayList<>();  // store time intervals

	private List<Order> orders = new ArrayList<>();        // store orders

	public Restaurant(String name) {
		this.name = name;
	}

	private static class TimeInterval {
		int start;
		int end;

		public TimeInterval(int start, int end) {
			this.start = start;
			this.end = end;
		}
	}
	
	private static int toMinutes(String time) {
		String[] parts = time.split(":");
		int hours = Integer.parseInt(parts[0]);
		int minutes = Integer.parseInt(parts[1]);
		return hours * 60 + minutes;
	}

	private static String fromMinutes(int minutes) {
		int h = (minutes / 60) % 24;
		int m = minutes % 60;
		return String.format("%02d:%02d", h, m);
	}

	public static String normalizeTime(String time) {
		return fromMinutes(toMinutes(time));
	}

	public void addOrder(Order o) {
		orders.add(o);
	}

	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return name;
	}

	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	public void setHours(String ... hm) {
		for (int i=0; i<hm.length; i+=2) {
			int start = toMinutes(hm[i]);
			int end = toMinutes(hm[i+1]);
			hours.add(new TimeInterval(start, end));
		}
	}

	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time){
		int t  = toMinutes(time);
		
		for (TimeInterval interval: hours) {
			if (interval.start < interval.end) {
				// normal time interval
				if (t >= interval.start && t < interval.end) {
					return true;
				}
			} 
			else {
				// end time past midnight since the end time is smaller than start time
				if (t >= interval.start || t < interval.end) {
					return true;
				} 
			}
		}
		return false;
	}

	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu	the menu
	 */
	public void addMenu(Menu menu) {
		menus.put(menu.getName(), menu);
	}

	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name	name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		return menus.get(name);
	}

	/**
	 * Retrieve all order with a given status with all the relative details in text format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */
public String ordersWithStatus(OrderStatus status) {
	List<Order> filtered = new ArrayList<>();
	for (Order o : orders) {
		if (o.getStatus() == status) filtered.add(o);
	}

	// Sort by last+first, then time
	filtered.sort(Comparator
			.comparing((Order o) -> o.getCustomer().getLastName() + o.getCustomer().getFirstName())
			.thenComparing(o -> toMinutes(o.getTime()))
	);

	StringBuilder sb = new StringBuilder();
	for (int i = 0; i < filtered.size(); i++) {
		if (i > 0) sb.append("\n"); // EXACTLY one newline between orders
		sb.append(filtered.get(i).toString().trim());
	}
	return sb.toString();
}

	public String nextOpeningTime(String time) {
		int t = toMinutes(time);

		if (isOpenAt(time)) return normalizeTime(time);

		// find next start that is >= t
		int best = Integer.MAX_VALUE;
		for (TimeInterval interval : hours) {
			int start = interval.start;
			if (start >= t && start < best) best = start;
		}

		if (best != Integer.MAX_VALUE) return fromMinutes(best);

		// otherwise chose earliest opening of the day
		int earliest = Integer.MAX_VALUE;
		for (TimeInterval interval : hours) {
			if (interval.start < earliest) earliest = interval.start;
		}
		return fromMinutes(earliest);
	}


}
