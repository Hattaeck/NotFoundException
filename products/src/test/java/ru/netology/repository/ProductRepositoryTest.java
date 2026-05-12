package ru.netology.repository;

import org.junit.jupiter.api.Test;
import ru.netology.domain.Book;
import ru.netology.domain.Product;
import ru.netology.exception.NotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class ProductRepositoryTest {
  private ProductRepository repository = new ProductRepository();
  private Book coreJava = new Book();
  private Book book1 = new Book(1, "Java Core", 100, "Author1", 500, 2022);
  private Book book2 = new Book(2, "JUnit 5", 200, "Author2", 300, 2023);
  private Book tshirt1 = new Book(3, "T-shirt", 500, "NoName", 1, 2024);


  @Test
  public void shouldSaveOneItem() {
    repository.save(coreJava);

    Product[] expected = new Product[]{coreJava};
    Product[] actual = repository.findAll();
    assertArrayEquals(expected, actual);
  }

  @Test
  public void shouldRemoveByExistingId() {
    repository.save(book1);
    repository.save(book2);
    repository.save(tshirt1);

    repository.removeById(1);

    Product[] expected = new Product[]{book2, tshirt1};
    Product[] actual = repository.findAll();
    assertArrayEquals(expected, actual);
  }

  @Test
  public void shouldThrowNotFoundException() {
    repository.save(book1);

    assertThrows(NotFoundException.class, () -> {
      repository.removeById(99);
    });
  }

}


