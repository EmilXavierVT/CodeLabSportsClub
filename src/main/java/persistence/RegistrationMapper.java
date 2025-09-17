package persistence;

import com.sun.org.apache.regexp.internal.RE;
import entities.Member;
import entities.Registration;
import entities.Sport;
import entities.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RegistrationMapper {

    private Database database;
    public RegistrationMapper(Database database){
        this.database = database;
    }

    public void addToTeam(int member_id, String team_id, int price){
        String sql = "INSERT INTO registration(member_id,team_id, price) VALUES (?,?,?)";
                try(Connection connection = database.connect()) {
                    try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                        ps.setInt(1, member_id);
                        ps.setString(2, team_id);
                        ps.setInt(3, price);
                        ps.executeUpdate();
                        ResultSet rs = ps.getGeneratedKeys();
                        if (rs.next()) {
                            int id = rs.getInt(1);
                            System.out.println("Added registration with id: " + id);
                        } else {
                            System.out.println("No ID returned after adding registration");
                        }
                    } catch (SQLException throwables) {
                        // TODO: Make own throwable exception and let it bubble upwards
                        throwables.printStackTrace();
                    }
                } catch (SQLException throwables) {
                    // TODO: Make own throwable exception and let it bubble upwards
                    throwables.printStackTrace();


                }

    }

    public List<Registration> getAllRegistrations(){
        List<Registration> allRegistrations = new ArrayList<>();


        String sql = "SELECT * FROM registration join members";

        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    allRegistrations.add(new Registration(
                            rs.getInt("member_id"),
                            rs.getString("team_id"),
                            rs.getInt("price")));





                }

            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return allRegistrations;

        }
//    public HashMap<List<Member>, List<Team>> getAllMembers(){
//        List<Team> allTeams = new ArrayList<>();
//        List<Member> allMembers = new ArrayList();
//
//        HashMap<List<Member>, List<Team>> everything = new HashMap<>();
//
//        String sql = "SELECT * FROM registration join members";
//
//        try (Connection connection = database.connect()) {
//            try (PreparedStatement ps = connection.prepareStatement(sql)) {
//                ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//                    allMembers.add(new Member(
//                            rs.getInt("member_id"),
//                            rs.getString("name"),
//                            rs.getString("address"),
//                            rs.getInt("zip"),
//                            rs.getString("city"),
//                            rs.getString("gender"),
//                            rs.getInt("year")));
//
//                    allTeams.add(new Team (
//                            rs.getString("team_id"),
//                            rs.getInt("sport_id")));
//                }
//             everything.put(allMembers, allTeams);
//            } catch (SQLException throwables) {
//                // TODO: Make own throwable exception and let it bubble upwards
//                throwables.printStackTrace();
//            }
//        } catch (SQLException throwables) {
//            // TODO: Make own throwable exception and let it bubble upwards
//            throwables.printStackTrace();
//        }
//        return everything;
//
//    }

public HashMap<Member,Team> getAllMembers(){


    HashMap<Member,Team> everything = new HashMap<>();

    String sql = "SELECT * FROM registration join members USING(member_id) join team USING(team_id) join zip Using(zip) join sport USING(sport_id)";

    try (Connection connection = database.connect()) {
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                everything.put(new Member(
                        rs.getInt("member_id"),
                        rs.getString("member_name"),
                        rs.getString("address"),
                        rs.getInt("zip"),
                        rs.getString("city"),
                        rs.getString("gender"),
                        rs.getInt("year")),

                        new Team (
                        rs.getString("team_id"),
                       new Sport(rs.getInt("sport_id"),rs.getString("sport"))));
            }

        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
    } catch (SQLException throwables) {
        // TODO: Make own throwable exception and let it bubble upwards
        throwables.printStackTrace();
    }
    return everything;

}
}