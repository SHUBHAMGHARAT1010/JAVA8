package new_date_and_time;

import java.time.Clock;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;

public class LocalDateWithNow {

	public static void main(String[] args) {

		LocalDate defaultLocalDate = LocalDate.now();

		System.out.println("Dafault Time as per system : " + defaultLocalDate);

		LocalDate clockDate = LocalDate.now(Clock.systemUTC());

		System.out.println("Clock wise date : " + clockDate);

		LocalDate zoneDate = LocalDate.now(ZoneId.of("America/New_York"));

		System.out.println("Zone Wise Date : " + zoneDate);
		
		
		LocalDate date= LocalDate.of(25, 12, 12);
		
		System.out.println(date);
		
		date=LocalDate.of(2026, Month.MAY, 20);
		System.out.println(date);
		
		date=LocalDate.ofYearDay(2025, 20);
		System.out.println(date);

	}
}
