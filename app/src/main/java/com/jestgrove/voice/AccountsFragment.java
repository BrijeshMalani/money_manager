package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.AdapterAccountDataList;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AccountsFragment extends Fragment {
    RecyclerView rcv_account_list;
    AdapterAccountDataList adapterAccountDataList;
    public static String fragmentBackPressed = "0";

    public AccountsFragment() {
    }

    @Override
    public void onResume() {
        getAccountTransactions();
        super.onResume();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_accounts, container, false);
        fragmentBackPressed = "1";
        rcv_account_list = view.findViewById(R.id.rcv_account_list);

        getAccountTransactions();
        return view;
    }

    private void getAccountTransactions() {
        JSONObject categoryData = new JSONObject();
        try {
            categoryData.put("group_by", "payment");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", categoryData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_account_list.setLayoutManager(new LinearLayoutManager(getContext()));
                    rcv_account_list.setHasFixedSize(true);
                    adapterAccountDataList = new AdapterAccountDataList((FragmentActivity) getContext(), jarray_api_data);
                    rcv_account_list.setAdapter(adapterAccountDataList);
                } else {
                    Toast.makeText(getActivity(), "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(getActivity(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
        }) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        // Add the request to the Volley request queue
        RequestQueue requestQueue = Volley.newRequestQueue(requireActivity());
        requestQueue.add(jsonObjectRequest);
    }
}