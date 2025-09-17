package entities;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Registration {
    private int  member_id;
    private String team_id;
    private int price;


    @Override
    public String toString(){
        return "Registration{" +
                "member_id=" + member_id +
                ", team_id='" + team_id + '\'' +
                ", price=" + price +
                '}' +"\n";

    }
}
