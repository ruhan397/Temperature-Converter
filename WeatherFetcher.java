import org.json.JSONObject;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherFetcher {

    private static final String API_KEY = "ad0f65d604e4c41e2d2c98c25104cfaa";
    private static final String URL_STR = "https://api.openweathermap.org/data/2.5/weather?lat=24.8949&lon=91.8687&appid=" + API_KEY + "&units=metric";


    public static void updateWeather(JLabel tempLabel, JLabel conditionLabel) {
        new Thread(() -> {
            try {
                URL url = new URL(URL_STR);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                JSONObject json = new JSONObject(response.toString());
                double temp = json.getJSONObject("main").getDouble("temp");
                String description = json.getJSONArray("weather").getJSONObject(0).getString("description");

                SwingUtilities.invokeLater(() -> {
                    tempLabel.setText(String.format("%.0f°", temp));
                    conditionLabel.setText(capitalize(description));
                });

            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    tempLabel.setText("--°");
                    conditionLabel.setText("No internet");
                });
            }
        }).start();
    }


    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return "Loading...";
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}