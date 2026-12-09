
import java.util.Locale;

/**
 * Exercise (Chapter 13: Refactoring Techniques) — cleaning up a long method.
 */
public class OrderSummary {

  private static final double TAX_RATE = 0.13;
  private static final double DISCOUNT_THRESHOLD = 200.0;
  private static final double DISCOUNT_RATE = 0.10;
  private static final double PREMIUM_ITEM_THRESHOLD = 100.0;

  /**
   * Builds a human-readable, multi-line summary of an order.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item, in order
   * @param itemPrices the price of each item, in the same order as itemNames
   * @return the formatted summary, with lines separated by newlines
   */
  public static String summarize(String customer, String[] itemNames, double[] itemPrices) {

    // Calculate the subtotal.
    double subtotal = calculateSubtotal(itemPrices);

    // Count the premium items.
    int premiumCount = countPremiumItems(itemPrices);

    // Calculate the discount.
    double discount = 0.0;
    if (subtotal > DISCOUNT_THRESHOLD) {
      discount = subtotal * DISCOUNT_RATE;
    }

    // Calculate tax and total.
    double taxable = subtotal - discount;
    double tax = taxable * TAX_RATE;
    double total = taxable + tax;

    // Build and return the report.
    return buildReport(customer, itemNames, itemPrices, premiumCount,
            subtotal, discount, tax, total);
  }

  /**
   * Calculates the total price of all items.
   *
   * @param itemPrices the prices of the items
   * @return the subtotal
   */
  private static double calculateSubtotal(double[] itemPrices) {
    double subtotal = 0.0;

    for (int i = 0; i < itemPrices.length; i++) {
      subtotal += itemPrices[i];
    }

    return subtotal;
  }

  /**
   * Counts the number of premium items.
   *
   * @param itemPrices the prices of the items
   * @return the number of premium items
   */
  private static int countPremiumItems(double[] itemPrices) {
    int premiumCount = 0;

    for (int i = 0; i < itemPrices.length; i++) {
      if (itemPrices[i] >= PREMIUM_ITEM_THRESHOLD) {
        premiumCount++;
      }
    }

    return premiumCount;
  }

  /**
   * Formats a single item line for the report.
   *
   * @param itemName the name of the item
   * @param itemPrice the price of the item
   * @return the formatted item line
   */
  private static String formatItemLine(String itemName, double itemPrice) {
    return String.format(Locale.US, "%s: $%.2f\n", itemName, itemPrice);
  }

  /**
   * Builds the complete order summary report.
   *
   * @param customer the customer's name
   * @param itemNames the names of the items
   * @param itemPrices the prices of the items
   * @param premiumCount the number of premium items
   * @param subtotal the subtotal before discounts
   * @param discount the discount amount
   * @param tax the tax amount
   * @param total the final total
   * @return the formatted order summary
   */
  private static String buildReport(String customer, String[] itemNames,
                                    double[] itemPrices, int premiumCount,
                                    double subtotal, double discount,
                                    double tax, double total) {
    StringBuilder report = new StringBuilder();

    report.append("Order summary for ").append(customer).append("\n");
    report.append("----------------------\n");

    for (int i = 0; i < itemNames.length; i++) {
      report.append(formatItemLine(itemNames[i], itemPrices[i]));
    }

    report.append(String.format(Locale.US, "Items: %d\n", itemNames.length));
    report.append(String.format(Locale.US, "Premium items: %d\n", premiumCount));
    report.append(String.format(Locale.US, "Subtotal: $%.2f\n", subtotal));
    report.append(String.format(Locale.US, "Discount: $%.2f\n", discount));
    report.append(String.format(Locale.US, "Tax: $%.2f\n", tax));
    report.append(String.format(Locale.US, "Total: $%.2f", total));

    return report.toString();
  }
}