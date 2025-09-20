package new_date_and_time;

import java.io.BufferedWriter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.ZoneId;

public class StoreZoneIdInToFile {

	public static void main(String[] args) throws IOException {

		Path path = Paths.get("C:\\Users\\Soft\\Desktop");
		Files.createDirectories(path);

		Path file = path.resolve(LocalDate.now().toString() + ".txt");

		if (!Files.exists(file))
			Files.createFile(file);

		try (BufferedWriter br = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {

			ZoneId.getAvailableZoneIds().stream().forEach(zone -> {

				try {

					br.write(zone.toString());
					br.newLine();
				} catch (IOException e) {
					System.out.println(e);
				}
			});
		}

	}

}
