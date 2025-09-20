package new_date_and_time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DefaultDate {

	public static void main(String[] args) {

		System.out.println(ZoneId.systemDefault());
		System.out.println(LocalDateTime.now());
		System.out.println(ZonedDateTime.now());

//		ZoneId zone = ZoneId.of("EST");

		ZonedDateTime date = ZonedDateTime.now(ZoneId.of("America/New_York"));

		System.out.println(date);

		LocalDate da = LocalDate.now();

		System.out.println(da.getYear());
		System.out.println(da.getMonthValue());
		System.out.println(da.getDayOfMonth());

		System.out.println(da.getMonth());
		System.out.println(da.getDayOfWeek());
		System.out.println(da.lengthOfMonth());
		System.out.println(da.lengthOfYear());
		System.out.println(da.withYear(2025));
		System.out.println(da.withMonth(1));
		System.out.println(da.plusDays(2026));
	}
}
