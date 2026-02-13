package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.myapplication.databinding.FragmentThirdBinding;

public class ThirdFragment extends Fragment {
  private FragmentThirdBinding binding;

  @Override
  public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    binding = FragmentThirdBinding.inflate(inflater, container, false);
    return binding.getRoot();
  }

  public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
    super.onViewCreated(view, savedInstanceState);
    if (getArguments() != null) {
      String name = getArguments().getString("userName");
      String choice = getArguments().getString("userChoice");

      String finalResult = "Имя: " + name + "\n" +
          "Выбор: " + choice + "\n\n" +
          "Работа студента: Исенов Айдар Дидарович - CS-108(c)";

      binding.textViewResult.setText(finalResult);
    }

    binding.buttonExit.setOnClickListener(v -> getActivity().finish());
  }

  @Override
  public void onDestroyView() {
    super.onDestroyView();
    binding = null;
  }
}