package com.example.phobertsentimentapp;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private EditText edtInput;
    private Button btnSubmit;
    private ImageView imgResult;
    private LinearLayout mainLayout;
    private ApiService apiService;

    // IP của Đạt
    private static final String BASE_URL = "http://192.168.1.28:5000/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtInput = findViewById(R.id.edtInput);
        btnSubmit = findViewById(R.id.btnSubmit);
        imgResult = findViewById(R.id.imgResult);
        mainLayout = findViewById(R.id.mainLayout);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(ApiService.class);

        btnSubmit.setOnClickListener(v -> {
            String text = edtInput.getText().toString().trim();
            if (!text.isEmpty()) {
                apiService.getSentiment(new SentimentRequest(text)).enqueue(new Callback<SentimentResponse>() {
                    @Override
                    public void onResponse(Call<SentimentResponse> call, Response<SentimentResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            String label = response.body().getLabel();
                            // Toast để Đạt kiểm tra xem AI trả về chữ gì
                            Toast.makeText(MainActivity.this, "AI trả về: " + label, Toast.LENGTH_SHORT).show();
                            updateUI(label);
                        }
                    }
                    @Override
                    public void onFailure(Call<SentimentResponse> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Lỗi kết nối server!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private void updateUI(String label) {
        runOnUiThread(() -> {
            // Dùng equalsIgnoreCase để so sánh không phân biệt hoa thường
            if (label.equalsIgnoreCase("POS")) {
                mainLayout.setBackgroundColor(Color.parseColor("#4CAF50")); // Xanh
                imgResult.setImageResource(R.drawable.happy);
            }
            else if (label.equalsIgnoreCase("NEG")) {
                mainLayout.setBackgroundColor(Color.parseColor("#F44336")); // Đỏ
                imgResult.setImageResource(R.drawable.sad);
            }
            else {
                mainLayout.setBackgroundColor(Color.parseColor("#9E9E9E")); // Xám
                imgResult.setImageResource(R.drawable.happy);
            }
        });
    }
}