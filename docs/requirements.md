# Requirements: E-Commerce Application
 
This document turns the problem statement into a feature list, user stories and acceptance criteria.
 
**User roles**
- **Guest:** not logged in. Can register, log in and browse products.
- **User:** a registered customer.
- **Admin:** manages users, products and orders.
 
**Story format:** *As a [role], I want [feature], so that [reason].*
 
---
 
## 1. Application Startup
 
### US-01: Startup logo
As a developer or admin, I want the company logo printed in the console when the application starts, so that the application is clearly identified.
 
**Acceptance criteria**
- The logo appears in the console every time the application starts.
- Startup continues normally after the logo is shown.
 
---
 
## 2. Registration and Login
 
### US-02: Register
As a new user, I want to register with my first name, last name, email, password and shipping address, so that I can shop on the site.
 
**Acceptance criteria**
- All fields are mandatory and validated (valid email format, password minimum length).
- Registering with an email that already exists shows a friendly error.
- The password is stored hashed (BCrypt), never as plain text.
- A new account gets the `USER` role by default.
 
### US-03: Login
As a registered user, I want to log in securely, so that I can access my cart, orders and profile.
 
**Acceptance criteria**
- Correct email and password returns a JWT token.
- Wrong credentials return a clear "invalid email or password" message.
- A disabled account cannot log in.
- Private endpoints return 401 without a valid token.
 
---
 
## 3. User Management (Admin)
 
### US-04: View users
As an admin, I want to see a list of all users, so that I can manage accounts.
 
**Acceptance criteria**
- Only admins can access this list. A normal user gets 403.
- The list never shows passwords.
 
### US-05: Enable or disable an account
As an admin, I want to enable or disable a user account, so that I can block misuse.
 
**Acceptance criteria**
- A disabled user cannot log in.
- An admin cannot disable their own account.
 
### US-06: Manage permissions
As an admin, I want to change a user's role, so that I can give or remove admin rights.
 
**Acceptance criteria**
- Role changes take effect on the user's next login.
- There is always at least one admin in the system.
 
---
 
## 4. Product Management
 
### US-07: Add a product
As an admin, I want to add a product with name, description, price, quantity, category and images, so that customers can buy it.
 
**Acceptance criteria**
- Name, price, quantity and category are mandatory.
- Price must be greater than 0 and quantity cannot be negative.
- Only admins can add products.
 
### US-08: Edit a product
As an admin, I want to edit product details, so that information and stock stay correct.
 
**Acceptance criteria**
- Editing a product that does not exist returns "product not found".
- The same validation rules as adding a product apply.
 
### US-09: Delete a product
As an admin, I want to delete a product, so that it is no longer sold.
 
**Acceptance criteria**
- Deleted products no longer appear in listings or search.
- Old orders that contain the product still show correctly (soft delete).
- Deleted products are removed or flagged in existing carts.
 
### US-10: Categories
As an admin, I want to organize products into categories, so that customers can browse easily.
 
**Acceptance criteria**
- Admin can add, rename and delete categories.
- A category that still has products cannot be deleted.
 
### US-11: Product images
As an admin, I want to upload one or more images for a product, so that customers can see it.
 
**Acceptance criteria**
- Only image files (jpg, png) under a size limit are accepted.
- Invalid files return a friendly error.
 
---
 
## 5. Browse and Search
 
### US-12: Browse products
As a user, I want to see a paginated list of products, so that I can browse the catalogue.
 
**Acceptance criteria**
- Each product shows name, price, image and category.
- Pagination parameters (page, size) work.
 
### US-13: Search by name
As a user, I want to search products by name, so that I can find what I need quickly.
 
**Acceptance criteria**
- Search is case-insensitive and supports partial matches.
- No results returns an empty list with a clear message, not an error.
 
### US-14: Filter by category
As a user, I want to filter products by category, so that I can browse one type of product.
 
