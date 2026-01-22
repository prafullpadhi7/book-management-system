package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;

@Repository
public class BookDao {
	
	@Autowired
	private BookRepository bookRepository;
	
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}
	
	//get Book by id
	public Book getBookById(Integer id) {
		Optional<Book> opt =  bookRepository.findById(id);
		
		if(opt.isPresent())
			return opt.get();
		else
			throw new IdNotFoundException("Book Record With Id" + id + " Does Not Exist");
	}
	
	//Pagination
	public Page<Book> getBookByPagination(int pageNumber , int pageSize){
		Page<Book> pages =  bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
		
		if(!pages.isEmpty()) {
			return pages;
		}
		else {
			throw new NoRecordAvailableException("Record is Not available");

		}
	}
	//save all Books
	public List<Book> saveAllBooks(List<Book> books) {
		return bookRepository.saveAll(books);
	}
	
	// get the all data from the database
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	//To update a existing record
	public Book updateBook(Book book) {
		
		if(book.getId()==null)
			throw new IdNotFoundException("Id must be passed to update record");
		
		Optional<Book> opt = bookRepository.findById(book.getId());
			
		if(opt.isPresent()) {
			return bookRepository.save(book);
		}
		else {
			throw new IdNotFoundException("Book record with id :"+book.getId() + "does not exist");
		}
		
	}
	
	// To Delete a Record
	public String deleteBook(int id) {
		Optional<Book> opt = bookRepository.findById(id);
		
		if(opt.isPresent()) {
			 bookRepository.delete(opt.get());
			 return "Book deleted Successfully";
		}
		else
			throw new IdNotFoundException("Book with id " + id + " does not exist");
	}
	
	//Fetch a Book By author
	public List<Book> getBookByAuthor(String author){
		
		List<Book> books = bookRepository.findByAuthor(author);
		if(!books.isEmpty()) {
			return bookRepository.findByAuthor(author);
		}else {
			throw new NoRecordAvailableException("Record is Not available");
		}
	}
	
	//Fetch a book by year and title
	public Book getBookByYearAndTitle(String title , Integer publishedYear) {
		Optional<Book> book = bookRepository.findByTitleAndPublishedYear(title, publishedYear);
		
		if(book.isPresent()) {
			return book.get();
		}
		else {
			throw new NoRecordAvailableException("Record is Not available");
		}
	}
	
	//Fetch a book where price is greater than a value
	public List<Book> getBooksByPriceGreaterThan(Double price){
		List<Book> books = bookRepository.findByPriceGreaterThan(price);
		if(!books.isEmpty()) {
			return books;
		}
		else {
			throw new NoRecordAvailableException("Record is Not available");

		}
	}
}
