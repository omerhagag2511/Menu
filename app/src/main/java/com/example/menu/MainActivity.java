package com.example.menu;

import static java.lang.Integer.parseInt;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText text1,text2;
    TextView text3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }
    public boolean onOptionsItemSelected(MenuItem item) {
        text1 = findViewById(R.id.number1);
        text2 = findViewById(R.id.number2);
        text3 = findViewById(R.id.result);
        int id = item.getItemId();
        if (id == R.id.clear) {
            text3.setText("");
            text1.setText("");
            text2.setText("");
            return true;
        }
        String num1,num2;
        int num3,num4;
        num1 = text1.getText().toString();
        num2 = text2.getText().toString();
        if (!isValid(num1) || !isValid(num2)) {
            text3.setText("Enter two valid numbers");
            return true;
        }
        num3 = parseInt(num1);
        num4 = parseInt(num2);
        if (id == R.id.plus) {
            text3.setText("" + (num3+num4));
            text1.setText("");
            text2.setText("");
            return true;
        }
        if (id == R.id.minus) {
            text3.setText("" + (num3-num4));
            text1.setText("");
            text2.setText("");
            return true;
        }
        if (id == R.id.times) {
            text3.setText("" + (num3*num4));
            text1.setText("");
            text2.setText("");
            return true;
        }

        return false;
    }

    private boolean isValid(String s) {
        Pattern pattern = Pattern.compile("-?\\d{1,9}");
        Matcher m = pattern.matcher(s);
        return m.matches();
    }
}