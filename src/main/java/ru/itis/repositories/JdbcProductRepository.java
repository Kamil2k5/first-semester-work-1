package ru.itis.repositories;

import ru.itis.models.Product;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class JdbcProductRepository implements ProductRepository{

    private static final String PRODUCT_TABLE_CREATE_QUERY = """
            CREATE TABLE IF NOT EXISTS products (
                product_id VARCHAR(50) PRIMARY KEY,
                product_name VARCHAR(100) NOT NULL UNIQUE,
                gender char(1) CHECK (gender='m' or gender='f'),
                age char(1) CHECK (age='c' or age='t' or age='a'),
                product_size VARCHAR(5) CHECK (product_size = 'XXS' or
                product_size = 'XXL' or product_size = 'XS' or product_size = 'XL' or
                product_size = 'S' or product_size = 'L' or product_size = 'M'),
                category VARCHAR(50) NOT NULL,
                price INT,
                in_stock INT NOT NULL,
                reviews_count INT NOT NULL,
                reviews_sum INT NOT NULL,
                pic_ref VARCHAR(100) NOT NULL
            );
            """;

    private static final String ADD_PRODUCT_QUERY = """
            INSERT INTO products (product_id, product_name, gender, age, product_size, category,
            price, in_stock, reviews_count, reviews_sum, pic_ref)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
            """;

    private static final String UPDATE_PRODUCT_PRICE_QUERY = """
            UPDATE products SET price = ? where product_id = ?;
            """;

    private static final String UPDATE_PRODUCT_INSTOCKCOUNT_QUERY = """
            UPDATE products SET in_stock = ? where product_id = ?;
            """;

    private static final String UPDATE_PRODUCT_RATING_QUERY = """
            UPDATE products SET reviews_count = ?, reviews_sum = ? where product_name = ?;
            """;

    private static final String SELECT_PRODUCT_INFO = """
            SELECT reviews_count, reviews_sum FROM products where product_name = ?;
            """;

    private static final String DELETE_PRODUCT = """
            DELETE FROM products where product_name = ?;
            """;

    private static final String UPDATE_PRODUCT_NAME_QUERY = """
            UPDATE products SET product_name = ? where product_name = ?;
            """;

    private static final String GET_ALL_PRODS_QUERY = """
            SELECT * FROM products ORDER BY product_name ASC OFFSET ? LIMIT ?;
            """;

    private static final String GET_PROD_BY_SPECIFICATIONS_QUERY = """
            SELECT * FROM products WHERE
            """;

    private static final String GET_PROD_BY_ID_QUERY = """
            SELECT * FROM products WHERE product_id = ?;
            """;

    private static final String GET_PROD_COUNT_QUERY = """
            SELECT count(*) FROM products;
            """;

    private Properties properties;
    private String url;

    public JdbcProductRepository(){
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
            statement.executeUpdate(PRODUCT_TABLE_CREATE_QUERY);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addProduct(String productId, String name, char gender, char age, String product_size, String category,
                           int price, int inStockCount, int ratingCount, int ratingSum, String picRef) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement statement = connection.prepareStatement(ADD_PRODUCT_QUERY)) {
            statement.setString(1, productId);
            statement.setString(2, name);
            statement.setString(3, "" + gender);
            statement.setString(4, "" + age);
            statement.setString(5, product_size);
            statement.setString(6, category);
            statement.setInt(7, price);
            statement.setInt(8, inStockCount);
            statement.setInt(9, ratingCount);
            statement.setInt(10, ratingSum);
            statement.setString(11, picRef);
            statement.execute();
        } catch (SQLException e) {
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public void updatePositionPrice(String productId, int newPrice){
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCT_PRICE_QUERY)){

            preparedStatement.setString(2, productId);
            preparedStatement.setInt(1, newPrice);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updatePositionInStockCount(String productId, int newCount) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCT_INSTOCKCOUNT_QUERY)){

            preparedStatement.setString(2, productId);
            preparedStatement.setInt(1, newCount);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateRating(String name, int newRate, boolean isAdded) {

        int cntInc;
        int sumInc;

        if (isAdded){
            cntInc = 1;
            sumInc = newRate;
        }
        else{
            cntInc = -1;
            sumInc = -1 * newRate;
        }

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatementUpdate = connection.prepareStatement(UPDATE_PRODUCT_RATING_QUERY);
             PreparedStatement preparedStatementGetInfo = connection.prepareStatement(SELECT_PRODUCT_INFO)){

            preparedStatementGetInfo.setString(1, name);
            //System.out.println("getinfo" + preparedStatementGetInfo.toString());
            ResultSet resultSet = preparedStatementGetInfo.executeQuery();

            //System.out.println("!!!lk");
            resultSet.next();
            //System.out.println("!!!lkl");

            int currentRatingCount = resultSet.getInt("reviews_count");
            int currentRatingSum = resultSet.getInt("reviews_sum");

            //System.out.println("!!!lk1");

            //System.out.println(currentRatingCount + " " + currentRatingSum);

            preparedStatementUpdate.setInt(1, currentRatingCount + cntInc);
            preparedStatementUpdate.setInt(2, currentRatingSum + sumInc);
            preparedStatementUpdate.setString(3, name);

            preparedStatementUpdate.executeUpdate();


            resultSet.close();

        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public void removeProduct(String name) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_PRODUCT)){

            preparedStatement.setString(1, name);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void renameProduct(String name, String newName) {
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCT_NAME_QUERY)){

            preparedStatement.setString(1, newName);
            preparedStatement.setString(2, name);

            preparedStatement.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> getAllProds(int begin, int end) {
        List<Product> tempList = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection(url, properties);
            PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_PRODS_QUERY);
            preparedStatement.setInt(1, begin);
            preparedStatement.setInt(2, end);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){

                tempList.add(new Product(resultSet.getString("product_id"),
                        resultSet.getString("product_name"),
                        (char) resultSet.getCharacterStream("gender").read(),
                        (char) resultSet.getCharacterStream("age").read(),
                        resultSet.getString("product_size"),
                        resultSet.getString("category"),
                        resultSet.getInt("price"),
                        resultSet.getInt("in_stock"),
                        resultSet.getInt("reviews_count"),
                        resultSet.getInt("reviews_sum"),
                        resultSet.getString("pic_ref")
                        ));

            }
            resultSet.close();
        }
        catch (SQLException | IOException e) {
            //System.out.println(e.getMessage());
        }

        return tempList;
    }

    @Override
    public List<Product> getProductsBySpecs(String name, Character gender, Character age,
            String product_size, String category, int begin, int end) {
        List<Product> tempList = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection(url, properties);

            String tempQuery = GET_PROD_BY_SPECIFICATIONS_QUERY;



            if (!name.isEmpty()){
                tempQuery += "REGEXP_LIKE(LOWER(product_name), LOWER(\'" + name + "\')) AND ";
            }

            if (!gender.equals('u')){
                tempQuery += "gender =\'" + gender + "\' AND ";
            }

            if (!age.equals('u')){
                tempQuery += "age =\'" + age + "\' AND ";
            }

            if (!product_size.isEmpty()){
                tempQuery += "product_size =\'" + product_size + "\' AND ";
            }

            if (!category.isEmpty()){
                tempQuery += "category =\'" + category + "\' AND ";
            }

            tempQuery += "1 = 1 ORDER BY product_name OFFSET " + begin + " LIMIT " + end + ';';

            PreparedStatement preparedStatement = connection.prepareStatement(tempQuery);

            //System.out.println(preparedStatement.toString());

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){

                tempList.add(new Product(resultSet.getString("product_id"),
                        resultSet.getString("product_name"),
                        (char) resultSet.getCharacterStream("gender").read(),
                        (char) resultSet.getCharacterStream("age").read(),
                        resultSet.getString("product_size"),
                        resultSet.getString("category"),
                        resultSet.getInt("price"),
                        resultSet.getInt("in_stock"),
                        resultSet.getInt("reviews_count"),
                        resultSet.getInt("reviews_sum"),
                        resultSet.getString("pic_ref")
                ));

            }
            resultSet.close();
        }
        catch (SQLException | IOException e) {
            //System.out.println(e.getMessage());
        }

        return tempList;
    }

    @Override
    public Product getProdById(String id) {
        Product tmpProd = null;
        try {
            Connection connection = DriverManager.getConnection(url, properties);

            PreparedStatement preparedStatement = connection.prepareStatement(GET_PROD_BY_ID_QUERY);
            preparedStatement.setString(1, id);

            //System.out.println(preparedStatement.toString());

            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();

            tmpProd = new Product(resultSet.getString("product_id"),
                    resultSet.getString("product_name"),
                    (char) resultSet.getCharacterStream("gender").read(),
                    (char) resultSet.getCharacterStream("age").read(),
                    resultSet.getString("product_size"),
                    resultSet.getString("category"),
                    resultSet.getInt("price"),
                    resultSet.getInt("in_stock"),
                    resultSet.getInt("reviews_count"),
                    resultSet.getInt("reviews_sum"),
                    resultSet.getString("pic_ref")
            );
            resultSet.close();
        }
        catch (SQLException | IOException e) {
            //System.out.println(e.getMessage());
        }

        return tmpProd;
    }

    @Override
    public int getProdCnt(){
        int tmp = 0;

        try (Connection connection = DriverManager.getConnection(url, properties);
            PreparedStatement preparedStatement = connection.prepareStatement(GET_PROD_COUNT_QUERY)){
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
}
