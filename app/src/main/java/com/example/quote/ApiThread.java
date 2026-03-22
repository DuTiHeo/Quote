package com.example.quote;

import android.app.Activity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiThread extends Thread {

    Activity activity;

    public ApiThread(Activity activity) {
        this.activity = activity;
    }

    @Override
    public void run() {
        try {
            String apiUrl = "https://dummyjson.com/quotes/random";
            URL url = new URL(apiUrl);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            InputStream inputStream = connection.getInputStream();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream)
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            // Lấy dữ liệu JSON
            JSONObject jsonObject = new JSONObject(response.toString());

            String quoteText = jsonObject.getString("quote");
            String author = jsonObject.getString("author");

            String result = "Tác giả: " + author + "\nQuote: " + quoteText;

            // Hiển thị kết quả trên giao diện
            activity.runOnUiThread(() -> ((MainActivity) activity).textViewResult.setText(result));

        } catch (Exception e) {
            e.printStackTrace();

            activity.runOnUiThread(() -> {
                ((MainActivity) activity).textViewResult.setText("Lỗi: " + e.getMessage());
            });
        }
    }
}