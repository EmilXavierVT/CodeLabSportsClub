package persistence;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class MemberMapperTest {
    private final static String USER = "postgres";
    private final static String PASSWORD = "postgres";
    private final static String URL = "jdbc:postgresql://localhost:5432/sportsclub";
    Database db = new Database(USER, PASSWORD, URL);
    MemberMapper memberMapper = new MemberMapper(db);
    @org.junit.jupiter.api.Test
    void getTeamSizetest() {
       HashMap<String,Integer> teamSize = memberMapper.getTeamSize();
        System.out.println(teamSize);
    }
    @org.junit.jupiter.api.Test
    void getSportParticipants() {
        HashMap<String,Integer> numberOfParticipants = memberMapper.getSportParticipants();
        System.out.println(numberOfParticipants);
    }
    @org.junit.jupiter.api.Test
    void genderInTheClub() {
        HashMap<String,Integer> genderMap = memberMapper.genderInTheClub();
        System.out.println(genderMap);
    }
    @org.junit.jupiter.api.Test
    void teamIncome() {
        HashMap<String,Integer> teamIncome = memberMapper.getIncomeByTeam();
        System.out.println(teamIncome);
    }
    @org.junit.jupiter.api.Test
    void totalIncome() {
        int totalIncome = memberMapper.getTotalIncome();
        System.out.println(totalIncome);

    }

}