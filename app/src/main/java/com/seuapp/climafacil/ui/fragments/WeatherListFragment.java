package com.seuapp.climafacil.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seuapp.climafacil.R;
import com.seuapp.climafacil.data.model.WeatherResponse;
import com.seuapp.climafacil.data.remote.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherListFragment extends Fragment {

    private RecyclerView recycler;
    private WeatherAdapter adapter;
    private final List<WeatherResponse.Forecast> items = new ArrayList<>();

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_weather_list, container, false);
        recycler = v.findViewById(R.id.recyclerWeather);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new WeatherAdapter(items);
        recycler.setAdapter(adapter);
        return v;
    }

    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        String city = requireActivity()
                .getSharedPreferences("prefs", getContext().MODE_PRIVATE)
                .getString("city_name", "Curitiba,PR");

        RetrofitClient.getApi().getWeather("json", city, "api.hgbrasil.com/weather")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> resp) {
                        if (resp.isSuccessful() && resp.body() != null && resp.body().results != null) {
                            items.clear();
                            if (resp.body().results.forecast != null) {
                                items.addAll(resp.body().results.forecast);
                            }
                            adapter.notifyDataSetChanged();

                            requireActivity().getSharedPreferences("prefs", getContext().MODE_PRIVATE)
                                .edit()
                                .putString("last_city", resp.body().results.city)
                                .putFloat("last_lat", resp.body().results.latitude != null ? resp.body().results.latitude.floatValue() : -25.4284f)
                                .putFloat("last_lng", resp.body().results.longitude != null ? resp.body().results.longitude.floatValue() : -49.2733f)
                                .apply();
                        } else {
                            Toast.makeText(getContext(), "Falha ao carregar clima", Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        Toast.makeText(getContext(), "Erro: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    static class WeatherAdapter extends RecyclerView.Adapter<WeatherVH> {
        private final List<WeatherResponse.Forecast> data;
        WeatherAdapter(List<WeatherResponse.Forecast> d){ data = d; }

        @NonNull @Override public WeatherVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View item = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_weather, parent, false);
            return new WeatherVH(item);
        }

        @Override public void onBindViewHolder(@NonNull WeatherVH h, int pos) {
            WeatherResponse.Forecast f = data.get(pos);
            android.widget.TextView date = h.itemView.findViewById(R.id.txtDate);
            android.widget.TextView desc = h.itemView.findViewById(R.id.txtDesc);
            android.widget.TextView temp = h.itemView.findViewById(R.id.txtTemp);

            date.setText(f.weekday + " • " + f.date);
            desc.setText(f.description);
            temp.setText("Min " + f.min + "° • Max " + f.max + "°");
        }

        @Override public int getItemCount() { return data.size(); }
    }

    static class WeatherVH extends RecyclerView.ViewHolder {
        public WeatherVH(@NonNull View itemView) { super(itemView); }
    }
}