**Acceptance criteria**
- Selecting a category shows only its products.
- Category filter and name search can be combined.
 
### US-15: Sort products
As a user, I want to sort products by price or name, so that I can compare them.
 
**Acceptance criteria**
- Ascending and descending order both work.
 
---
 
## 6. Shopping Cart
 
### US-16: Add to cart
As a user, I want to add a product to my cart, so that I can buy it later.
 
**Acceptance criteria**
- Requested quantity cannot be more than available stock.
- Adding the same product again increases its quantity instead of creating a duplicate line.
- An out-of-stock product cannot be added.
 
### US-17: View cart
As a user, I want to see my cart with item quantities and the total price, so that I know what I will pay.
 
**Acceptance criteria**
- Each line shows product name, unit price, quantity and line total.
- The grand total is calculated correctly.
- An empty cart shows a friendly "cart is empty" message.
 
### US-18: Update or remove items
As a user, I want to change quantities or remove items, so that my cart matches what I want to buy.
 
**Acceptance criteria**
- Quantity of 0 or less is rejected (or removes the item, as decided).
- The total updates after every change.
 
### US-19: Persistent cart
As a registered user, I want my cart to stay saved when I log out and log in again, so that I do not lose my items.
 
**Acceptance criteria**
- Cart is stored in the database against the user.
- After re-login, the same items and quantities are shown.
 
---
 
## 7. Checkout
 
### US-20: Shipping details and delivery option
As a user, I want to choose a shipping address and a delivery option (Standard or Express) at checkout, so that my order arrives the way I prefer.
 
**Acceptance criteria**
- User can pick a saved address or enter a new one.
- Express delivery adds a higher delivery charge and a shorter delivery estimate.
 
### US-21: Payment options
As a user, I want to choose from multiple payment options (COD, UPI, Card), so that I can pay my preferred way.
 
**Acceptance criteria**
- Payment method is saved with the order.
- Payments are simulated (mock), with a success or failure result.
- A failed payment does not create a confirmed order.
 
### US-22: Place order
As a user, I want to place my order from the cart, so that I can receive my products.
 
**Acceptance criteria**
- Order, order items and payment are created together in one transaction.
- Product stock is reduced.
- The cart is cleared after a successful order.
- If anything fails, everything is rolled back (no half-created orders).
- Initial order status is `PROCESSING`.
 
### US-23: Confirmation email
As a user, I want to receive an email after a successful order, so that I have a confirmation.
 
**Acceptance criteria**
- Email contains order ID, items, total and delivery estimate.
- If email sending fails, the order is still placed and the error is logged.
 
---
 
## 8. Order Management
 
### US-24: Order history
As a user, I want to see all my past orders, so that I can review what I bought.
 
**Acceptance criteria**
- Users see only their own orders, newest first.
 
### US-25: Track order
As a user, I want to see the current status of an order, so that I know when it will arrive.
 
**Acceptance criteria**
- Status is one of `PROCESSING`, `SHIPPED`, `DELIVERED`, `CANCELLED`.
- Response shows the estimated delivery date.
 
### US-26: Admin views orders
As an admin, I want to see all orders and filter them by status, so that I can manage fulfilment.
 
**Acceptance criteria**
- Only admins can access this list.
- Filter by status works.
 
### US-27: Admin updates order status
As an admin, I want to update an order's status, so that customers see progress.
 
**Acceptance criteria**
- Allowed flow: `PROCESSING` to `SHIPPED` to `DELIVERED`.
- Invalid jumps (for example `DELIVERED` back to `PROCESSING`) are rejected.
- A cancelled order cannot be moved to any other status.
 
### US-28: Automatic status updates
As the system, I want order status to progress automatically over time, so that orders move without manual work.
 
**Acceptance criteria**
- A scheduled job moves orders forward based on elapsed time.
- Time calculations use Java 8 `java.time` classes (`LocalDateTime`, `Duration`, `Period`).
- Cancelled orders are never touched by the job.
 
