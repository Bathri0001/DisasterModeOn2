package com.example.disastermodeon;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class WeatherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView rvForecast = findViewById(R.id.rvForecast);
        rvForecast.setLayoutManager(new LinearLayoutManager(this));

        List<ForecastItem> forecast = new ArrayList<>();
        forecast.add(new ForecastItem("Tomorrow", "29°C / 22°C", "Sunny"));
        forecast.add(new ForecastItem("Wednesday", "30°C / 23°C", "Partly Cloudy"));
        forecast.add(new ForecastItem("Thursday", "28°C / 22°C", "Light Rain"));
        forecast.add(new ForecastItem("Friday", "27°C / 21°C", "Thunderstorms"));
        forecast.add(new ForecastItem("Saturday", "26°C / 20°C", "Cloudy"));
        forecast.add(new ForecastItem("Sunday", "28°C / 21°C", "Sunny"));
        forecast.add(new ForecastItem("Monday", "29°C / 22°C", "Mostly Sunny"));

        rvForecast.setAdapter(new ForecastAdapter(forecast));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private static class ForecastItem {
        String day;
        String temp;
        String status;
        ForecastItem(String day, String temp, String status) {
            this.day = day;
            this.temp = temp;
            this.status = status;
        }
    }

    private static class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ViewHolder> {
        private final List<ForecastItem> items;
        ForecastAdapter(List<ForecastItem> items) { this.items = items; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ForecastItem item = items.get(position);
            holder.text1.setText(item.day + " - " + item.temp);
            holder.text2.setText(item.status);
        }

        @Override
        public int getItemCount() { return items.size(); }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView text1, text2;
            ViewHolder(View v) {
                super(v);
                text1 = v.findViewById(android.R.id.text1);
                text2 = v.findViewById(android.R.id.text2);
            }
        }
    }
}
