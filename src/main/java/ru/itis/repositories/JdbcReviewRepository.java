package ru.itis.repositories;

import ru.itis.models.Product;
import ru.itis.models.Review;
import ru.itis.models.User;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

public class JdbcReviewRepository implements ReviewRepository{

    private static final String REVIEW_TABLE_CREATE_QUERY = """
            CREATE TABLE IF NOT EXISTS reviews (
            	review_id BIGSERIAL,
            	review_username VARCHAR(100) NOT NULL,
            	product_id VARCHAR(50),
            	review_productname VARCHAR(100) NOT NULL,
            	review_mark INT check (review_mark > 0 and review_mark <= 5),
            	review_text TEXT,
            	PRIMARY KEY (review_username, review_productname),
            	FOREIGN KEY (review_username) REFERENCES users (username),
            	FOREIGN KEY (review_productname) REFERENCES products (product_name),
            	FOREIGN KEY (product_id) REFERENCES products (product_id)
            );
            """;

    private static final String ADD_REVIEW_QUERY = """
            INSERT INTO reviews (review_username, product_id, review_productname, review_mark, review_text)
            VALUES (?, ?, ?, ?, ?);
            """;

    private static final String UPDATE_REVIEW_MARK_QUERY = """
            UPDATE reviews SET review_mark = ? where review_username = ? and review_productname = ?;
            """;

    private static final String UPDATE_REVIEW_TEXT_QUERY = """
            UPDATE reviews SET review_text = ? where review_username = ? and review_productname = ?;
            """;

    private static final String DELETE_REVIEW_QUERY = """
            DELETE FROM reviews where review_username = ? and review_productname = ?;
            """;

    private static final String GET_REMOVED_MARK = """
            SELECT review_mark FROM reviews where review_username = ? and review_productname = ?;
            """;

    private static final String GET_REVIEWS_QUERY = """
            SELECT * FROM reviews WHERE product_id = ? OFFSET ? LIMIT ?;
            """;

    private static final String GET_REVIEW_COUNT_QUERY = """
            SELECT count(*) FROM reviews;
            """;

    private static final String GET_REVIEWS_BY_USERNAME_QUERY = """
            SELECT * FROM reviews WHERE review_username = ? OFFSET ? LIMIT ?;
            """;

    private static final String GET_REVIEW_BY_ID_QUERY = """
            SELECT * FROM reviews WHERE review_id = ?;
            """;

    private static final String GET_REVIEWS_BY_USERNAME_AND_PRODUCTNAME_QUERY = """
            SELECT * FROM reviews WHERE review_username = ? and review_productname = ?;
            """;

    private Properties properties;
    private String url;

    public JdbcReviewRepository(){
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        properties = new Properties();
        InputStream inputStream = getClass().getResourceAsStream("/application.properties");
        try {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        url = properties.getProperty("url");
        try (Connection connection = DriverManager.getConnection(url, properties);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(REVIEW_TABLE_CREATE_QUERY);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int addReview(String username, String prodId, String productName, int mark, String reviewText) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement statement = connection.prepareStatement(ADD_REVIEW_QUERY)) {

            statement.setString(1, username);
            statement.setString(2, prodId);
            statement.setString(3, productName);
            statement.setInt(4, mark);
            statement.setString(5, reviewText);

            statement.execute();
            return 0;

        } catch (SQLException e) {
            return 1;
        }
    }

    @Override
    public void updateMark(String username, String productName, int newMark) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_REVIEW_MARK_QUERY)){

            preparedStatement.setInt(1, newMark);
            preparedStatement.setString(2, username);
            preparedStatement.setString(3, productName);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateText(String username, String productName, String newText) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_REVIEW_TEXT_QUERY)){

            preparedStatement.setString(1, newText);
            preparedStatement.setString(2, username);
            preparedStatement.setString(3, productName);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public int removeReview(String username, String productName) {

        int tempMark = 0;

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_REVIEW_QUERY);
             PreparedStatement preparedStatement1 = connection.prepareStatement(GET_REMOVED_MARK)){

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, productName);

            preparedStatement1.setString(1, username);
            preparedStatement1.setString(2, productName);

            ResultSet resultSet = preparedStatement1.executeQuery();
            resultSet.next();

            tempMark = resultSet.getInt(1);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return tempMark;
    }

    @Override
    public List<Review> getReviews(String productId, int begin, int end) {

        List<Review> tempList = new ArrayList<>();

        try (
            Connection connection = DriverManager.getConnection(url, properties);
            PreparedStatement preparedStatement = connection.prepareStatement(GET_REVIEWS_QUERY)){

            preparedStatement.setString(1, productId);
            preparedStatement.setInt(2, begin);
            preparedStatement.setInt(3, end);

            //System.out.println(preparedStatement.toString());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                tempList.add(new Review(
                        resultSet.getLong("review_id"),
                        resultSet.getString("review_productname"),
                        resultSet.getString("product_id"),
                        resultSet.getInt("review_mark"),
                        resultSet.getString("review_text"),
                        resultSet.getString("review_username")
                ));
            }

        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return tempList;
    }

    @Override
    public List<Review> getReviewsByUsername(String username, int begin, int end) {

        List<Review> tempList = new ArrayList<>();

        try (
                Connection connection = DriverManager.getConnection(url, properties);
                PreparedStatement preparedStatement = connection.prepareStatement(GET_REVIEWS_BY_USERNAME_QUERY)){

            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, begin);
            preparedStatement.setInt(3, end);

            //System.out.println(preparedStatement.toString());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                tempList.add(new Review(
                        resultSet.getLong("review_id"),
                        resultSet.getString("review_productname"),
                        resultSet.getString("product_id"),
                        resultSet.getInt("review_mark"),
                        resultSet.getString("review_text"),
                        resultSet.getString("review_username")
                ));
            }

        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return tempList;
    }

    @Override
    public int getReviewCount() {
        int tmp = 0;

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(GET_REVIEW_COUNT_QUERY)){
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            tmp = resultSet.getInt(1);
            resultSet.close();
        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return tmp;
    }

    @Override
    public Review getReviewById(Long reviewId) {

        Review review = null;

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(GET_REVIEW_BY_ID_QUERY)){

            preparedStatement.setLong(1, reviewId);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            review = new Review(
                    resultSet.getLong("review_id"),
                    resultSet.getString("review_productname"),
                    resultSet.getString("product_id"),
                    resultSet.getInt("review_mark"),
                    resultSet.getString("review_text"),
                    resultSet.getString("review_username")
            );
        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return review;

    }

    @Override
    public Review getReviewByUsernameAndProductName(String username, String productName) {

        Review review = null;

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement =
                     connection.prepareStatement(GET_REVIEWS_BY_USERNAME_AND_PRODUCTNAME_QUERY)){

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, productName);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            review = new Review(
                    resultSet.getLong("review_id"),
                    resultSet.getString("review_productname"),
                    resultSet.getString("product_id"),
                    resultSet.getInt("review_mark"),
                    resultSet.getString("review_text"),
                    resultSet.getString("review_username")
            );
        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return review;

    }
}
