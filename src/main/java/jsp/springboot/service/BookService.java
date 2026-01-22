package jsp.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dao.BookDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;

@Service
public class BookService {
	 
	@Autowired
	private BookDao bookDao;
	
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book){
		
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book record is saved");
		response.setData(bookDao.saveBook(book));
		
		return new ResponseEntity<ResponseStructure<Book>>(response , HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Book>> getBookById(Integer id){
		
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data is recieved using id");
		response.setData(bookDao.getBookById(id));
		return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.CREATED);
	}
	// Pagination
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(int pageNumber , int pageSize){
		
		ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data is retrieved");
		response.setData(bookDao.getBookByPagination(pageNumber, pageSize));
		return new ResponseEntity<ResponseStructure<Page<Book>>>(response, HttpStatus.OK);
	}
	
	//save Multiple Books
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBook( List<Book> books) {
		
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Data is saved");
		response.setData(bookDao.saveAllBooks(books));
		
		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
		
	}

	//get all the data from the database
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks(){
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All data is Retrieved");
		response.setData(bookDao.getAllBooks());
		
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	}
	
	//To update a existing record
	public ResponseEntity<ResponseStructure<Book>> updateBook(Book book){
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Book record with Id : "+ book.getId() + "updated");
		response.setData(bookDao.updateBook(book));
		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
	}
	
	//to delete a record
	public ResponseEntity<ResponseStructure<String>> deleteBook(int id){
		ResponseStructure<String> response = new ResponseStructure<String>();
		
		String result = bookDao.deleteBook(id);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Book record with id : "+ id + "Deleted record");
		response.setData(result);
		return new ResponseEntity<ResponseStructure<String>>(response , HttpStatus.OK);
	}
	
	//Fetch a Book By author
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(String author){
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching records Retrieved");
		response.setData(bookDao.getBookByAuthor(author));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	}
	
	//Fetch a book by year and title
	public ResponseEntity<ResponseStructure<Book>> getBookByYearAndTitle(String title , Integer publishedYear){
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Record is Available");
		response.setData(bookDao.getBookByYearAndTitle(title, publishedYear));
		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
	}
}
