package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.myapplication.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {
    private FragmentSecondBinding binding;
    private float currentFontSize = 18f; 
    private static final String PREFS_NAME = "PlanePrefs";
    private static final String KEY_FONT = "font_size";
    private static final String KEY_TEXT = "last_text";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = getActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // 1. Определяем, какой текст выводить (из Bundle или из памяти)
        String content = "Выберите раздел";
        if (getArguments() != null && getArguments().containsKey("content")) {
            content = getArguments().getString("content");
        } else {
            // Восстановление после перезапуска (Пункт 5)
            content = prefs.getString(KEY_TEXT, "Добро пожаловать в справочник!");
        }

        // 2. Восстанавливаем размер шрифта (Пункт 5)
        currentFontSize = prefs.getFloat(KEY_FONT, 18f);
        binding.tvContent.setTextSize(currentFontSize);
        binding.tvContent.setText(content);

        // Сохраняем текущий текст в память
        prefs.edit().putString(KEY_TEXT, content).apply();

        // 3. Кнопки изменения шрифта (Пункт 4)
        binding.btnFontPlus.setOnClickListener(v -> {
            currentFontSize += 2f;
            updateFont();
        });

        binding.btnFontMinus.setOnClickListener(v -> {
            if (currentFontSize > 10f) {
                currentFontSize -= 2f;
                updateFont();
            }
        });

        // 4. Внешняя ссылка (Пункт 2)
        binding.btnWiki.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://ru.wikipedia.org/wiki/Самолёт"));
            startActivity(intent);
        });
    }

    private void updateFont() {
        binding.tvContent.setTextSize(currentFontSize);
        // Сохраняем шрифт сразу (чтобы после переворота он остался таким же)
        getActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putFloat(KEY_FONT, currentFontSize).apply();
    }

    @Override
    public void onDestroyView() { super.onDestroyView(); binding = null; }
}