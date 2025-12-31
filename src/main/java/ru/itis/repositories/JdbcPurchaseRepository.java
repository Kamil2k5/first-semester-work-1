package ru.itis.repositories;

import ru.itis.models.Purchase;
import ru.itis.models.Session;
import ru.itis.models.User;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class JdbcPurchaseRepository implements PurchaseRepository{

    private static final String PURCHASE_TABLE_CREATE_QUERY = """
            create table if not exists purchases(
            	purchase_id varchar(50) primary key,
            	user_id bigint not null,
            	product_id VARCHAR(50),
            	purchase_cost int,
            	foreign key (user_id) references users(id),
            	foreign key (product_id) references products(product_id)
            );
            """;

    private static final String ADD_PURCHASE_QUERY = """
            INSERT INTO purchases (purchase_id, user_id, product_id, purchase_cost) VALUES (?, ?, ?, ?);
            """;

    private static final String GET_PURCHASES_QUERY = """
            SELECT * FROM purchases OFFSET ? LIMIT ?;
            """;

    private static final String GET_PURCHASES_COUNT_QUERY = """
            SELECT count(*) FROM purchases;
            """;

    private Properties properties;
    private String url;

    public JdbcPurchaseRepository() {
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
            statement.executeUpdate(PURCHASE_TABLE_CREATE_QUERY);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addPurchase(String purchaseId, long userId, String prodId, int price) {
        try (Connection connection = DriverManager.getConnection(url, properties);
            PreparedStatement preparedStatement = connection.prepareStatement(ADD_PURCHASE_QUERY)){
            preparedStatement.setString(1, purchaseId);
            preparedStatement.setLong(2, userId);
            preparedStatement.setString(3, prodId);
            preparedStatement.setInt(4, price);
            preparedStatement.executeUpdate();
        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Purchase> getAllPurchases(int begin, int end) {

        List<Purchase> tempList = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(GET_PURCHASES_QUERY)){
            preparedStatement.setInt(1, begin);
            preparedStatement.setInt(2, end);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                tempList.add(new Purchase(
                        resultSet.getString("purchase_id"),
                        resultSet.getLong("user_id"),
                        resultSet.getString("product_id"),
                        resultSet.getInt("purchase_cost")
                ));
            }
            resultSet.close();
        }
        catch (SQLException e){
            //System.out.println(e.getMessage());
        }

        return tempList;
    }

    @Override
    public int getPurchasesCount() {
        int tmp = 0;
        try (Connection connection = DriverManager.getConnection(url, properties);
             PreparedStatement preparedStatement = connection.prepareStatement(GET_PURCHASES_COUNT_QUERY)){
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