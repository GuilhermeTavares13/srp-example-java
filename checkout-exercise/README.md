# Online Store Checkout Exercise

Build a Java checkout that prices merchandise, quotes shipping, and records an order. Start with one class, then refactor it behind a facade after a pricing change reveals a bug.

## 1. Build the first checkout

Represent an order with an ID and a merchandise subtotal. Give your checkout three operations:

- **Merchandising** sets the merchandise price. Initially, it equals the subtotal.
- **Fulfillment** sets the shipping fee. Shipping is free for subtotals of $50 or more and costs $6 otherwise.
- **Order operations** records the order. For this exercise, print a confirmation that includes the order ID.

Have pricing and shipping use one shared helper that initially returns the subtotal. Run a checkout for order A-101 with a $60 subtotal. It should show a $60 merchandise price, $0 shipping, and a confirmation for A-101.

## 2. Reproduce the bug

Merchandising introduces a $15 discount for orders with a subtotal of $50 or more. Fulfillment still bases free shipping on the original subtotal.

Apply the discount in the shared helper and run A-101 again. The merchandise price should drop to $45, but shipping will incorrectly rise to $6. Explain why before you refactor.

## 3. Refactor behind a facade

Separate the three responsibilities and give the caller one checkout facade that delegates the three operations. Choose the class names and method signatures yourself. Use the facade from your demo to verify these results with the promotion active:

| Original subtotal | Merchandise price | Shipping fee |
| --- | --- | --- |
| $40 | $40 | $6 |
| $50 | $35 | $0 |
| $60 | $45 | $0 |

Verify that recording an order prints its ID. Then temporarily change the discount to $20 in the pricing implementation and rerun the $60 case. The merchandise price should become $40 and shipping should still be $0. Restore the $15 discount when you finish.
