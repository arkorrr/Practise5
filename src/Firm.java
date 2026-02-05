import java.time.LocalDate;

public record Firm(String name, LocalDate founded, String businessProfile, String directorFullName, int employeesCount, String address)
{

}
