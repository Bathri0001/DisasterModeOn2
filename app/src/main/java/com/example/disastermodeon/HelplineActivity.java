package com.example.disastermodeon;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HelplineActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_helpline);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Button btnPersonal = findViewById(R.id.btnPersonalContacts);
        btnPersonal.setOnClickListener(v -> startActivity(new Intent(this, ContactsActivity.class)));

        RecyclerView rvNational = findViewById(R.id.rvNationalHelplines);
        rvNational.setLayoutManager(new LinearLayoutManager(this));

        List<HelplineItem> helplines = new ArrayList<>();
        helplines.add(new HelplineItem("National Emergency Number", "112"));
        helplines.add(new HelplineItem("Police", "100"));
        helplines.add(new HelplineItem("Fire", "101"));
        helplines.add(new HelplineItem("Ambulance", "102"));
        helplines.add(new HelplineItem("Disaster Management (NDMA)", "1078"));
        helplines.add(new HelplineItem("Women Helpline", "1091"));
        helplines.add(new HelplineItem("Child Helpline", "1098"));

        rvNational.setAdapter(new HelplineAdapter(helplines));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private static class HelplineItem {
        String name;
        String number;
        HelplineItem(String name, String number) {
            this.name = name;
            this.number = number;
        }
    }

    private static class HelplineAdapter extends RecyclerView.Adapter<HelplineAdapter.ViewHolder> {
        private final List<HelplineItem> items;
        HelplineAdapter(List<HelplineItem> items) { this.items = items; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            HelplineItem item = items.get(position);
            holder.text1.setText(item.name);
            holder.text2.setText(item.number);
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + item.number));
                v.getContext().startActivity(intent);
            });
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
