package jsp.springboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;
import jsp.springboot.service.BookService;

@RestController
@RequestMapping("/book") 
public class BookController {
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private BookService bookService;
	
	// Used to save single data at a time in the database
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
		
	}
	
	
	// to save multiple data at a time 
	@PostMapping("/all") 
	public ResponseEntity<ResponseStructure<List<Book>>> saveBook(@RequestBody List<Book> books) {
		return bookService.saveAllBook(books);
		
	}
	
	
	// get the all data from the database
	@GetMapping 
	public ResponseEntity<ResponseStructure<List<Book>>>  getAllBooks(){
		return bookService.getAllBooks();
	}
	
	// to get the data using id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		return bookService.getBookById(id);
	}
	
	// Pagination +
	@GetMapping("/page/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(@PathVariable  Integer pageNumber , @PathVariable Integer pageSize){
		return bookService.getBookByPagination(pageNumber, pageSize);
	}
	
	
	//To update a existing record
		@PutMapping
		public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
			return bookService.updateBook(book);
		}
		
		// To Delete a Record
		@DeleteMapping("/delete/{id}")
		public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
			return bookService.deleteBook(id);
		}
		
		
		//Fetch a Book By author

		@GetMapping("/author/{author}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author){
			return bookService.getBookByAuthor(author);
		}
		
		//Fetch a book by year and title
		@GetMapping("/{title}/{publishedYear}")
		public ResponseEntity<ResponseStructure<Book>> getBookByYearAndTitle(
		        @PathVariable String title,
		        @PathVariable Integer publishedYear) {

		    return bookService.getBookByYearAndTitle(title, publishedYear);
		}
		
		//Fetch a book where price is greater than a value

		@GetMapping("/price/{price}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBooksByPriceGreaterThan(@PathVariable Double price){
			
		    List<Book> books = bookRepository.findByPriceGreaterThan(price);
		    
		    if (!books.isEmpty()) {
		        ResponseStructure<List<Book>> response = new ResponseStructure<>();
		        response.setStatusCode(HttpStatus.OK.value());
		        response.setMessage("Books with price greater than " + price + " retrieved successfully");
		        response.setData(books);

		        return new ResponseEntity<>(response, HttpStatus.OK);
		    } else {
		        throw new NoRecordAvailableException("No books found with price greater than " + price);
		    }
		}
		 
		//Fetch book where price is less than a value

		@GetMapping("/price/lessthan/{price}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBooksByPriceLessThan(@PathVariable Double price){
			List<Book> books = bookRepository.findByPriceLessThan(price);
			
			if(!books.isEmpty()) {
				ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
				response.setStatusCode(HttpStatus.OK.value());
		        response.setMessage("Books with price less than " + price + " retrieved successfully");
		        response.setData(books);
		        
		        return new ResponseEntity<ResponseStructure<List<Book>>>(response , HttpStatus.OK);
			}
			else {
				throw new NoRecordAvailableException("No books found with price greater than " + price);
			}
		}
		
		//Fetch book where price is between the values ;

		@GetMapping("/price/{price1}/{price2}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceBetween(@PathVariable("price1")Double price1 , @PathVariable("price2")Double price2){
			List<Book> books = bookRepository.findByPriceBetween(price1, price2);
			
			if(!books.isEmpty()) {
				ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
				response.setStatusCode(HttpStatus.OK.value());
		        response.setMessage("Books with price between " + price1 + " and " + price2 + " retrieved successfully");
		        response.setData(books);
		        
		        return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
			}
			else {
		        throw new NoRecordAvailableException("No books found between the price range " + price1 + " and " + price2);
			}
		}
		
		// API creation By Query Method
		//Fetch book by Availibility

		@GetMapping("/availibility/true")
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvailibility(){
			
			List<Book> books = bookRepository.getBookByAvaibility();
			
			if(!books.isEmpty()) {
				ResponseStructure<List<Book>> res = new ResponseStructure<List<Book>>();
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Available books retrieved successfully");
				res.setData(books);
				
				return new ResponseEntity<ResponseStructure<List<Book>>>(res , HttpStatus.OK);
			}
			else {
				throw new NoRecordAvailableException("No Available Book is Found");
			}
		}
		
		//Fetch Book By Genre

		@GetMapping("/genre/{genre}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(@PathVariable String genre){
			
			List<Book> books = bookRepository.getBookByGenre(genre);
			
			if(!books.isEmpty()) {
				ResponseStructure<List<Book>> res = new ResponseStructure<List<Book>>();
				res.setStatusCode(HttpStatus.OK.value());
		        res.setMessage("Books with genre '" + genre + "' retrieved successfully");
		        res.setData(books);
		        
		        return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.OK);
			}
			else {
				throw new NoRecordAvailableException("No books found with genre: " + genre);
			}
		}
		
		//Fetch book by Year

		@GetMapping("/year/{publishedYear}")
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByPublishedYear(@PathVariable Integer publishedYear)
		{
			List<Book> books = bookRepository.getBookByYear(publishedYear);
			
			if(!books.isEmpty()) {
				ResponseStructure<List<Book>> res = new ResponseStructure<List<Book>>();
				res.setStatusCode(HttpStatus.OK.value());
		        res.setMessage("Books published in the year " + publishedYear + " retrieved successfully");
		        res.setData(books);
		        
		        return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.OK);
			}
			else {
				throw new NoRecordAvailableException("No books found for the year: " + publishedYear);
			}
		}
	}
	
			

