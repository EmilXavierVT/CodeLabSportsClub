package persistence;

import entities.Member;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MemberMapper {

    private Database database;

    public MemberMapper(Database database) {
        this.database = database;
    }

    public List<Member> getAllMembers() {

        List<Member> memberList = new ArrayList<>();

        String sql = "select member_id, name, address, m.zip, gender, city, year " +
                "from member m inner join zip using(zip) " +
                "order by member_id";

        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    int memberId = rs.getInt("member_id");
                    String name = rs.getString("name");
                    String address = rs.getString("address");
                    int zip = rs.getInt("zip");
                    String city = rs.getString("city");
                    String gender = rs.getString("gender");
                    int year = rs.getInt("year");
                    memberList.add(new Member(memberId, name, address, zip, city, gender, year));
                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return memberList;
    }

    public HashMap<String, Integer> getTeamSize() {
        HashMap<String, Integer> teamSize = new HashMap<>();
        String sql = "SELECT team_id, " +
                "COUNT (*) as team_size " +
                "FROM registration " +
                "GROUP BY team_id " +
                "ORDER BY team_size DESC";

        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    String name = rs.getString("team_id");
                    int size = rs.getInt("team_size");
                    teamSize.put(name, size);

                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return teamSize;
    }

    public HashMap<String, Integer> getSportParticipants() {
        HashMap<String, Integer> numberOfParticipants = new HashMap<>();
        String sql = "SELECT sport.sport, COUNT(*) AS amountofplayers\n" +
                "FROM registration\n" +
                "JOIN team USING(team_id)\n" +
                "JOIN sport USING(sport_id)\n" +
                "GROUP BY sport.sport\n" +
                "ORDER BY amountofplayers DESC;";

        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    String name = rs.getString("sport");
                    int size = rs.getInt("amountofplayers");
                    numberOfParticipants.put(name, size);

                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return numberOfParticipants;
    }


    public Member getMemberById(int memberId) {
        Member member = null;

        String sql = "select member_id, name, address, m.zip, gender, city, year " +
                "from member m inner join zip using(zip) " +
                "where member_id = ?";

        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, memberId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    memberId = rs.getInt("member_id");
                    String name = rs.getString("name");
                    String address = rs.getString("address");
                    int zip = rs.getInt("zip");
                    String city = rs.getString("city");
                    String gender = rs.getString("gender");
                    int year = rs.getInt("year");
                    member = new Member(memberId, name, address, zip, city, gender, year);
                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        int a = 1;
        return member;
    }

    public boolean deleteMember(int member_id) {
        boolean result = false;
        String sql = "delete from member where member_id = ?";
        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, member_id);
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 1) {
                    result = true;
                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return result;
    }

    public Member insertMember(Member member) {
        boolean result = false;
        int newId = 0;
        String sql = "insert into member (name, address, zip, gender, year) values (?,?,?,?,?)";
        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, member.getName());
                ps.setString(2, member.getAddress());
                ps.setInt(3, member.getZip());
                ps.setString(4, member.getGender());
                ps.setInt(5, member.getYear());
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 1) {
                    result = true;
                }
                ResultSet idResultset = ps.getGeneratedKeys();
                if (idResultset.next()) {
                    newId = idResultset.getInt(1);
                    member.setMemberId(newId);
                } else {
                    member = null;
                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return member;
    }

    public boolean updateMember(Member member) {
        boolean result = false;
        String sql = "update member " +
                "set name = ?, address = ?, zip = ?, gender = ?, year = ? " +
                "where member_id = ?";
        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, member.getName());
                ps.setString(2, member.getAddress());
                ps.setInt(3, member.getZip());
                ps.setString(4, member.getGender());
                ps.setInt(5, member.getYear());
                ps.setInt(6, member.getMemberId());
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 1) {
                    result = true;
                }
            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return result;
    }


    public HashMap<String, Integer> genderInTheClub() {
        HashMap<String, Integer> genderMap = new HashMap<>();
        String sql = "SELECT gender, COUNT(*) AS amountofsexes\n" +
                "FROM members\n" +
                "GROUP BY gender\n" +
                "ORDER BY amountofsexes DESC;";
        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {

                String gender = rs.getString("gender");
                int amount = rs.getInt("amountofsexes");
                genderMap.put(gender, amount);
            }


            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return genderMap;
    }

    public HashMap<String,Integer> getIncomeByTeam() {
        HashMap<String,Integer> teamIncome = new HashMap<>();
        String sql = "SELECT team_id, SUM(price) as team_Income" +
                " FROM registration GROUP BY team_id";

                try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String team_id = rs.getString("team_id");
                    int team_income = rs.getInt("team_Income");
                    teamIncome.put(team_id, team_income);

                }

            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }

    return teamIncome;
    }

    public int getTotalIncome(){
        HashMap<String,Integer> teamIncome = new HashMap<>();
        String sql = " SELECT SUM(price) as totalincome FROM registration";
        int returnValue = 0;
        try (Connection connection = database.connect()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                rs.next();
                    returnValue = rs.getInt("totalincome");



            } catch (SQLException throwables) {
                // TODO: Make own throwable exception and let it bubble upwards
                throwables.printStackTrace();
            }
        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
        return returnValue;
    }

public HashMap<String,Integer> avgIncomeByTeam(){
    HashMap<String,Integer> avgTeamIncome = new HashMap<>();
    String sql = "SELECT team_id,  AVG(price) as average_price FROM registration Group by team_id";

    try (Connection connection = database.connect()) {
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String team_id = rs.getString("team_id");
                int team_income = rs.getInt("average_price");
                avgTeamIncome.put(team_id, team_income);

            }

        } catch (SQLException throwables) {
            // TODO: Make own throwable exception and let it bubble upwards
            throwables.printStackTrace();
        }
    } catch (SQLException throwables) {
        // TODO: Make own throwable exception and let it bubble upwards
        throwables.printStackTrace();
    }
    return avgTeamIncome;

}


}

//
//HashMap<String,Integer> teamIncome = new HashMap<>();
//String sql =
//
//                try (Connection connection = database.connect()) {
//        try (PreparedStatement ps = connection.prepareStatement(sql)) {
//ResultSet rs = ps.executeQuery();
//                while (rs.next()) {
//
//        }
//
//        } catch (SQLException throwables) {
//        // TODO: Make own throwable exception and let it bubble upwards
//        throwables.printStackTrace();
//            }
//                    } catch (SQLException throwables) {
//        // TODO: Make own throwable exception and let it bubble upwards
//        throwables.printStackTrace();
//        }//HashMap<String,Integer> teamIncome = new HashMap<>();
















