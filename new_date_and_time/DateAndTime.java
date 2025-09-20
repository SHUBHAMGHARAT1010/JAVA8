package new_date_and_time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class DateAndTime {

	public static void main(String[] args) {

		LocalDate localDate = LocalDate.now();

		System.out.println(localDate);

		LocalDate SpecificDate = LocalDate.of(2025, Month.JANUARY, 20);

		System.out.println(SpecificDate);

		LocalTime time = LocalTime.now();
		LocalTime localTime = LocalTime.of(20, 12);

		System.out.println(time);
		System.out.println(localTime);

		LocalDateTime localDateTime = LocalDateTime.now();

		System.out.println(localDateTime);

		DateTimeFormatter format = DateTimeFormatter.ofPattern("YYYY-MM-DD HH:MM:SS");

		LocalDateTime ff = LocalDateTime.now();

		String date = ff.format(format);

		System.out.println(date);
	}
}
