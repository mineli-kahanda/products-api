# Design Notes

## (a) Modularity
**Separation of storage from business logic:** Introduction of the `ProductRepository` interface and moving the in-memory `Map` and seed data out of `ProductService` into `InMemoryProductRepository`, `ProductService` no longer stores or creates `Product` objects itself and instead delegates all persistence operations through the four-method contract.

## (b) Testability
**Dependency on an abstraction:** `ProductService` depends on the `ProductRepository` interface rather than the concrete `InMemoryProductRepository` class, which means replacing the storage implementation (for example with a future `JdbcProductRepository`) requires zero changes to `ProductService` or `ProductController` because Spring injects whichever `@Repository` bean satisfies the interface.

## (c) The swap test 
**Explicit, testable wiring:** Refactoring `ProductController` and `ProductService` from `@Autowired` field injection to constructor injection with `final` fields guarantees dependencies are never null, makes the required collaborators visible in each constructor signature, and allows both classes to be instantiated directly with `new` in unit tests using a mock or stub repository.


