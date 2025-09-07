package id.mydev.realtime_financial_transactio.infrastructure.utility;

import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.security.SecureRandom;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Helper {
    public static String generateOtp() {
        SecureRandom random = new SecureRandom();
        int randomNumber = random.nextInt(900000) + 100000;
        return String.valueOf(randomNumber);
    }

    public static Date addTimes(Date date, String type, Integer times) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        if (type.equalsIgnoreCase("minutes")) {
            calendar.add(Calendar.MINUTE, times);
        } else if (type.equalsIgnoreCase("hours")) {
            calendar.add(Calendar.HOUR, times);
        } else if (type.equalsIgnoreCase("days")) {
            calendar.add(Calendar.DAY_OF_MONTH, times);
        }
        return calendar.getTime();
    }

    protected static final Map<Integer, HttpStatus> CONFIG_MAP = new HashMap<>();
    static {
        CONFIG_MAP.put(200, HttpStatus.OK);
        CONFIG_MAP.put(201, HttpStatus.CREATED);
        CONFIG_MAP.put(204, HttpStatus.NO_CONTENT);
        CONFIG_MAP.put(400, HttpStatus.BAD_REQUEST);
        CONFIG_MAP.put(401, HttpStatus.UNAUTHORIZED);
        CONFIG_MAP.put(403, HttpStatus.FORBIDDEN);
        CONFIG_MAP.put(500, HttpStatus.INTERNAL_SERVER_ERROR);
        CONFIG_MAP.put(504, HttpStatus.GATEWAY_TIMEOUT);
        CONFIG_MAP.put(404, HttpStatus.NOT_FOUND);
    }

    private static final Map<String, DateTimeFormatter> FORMATTERS = Map.of(
            "default", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
            "id", DateTimeFormatter.ofPattern("dd MMMM yyyy HH:mm:ss", new Locale("id", "ID"))
    );

    public static String format(Date date, String format) {
        LocalDateTime localDateTime = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        DateTimeFormatter formatter = FORMATTERS.getOrDefault(
                format == null ? "default" : format.toLowerCase(),
                FORMATTERS.get("default")
        );
        return localDateTime.format(formatter);
    }

    public static String parseDate(String dateFrom, String dateFormat, String dateFormatTo) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
        SimpleDateFormat sdf2 = new SimpleDateFormat(dateFormatTo);
        return sdf2.format(sdf.parse(dateFrom));
    }

    public static String encodeToBase64(InputStream inputStream) throws IOException {
        byte[] fileBytes = inputStream.readAllBytes();
        return Base64.getEncoder().encodeToString(fileBytes);
    }

    public static String encodeToBase64(MultipartFile file) throws IOException {
        return encodeToBase64(file.getInputStream());
    }

    public static ByteArrayInputStream decodeFromBase64(String base64String) {
        byte[] decoded = Base64.getDecoder().decode(base64String);
        return new ByteArrayInputStream(decoded);
    }

    public static File decodeFromBase64ToTempFile(String base64String, String fileNamePrefix, String fileExtension) throws IOException {
        byte[] decodedBytes = Base64.getDecoder().decode(base64String);
        File tempFile = File.createTempFile(fileNamePrefix, "." + fileExtension);
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(decodedBytes);
        }
        tempFile.deleteOnExit();
        return tempFile;
    }
}