### US-29: Processing time and delivery estimate
As a user or admin, I want to see how long an order took to process and when it should arrive, so that I can judge delivery performance.
 
**Acceptance criteria**
- Processing time is calculated with `Duration` between order time and shipping time.
- Estimated delivery date is order date plus the days for the chosen delivery option.
 
---
 
## 9. Order Cancellation
 
### US-30: Cancel an order
As a user, I want to cancel my order before it is shipped, so that I do not receive things I no longer want.
 
**Acceptance criteria**
- Cancellation is allowed only for `PROCESSING` orders.
- A cancellation reason is mandatory.
- Cancelling a shipped, delivered or already cancelled order returns a clear error.
- The order status becomes `CANCELLED`.
- The user sees a cancellation confirmation message.
 
### US-31: Refund and stock restore
As a user, I want my payment refunded when I cancel, so that I do not lose money.
 
**Acceptance criteria**
- The payment status becomes `REFUNDED`.
- Stock of the cancelled items is added back.
- Cancelled items are removed from the user's cart if they are still there.
 
### US-32: Admin views cancellations
As an admin, I want to see cancelled orders with the user's reason, so that I can understand why customers cancel.
 
**Acceptance criteria**
- List shows order ID, user, items, cancelled date and reason.
- Only admins can access it.
 
---
 
## 10. User Profile
 
### US-33: View and update profile
As a user, I want to view and update my personal information, so that my details stay current.
 
**Acceptance criteria**
- User can update name, phone and password.
- Changing the password requires the current password.
- Email changes (if allowed) check for duplicates.
 
### US-34: Manage addresses
As a user, I want to save multiple shipping addresses, so that checkout is faster.
 
**Acceptance criteria**
- User can add, edit, delete and mark a default address.
- An address used by an active order cannot be deleted.
 
### US-35: Orders from profile
As a user, I want to open my order history and statuses from my profile, so that everything is in one place.
 
**Acceptance criteria**
- Profile page links to order history and order tracking.
 
---
 
## 11. Non-Functional Requirements
 
| ID | Requirement |
|---|---|
| NFR-01 | **Exception handling:** every runtime error returns a user-friendly message, never a raw stack trace. |
| NFR-02 | **Logging:** key actions (register, login, order placed, cancelled) are logged with SLF4J. |
| NFR-03 | **Security:** passwords hashed, JWT on all private endpoints, role checks on admin endpoints. |
| NFR-04 | **Code quality:** layered architecture (controller, service, repository), reusable methods, DTOs, no duplicate code. |
| NFR-05 | **Date and time:** Java 8 `java.time` classes used for all date calculations. |
| NFR-06 | **Testing:** unit tests for services and integration tests for main flows. |
| NFR-07 | **Responsive design:** UI (if built) works on mobile, tablet and desktop. |
 
---
 
## 12. Extra Features (Beyond the Problem Statement)
 
- Swagger / OpenAPI documentation
- Docker and docker-compose setup
- Live deployment with a public URL
- Product stock low-warning for admins
- Order invoice (PDF) download
- Pagination and sorting on all list APIs
 
---
 
## 13. Out of Scope (For Now)
 
- Real payment gateway integration (payments are mocked)
- Product reviews and ratings
- Coupons and discounts
- Wishlist
 
---
 
## 14. Traceability
 
| Problem statement section | User stories |
|---|---|
| Application Initialization | US-01 |
| User Authentication | US-02, US-03 |
| User Management | US-04, US-05, US-06 |
| Product Management | US-07 to US-15 |
| Shopping Cart | US-16 to US-19 |
| Checkout Process | US-20 to US-23 |
| Order Management | US-24 to US-29 |
| Order Cancellation | US-30 to US-32 |
| User Profile | US-33 to US-35 |
| Notes (exceptions, java.time, logging, reuse) | NFR-01 to NFR-05 |
 
