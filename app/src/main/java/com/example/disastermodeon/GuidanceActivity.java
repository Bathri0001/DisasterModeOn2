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

public class GuidanceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guidance);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView rvGuidance = findViewById(R.id.rvGuidance);
        rvGuidance.setLayoutManager(new LinearLayoutManager(this));

        List<GuidanceItem> guidanceList = new ArrayList<>();
        guidanceList.add(new GuidanceItem("🌍 Earthquake", 
            "DO: Drop, Cover, Hold on. Stay away from windows.\n" +
            "DON'T: Use elevators. Run outside during shaking."));
        guidanceList.add(new GuidanceItem("🌊 Flood", 
            "DO: Move to higher ground. Turn off utilities.\n" +
            "DON'T: Walk or drive through flood waters."));
        guidanceList.add(new GuidanceItem("🌪️ Cyclone", 
            "DO: Stay indoors. Keep emergency kit ready. Listen to radio.\n" +
            "DON'T: Go out during the 'eye' of the storm."));
        guidanceList.add(new GuidanceItem("⚡ Lightning", 
            "DO: Stay indoors. Unplug electronics.\n" +
            "DON'T: Stand under trees. Use corded phones."));
        guidanceList.add(new GuidanceItem("🔥 Fire", 
            "DO: Stay low. Use stairs. Call 101.\n" +
            "DON'T: Use elevators. Open hot doors."));
        guidanceList.add(new GuidanceItem("🌡️ Heat Wave", 
            "DO: Drink plenty of water. Stay in shade.\n" +
            "DON'T: Go out in direct sunlight between 12-4 PM."));

        rvGuidance.setAdapter(new GuidanceAdapter(guidanceList));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private static class GuidanceItem {
        String title;
        String content;
        GuidanceItem(String title, String content) {
            this.title = title;
            this.content = content;
        }
    }

    private static class GuidanceAdapter extends RecyclerView.Adapter<GuidanceAdapter.ViewHolder> {
        private final List<GuidanceItem> items;
        GuidanceAdapter(List<GuidanceItem> items) { this.items = items; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.text1.setText(items.get(position).title);
            holder.text1.setTextSize(18f);
            holder.text1.setPadding(0, 8, 0, 4);
            holder.text2.setText(items.get(position).content);
            holder.text2.setPadding(0, 0, 0, 8);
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
