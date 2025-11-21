import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements MovieDAO {

    private final MongoCollection<Document> collection;

    public MovieDAOImpl(MongoDatabase database) {
        this.collection = database.getCollection("movies");
    }

    @Override
    public void insert(String title, int year) {
        Document movie = new Document("title", title)
                .append("year", year);

        collection.insertOne(movie);
    }

    @Override
    public List<Document> findAll() {
        return collection.find().into(new ArrayList<>());
    }
}
