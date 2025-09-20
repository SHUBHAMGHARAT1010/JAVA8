package new_date_and_time;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Clock;
import java.time.LocalTime;
import java.time.ZoneId;

public class WithLocalTime {

	public static void main(String[] args) throws IOException {

		LocalTime time = LocalTime.NOON;
		System.out.println(time);
		System.out.println(LocalTime.now());
		System.out.println(LocalTime.now().toString().substring(0, 8));

		System.out.println(LocalTime.now(Clock.systemUTC()).toString().substring(0, 8));
		System.out.println(LocalTime.now(ZoneId.of("America/New_York")).toString().substring(0, 8));
//		

	}

}
