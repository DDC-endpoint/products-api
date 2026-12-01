# Testing Notes

## Tutorial 8: Unit tests for ProductService, DigitalProduct and the repository

(a) **What I tested and why:** `DigitalProductTest` checks the price rule (no negative price) and the discount rule at both boundaries and just outside them (0, 0.20, -0.01, 0.21), `ProductServiceTest` has a success and a failure test for `getProductById` and `deleteProduct` plus `verify` checks on `save` and `delete`, `InMemoryProductRepositoryTest` checks id assignment, lookup of a missing id and deletion, and `ProductControllerTest` (`@WebMvcTest`) proves `GET /products/99` returns a 404 through `GlobalExceptionHandler`; four of these tests were red on the first run and found two real bugs, because `Product.setPrice` accepted negative prices and `DigitalProduct.applyDiscount` accepted any rate, so I added both checks.

(b) **Why the repository is mocked:** In `ProductServiceTest` the `ProductRepository` is a Mockito `@Mock` injected through the constructor from Tutorial 7, so a failing service test points at a business rule in `ProductService` (such as never deleting a missing product, checked with `verify(repository, never()).delete(any())`) and never at how products are stored.

(c) **Coverage:** The JaCoCo report shows `ProductService` at 74% line coverage (14 of 19 lines) and `InMemoryProductRepository` at 100%, and what is still untested is `ProductService.getAllSummaries`, the 20% discount cap in `PhysicalProduct` (5 of 17 lines covered), and every controller endpoint except `GET /products/{id}`.
