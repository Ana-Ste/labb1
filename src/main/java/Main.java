import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        String uri = "mongodb+srv://anastevanovic_db_user:qxmmNZDFLYMr8A0v@cluster0.0yka7kz.mongodb.net/?appName=Cluster0";

        try (MongoClient mongoClient = MongoClients.create(uri)) {

            MongoDatabase database = mongoClient.getDatabase("labb1");

            MovieDAO movieDAO = new MovieDAOImpl(database);

            movieDAO.insert("Harry Potter and the Philosopher`s Stone", 2001);
            movieDAO.insert("Pride & Prejudice", 2005);
            movieDAO.insert("Home Alone", 1990);
            movieDAO.insert("Love Actually", 2003);

            List<Document> movies = movieDAO.findAll();

            for (Document movie : movies) {
                System.out.println(movie.toJson());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
