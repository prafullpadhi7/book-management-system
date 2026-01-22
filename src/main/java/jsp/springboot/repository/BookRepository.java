package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{
	
	//Fetch a Book By author
	List<Book> findByAuthor(String author);
	
	//Fetch a book by year and title
	Optional<Book> findByTitleAndPublishedYear(String title , Integer publishedYear);
	
	//Fetch a book where price is greater than a value
	List<Book> findByPriceGreaterThan(Double price);
	
	//Fetch book where price is less than a value
	List<Book> findByPriceLessThan(Double price);

	//Fetch book where price is between the values ;
	List<Book> findByPriceBetween(Double price1 , Double price2);
	
	//Using @Query Method
	//Fetch book by Availibility
	@Query("select b from Book b where b.availibility=true")
	List<Book> getBookByAvaibility();
	
	//Fetch Book By Genre
	@Query("select b from Book b where b.genre =:genre")
	List<Book> getBookByGenre(String genre);
	
	//Fetch book by Year
	@Query("select b from Book b where b.publishedYear=?1")
	List<Book> getBookByYear(Integer publishedYear);
}

