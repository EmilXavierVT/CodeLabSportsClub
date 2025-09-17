package persistence;

import entities.Member;
import entities.Team;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationMapperTest {
    private final static String USER = "postgres";
    private final static String PASSWORD = "postgres";
    private final static String URL = "jdbc:postgresql://localhost:5432/sportsclub";
    Database db = new Database(USER, PASSWORD, URL);
RegistrationMapper registrationMapper = new RegistrationMapper(db);
    @Test
    void addToTeamTest() {

    registrationMapper.addToTeam(13, "ten01", 142);


    }
    @Test
    void getAllRegistrationsTest(){
        System.out.println(registrationMapper.getAllRegistrations());

    }
    @Test
    void getAllregistrationsTestSpicyEdition(){
         HashMap <Member,Team> finalList = registrationMapper.getAllMembers();


        for (HashMap.Entry<Member, Team> entry : finalList.entrySet()) {
            Member member = entry.getKey();
            Team team = entry.getValue();

            System.out.println("Team ID: " + team.toString()
                    + "\n"  +
                    "Member: " + member.getName() + "\n" +
                    "Member ID: " + member.getMemberId() + "\n"  +
                    "Address: " + member.getAddress() + "\n"  +
                    "Zip Code: " + member.getZip() + "\n" +
                    "City: " + member.getCity() + "\n"  +
                    "Gender: " + member.getGender() + "\n"  +
                    "Year Of Birth: " + member.getYear());


            System.out.println("------------" + "\n");
        }


    }


}