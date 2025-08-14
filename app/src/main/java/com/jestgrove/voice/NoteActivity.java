package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.AdapterNoteList;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class NoteActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(NoteActivity.this);
    RecyclerView rcv_note_list;
    ImageView add_note, img_back;
    AdapterNoteList adapterNoteList;
    TextView no_data;

    @Override
    protected void onResume() {
        super.onResume();
        getNoteList();
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_note);

        rcv_note_list = findViewById(R.id.rcv_note_list);
        add_note = findViewById(R.id.add_note);
        img_back = findViewById(R.id.img_back);
        no_data = findViewById(R.id.no_data);
        img_back.setOnClickListener(v -> finish());
        add_note.setOnClickListener(v -> {
            Intent intent = new Intent(NoteActivity.this, AddNoteActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("type", "add");
            startActivity(intent);
        });
        getNoteList();
    }

    private void getNoteList() {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest request = new StringRequest(Request.Method.GET, BASE_URL + "note", response -> {
            try {
                JSONObject jsonResponse = new JSONObject(response);
                String success = jsonResponse.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = jsonResponse.getJSONArray("data");
                    int total = jsonResponse.getInt("total");
                    if (total == 0) {
                        no_data.setVisibility(View.VISIBLE);
                        rcv_note_list.setVisibility(View.GONE);
                    } else {
                        no_data.setVisibility(View.GONE);
                        rcv_note_list.setVisibility(View.VISIBLE);
                    }
                    Log.d("API Response", "Success: " + success);
                    rcv_note_list.setLayoutManager(new LinearLayoutManager(NoteActivity.this));
                    rcv_note_list.setHasFixedSize(true);
                    adapterNoteList = new AdapterNoteList(NoteActivity.this, jarray_api_data);
                    rcv_note_list.setAdapter(adapterNoteList);
                } else {
                    Toast.makeText(NoteActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(NoteActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
            }
        }, Throwable::printStackTrace) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        queue.add(request);
    }
}