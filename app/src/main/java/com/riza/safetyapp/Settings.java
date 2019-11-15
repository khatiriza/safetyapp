package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import okhttp3.internal.cache.DiskLruCache;

public class Settings extends Fragment {

    View view;
    EditText FirstNum,SecondNum,ThirdNum,FourthNum;
    Button btnSave;

    public static Fragment newInstance() {
        Settings settings=new Settings();
        return settings;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_settings, container, false);
        FirstNum=view.findViewById(R.id.firstNum);
        SecondNum=view.findViewById(R.id.secondNum);
        ThirdNum=view.findViewById(R.id.thirdNum);
        FourthNum=view.findViewById(R.id.fourNum);
        btnSave=view.findViewById(R.id.btnAdd);

//        SharedPreferences.Editor editor=getContext().getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
//        editor.putString("firstNum",FirstNum);





//        SharedPreferences preferences1=getActivity().getSharedPreferences("SecondNum",Context.MODE_PRIVATE);
//        SharedPreferences preferences2=getActivity().getSharedPreferences("ThirdNum",Context.MODE_PRIVATE);
//        SharedPreferences preferences3=getActivity().getSharedPreferences("FourthNum",Context.MODE_PRIVATE);

        return view;
    }
}
