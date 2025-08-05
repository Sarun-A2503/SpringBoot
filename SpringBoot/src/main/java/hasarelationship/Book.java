package hasarelationship;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("b")
public class Book {

	@Value("harry potter")
	String bname;
	@Value("J.K.Rowling")
	String author;
	@Value("2000")
	String publishedYear;
	@Value("english")
	String language;

	@Override
	public String toString() {
		return "Book [bname=" + bname + ", author=" + author + ", publishedYear=" + publishedYear + ", language="
				+ language + "]";
	}

}

