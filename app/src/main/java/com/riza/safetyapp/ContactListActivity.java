package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class ContactListActivity extends AppCompatActivity {

    private ListView listView;
    private CustomAdapter customAdapter;
    private ArrayList<ContactModel> contactModelArrayList;
    String firstNum, secondNum,thirdNum,fourthNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_list);

        listView =  findViewById(R.id.listView);

        final boolean first = getIntent().getBooleanExtra("firstNum", false);
        final boolean second = getIntent().getBooleanExtra("SecondNum", false);
        final boolean third = getIntent().getBooleanExtra("firstNum", false);
        final boolean fourth = getIntent().getBooleanExtra("firstNum", false);

        contactModelArrayList = new ArrayList<>();

        Cursor phones = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null,null,null, ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME+" ASC");
        while (phones.moveToNext())
        {
            String name=phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
            String phoneNumber = phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

            ContactModel contactModel = new ContactModel();
            contactModel.setName(name);
            contactModel.setNumber(phoneNumber);
            contactModelArrayList.add(contactModel);
            Log.d("name>>",name+"  "+phoneNumber);
        }
        phones.close();

        customAdapter = new CustomAdapter(this,contactModelArrayList);
        listView.setAdapter(customAdapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                Intent intent = new Intent(ContactListActivity.this, EditFavourite.class);
                if(first){
                    intent.putExtra("firstNum", contactModelArrayList.get(position).getNumber());
                    startActivity(intent);
                    finish();
                }
                else if (second){
                    intent.putExtra("secondNum", contactModelArrayList.get(position).getNumber());
                    startActivity(intent);
                    finish();
                }
                else if(third){
                    intent.putExtra("thirdNum", contactModelArrayList.get(position).getNumber());
                    startActivity(intent);
                    finish();
                }
                else if(fourth){
                    intent.putExtra("fourthNum", contactModelArrayList.get(position).getNumber());
                    startActivity(intent);
                    finish();
                }
                Toast.makeText(ContactListActivity.this, "" + contactModelArrayList.get(position).getNumber(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
