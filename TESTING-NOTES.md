1. `DigitalProductTest` verifies price validation and discount behaviour, `ProductServiceTest` checks product retrieval, saving, deletion, search and missing-product exceptions, and `InMemoryProductRepositoryTest` verifies repository operations.

2. Mockito is used to mock `ProductRepository`, allowing `ProductService` to be tested independently of the real repository implementation.

3. `ProductService` achieved **80% line coverage (12 out of 15 lines) and 87% method coverage (7 out of 8 methods); three executable lines and one method remain uncovered.