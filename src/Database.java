import java.sql.*;

public class Database{
    private Connection connection;
    private static Database istance = null;

    private Database() throws SQLException{
        String url = "jdbc:sqlite:database/spoti.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Connected to the database");

        String createTable = "CREATE TABLE IF NOT EXISTS artisti(" +
                "id INTEGER PRIMARY KEY," +
                "nome TEXT not null," +
                "paese TEXT," +
                "genere TEXT)";
        Statement statement = connection.createStatement();
        statement.executeUpdate(createTable);
    }

    public static Database getIstance() throws SQLException {
        if(istance == null)
            istance = new Database();
        return istance;
    }

    public boolean insertArtista(Artista artista){
        try{
            if(connection == null || !connection.isValid(5)){
                System.err.println("Connection Failed! Check output console");
                return false;
            }

            String query = "INSERT INTO artisti(id, nome, paese, genere) VALUES (?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, artista.getId());
            preparedStatement.setString(2, artista.getNome());
            preparedStatement.setString(3, artista.getPaese());
            preparedStatement.setString(4, artista.getGenere());
            preparedStatement.executeUpdate();

            System.out.println("Artista inserida com sucesso");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
        return true;
    }

    public String readArtisti(){
        try{
            if(connection == null || !connection.isValid(5)){
                System.err.println("Connection Failed! Check output console");
                return null;
            }

            StringBuilder result = new StringBuilder();
            String query = "SELECT * FROM artisti";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                result.append(rs.getString("id")).append("\t")
                        .append(rs.getString("nome")).append("\t")
                        .append(rs.getString("paese")).append("\t")
                        .append(rs.getString("genere")).append("\n");
            }

            return result.toString();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return null;
        }

    }

    public boolean updateArtista(Artista artista){
        try{
            if(connection == null || !connection.isValid(5)){
                System.err.println("Connection Failed! Check output console");
                return false;
            }

            String query = "UPDATE artisti SET nome = ?, paese = ?, genere = ? WHERE id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, artista.getNome());
            preparedStatement.setString(2, artista.getPaese());
            preparedStatement.setString(3, artista.getGenere());
            preparedStatement.setInt(4, artista.getId());
            preparedStatement.executeUpdate();
            System.out.println("Artista atualizada com sucesso");

        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
        return true;
    }

    public boolean deleteArtista(int id){
        try{
            if(connection == null || !connection.isValid(5)){
                System.err.println("Connection Failed! Check output console");
                return false;
            }

            String query = "DELETE FROM artisti WHERE id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Artista atualizada com sucesso");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
        return true;
    }
}