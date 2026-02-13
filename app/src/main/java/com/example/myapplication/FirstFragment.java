package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.example.myapplication.databinding.FragmentFirstBinding;
import java.util.ArrayList;
import java.util.List;

public class FirstFragment extends Fragment {
    private FragmentFirstBinding binding;
    private List<Plane> planeList;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        initData(); 
        return binding.getRoot();
    }

    private void initData() {
        planeList = new ArrayList<>();
        planeList.add(new Plane("Boeing 747", "civil", "Легендарный пассажирский самолет с 'горбом'."));
        planeList.add(new Plane("Airbus A380", "civil", "Самый большой двухпалубный пассажирский лайнер."));
        planeList.add(new Plane("Су-57", "military", "Российский многофункциональный истребитель 5 поколения."));
        planeList.add(new Plane("F-22 Raptor", "military", "Американский малозаметный истребитель."));
        planeList.add(new Plane("МС-21", "civil", "Новейший российский среднемагистральный самолет."));
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCivil.setOnClickListener(v -> showCategory("civil"));
        binding.btnMilitary.setOnClickListener(v -> showCategory("military"));

        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchPlane(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });

        binding.btnMail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:aidar@example.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Вопрос по самолетам");
            startActivity(intent);
        });
    }

    private void showCategory(String category) {
        StringBuilder sb = new StringBuilder("Раздел: " + category.toUpperCase() + "\n\n");
        for (Plane p : planeList) {
            if (p.getCategory().equals(category)) {
                sb.append("• ").append(p.getName()).append("\n");
            }
        }
        openDetail(sb.toString());
    }

    private void searchPlane(String query) {
        for (Plane p : planeList) {
            if (p.getName().toLowerCase().contains(query.toLowerCase())) {
                openDetail("Найдено:\n\n" + p.getName() + "\n" + p.getDescription());
                return;
            }
        }
        openDetail("Ничего не найдено по запросу: " + query);
    }

    private void openDetail(String text) {
        Bundle bundle = new Bundle();
        bundle.putString("content", text);
        NavHostFragment.findNavController(this).navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);
    }

    @Override
    public void onDestroyView() { super.onDestroyView(); binding = null; }
}