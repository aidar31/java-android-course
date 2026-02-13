package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.myapplication.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {

        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnFav1.setOnClickListener(v -> jumpToLocation(0)); // Дом
        binding.btnFav2.setOnClickListener(v -> jumpToLocation(1)); // Парк
        binding.btnFav3.setOnClickListener(v -> jumpToLocation(2)); // Университет
        binding.btnFav4.setOnClickListener(v -> jumpToLocation(3)); // Магазин
        binding.btnFav5.setOnClickListener(v -> jumpToLocation(4)); // Кино
        binding.btnFav6.setOnClickListener(v -> jumpToLocation(5)); // Спорт

        binding.mapWebview.getSettings().setJavaScriptEnabled(true);
        binding.mapWebview.loadUrl("file:///android_asset/map.html");

        String[] locations = { "Дом", "Парк", "Университет", "Магазин", "Кино", "Спорт" };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,
                locations);
        binding.spinnerLocations.setAdapter(adapter);

        binding.spinnerLocations.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                binding.mapWebview.loadUrl("javascript:moveTo('" + locations[position] + "')");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        binding.btnDetails.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("url", "file:///android_asset/info.html");
            NavHostFragment.findNavController(this).navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);
        });
    }

    private void jumpToLocation(int index) {
        binding.spinnerLocations.setSelection(index);
        String name = binding.spinnerLocations.getAdapter().getItem(index).toString();
        binding.mapWebview.loadUrl("javascript:moveTo('" + name + "')");
    }

    public void changeMapLayer(String type) {
        if (binding != null) {
            binding.mapWebview.loadUrl("javascript:setLayer('" + type + "')");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}