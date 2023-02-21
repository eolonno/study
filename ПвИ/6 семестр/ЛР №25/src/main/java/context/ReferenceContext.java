package context;

import model.ReferenceModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReferenceContext {
    private Connection connection;

    public ReferenceContext() throws SQLException {
        connection = ConnectionCreation.init();
    }

    public List<ReferenceModel> getReferences(String filter) throws SQLException {
        PreparedStatement statement;
        if (filter != null) {
            statement = connection.prepareStatement("select * from WSREF where description like ?");
            statement.setString(1, String.format("%%%s%%", filter));
        } else
            statement = connection.prepareStatement("select * from WSREF");

        ResultSet result = statement.executeQuery();
        List<ReferenceModel> referenceModels = new ArrayList<>();
        while (result.next()) {
            referenceModels.add(new ReferenceModel(result.getInt(1),
                    result.getString(2),
                    result.getString(3),
                    result.getInt(4),
                    result.getInt(5)));
        }
        return referenceModels;
    }

    public void addReferences(ReferenceModel referenceModel) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("insert into WSREF(url,description,minus,plus) values(?,?,?,?)");
        statement.setString(1, referenceModel.getUrl());
        statement.setString(2, referenceModel.getDescription());
        statement.setInt(3, referenceModel.getMinus());
        statement.setInt(4, referenceModel.getPlus());
        statement.executeUpdate();
    }

    public void updateReferences(ReferenceModel referenceModel) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("update WSREF set description=?, plus=?, minus=? where id=?");
        statement.setString(1, referenceModel.getDescription());
        statement.setInt(2, referenceModel.getPlus());
        statement.setInt(3, referenceModel.getMinus());
        statement.setInt(4, referenceModel.getId());
        statement.executeUpdate();
    }

    public void deleteReference(ReferenceModel referenceModel) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("delete from WSREFCOMMENT where wsref_id=?");
        statement.setInt(1, referenceModel.getId());
        statement.executeUpdate();
        statement = connection.prepareStatement("delete from WSREF where id=?");
        statement.setInt(1, referenceModel.getId());
        statement.executeUpdate();
    }
}
