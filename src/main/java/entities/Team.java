package entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Team {
    private String team_id;
    private Sport sport;

    @Override
    public String toString(){
        return  team_id + '\n' +
                "Sport: " + sport.getSportName();
    }
}
