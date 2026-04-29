package com.example.myapplication_employee_info;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView output = findViewById(R.id.textView1);

        String strJson = "{ \"Employee\" :[" +
                "{\"id\":\"101\",\"name\":\"Sonoo Jaiswal\",\"salary\":\"50000\"}," +
                "{\"id\":\"102\",\"name\":\"Vimal Jaiswal\",\"salary\":\"60000\"}] }";

        StringBuilder data = new StringBuilder();

        try {
            JSONObject jsonRootObject = new JSONObject(strJson);
            JSONArray jsonArray = jsonRootObject.getJSONArray("Employee");

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                int id = Integer.parseInt(jsonObject.getString("id"));
                String name = jsonObject.getString("name");
                float salary = Float.parseFloat(jsonObject.getString("salary"));

                data.append("Node ").append(i).append(":\n")
                        .append("ID: ").append(id).append("\n")
                        .append("Name: ").append(name).append("\n")
                        .append("Salary: ").append(salary).append("\n\n");
            }

            output.setText(data.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
