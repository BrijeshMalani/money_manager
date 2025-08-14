package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.AdapterNoteList;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class NoteFragment extends Fragment {

    RecyclerView rcv_note_list;
    ImageView add_note;
    AdapterNoteList adapterNoteList;
    TextView no_data;

    public NoteFragment() {
    }

    @Override
    public void onResume() {
        super.onResume();
        getNoteList();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_note, container, false);

        rcv_note_list = view.findViewById(R.id.rcv_note_list);
        add_note = view.findViewById(R.id.add_note);
        no_data = view.findViewById(R.id.no_data);
        if (Common.USER_TYPE == 1) {
            add_note.setVisibility(View.GONE);
        }
        add_note.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddNoteActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("type", "add");
            startActivity(intent);
        });
        getNoteList();
        return view;
    }

    private void getNoteList() {
        RequestQueue queue = Volley.newRequestQueue(requireActivity());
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
                    rcv_note_list.setLayoutManager(new LinearLayoutManager(getActivity()));
                    rcv_note_list.setHasFixedSize(true);
                    adapterNoteList = new AdapterNoteList(getActivity(), jarray_api_data);
                    rcv_note_list.setAdapter(adapterNoteList);
                } else {
                    Toast.makeText(getActivity(), "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(getActivity(), "Something went wrong !", Toast.LENGTH_SHORT).show();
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