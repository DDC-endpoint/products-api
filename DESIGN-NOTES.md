# Design Notes

## Tutorial 7: Constructor injection and the ProductRepository interface

(a) **Modularity:** I applied the Dependency Inversion Principle: `ProductService` depends on the `ProductRepository` interface (`src/main/java/uk/ac/westminster/products_api/repository/ProductRepository.java`) rather than on `InMemoryProductRepository`, so the business rules and the storage now live in separate classes that meet only at that four-method contract.

(b) **Testability:** Because `ProductController` and `ProductService` now receive their dependencies through constructors with `final` fields instead of `@Autowired` field injection, a unit test can build them with `new ProductService(fakeRepository)` and hand in a stub or Mockito mock, which was impossible in Lecture 6 when Spring set a private field by reflection.

(c) **The swap test:** Moving to a database would mean writing one new class (for example a `JdbcProductRepository` implementing `ProductRepository`) and making it the only `@Repository` bean, while `ProductService`, `ProductController` and every endpoint would change by zero lines because they only ever name the interface.
