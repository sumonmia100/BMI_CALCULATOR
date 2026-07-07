package com.example.myapplication12;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edWeight,edFeet,edInch;
    Button buttonCalculate;
    TextView tvDisplay,tvStatus,tvAdvice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edWeight=findViewById(R.id.edWeight);
        edFeet=findViewById(R.id.edFeet);
        edInch=findViewById(R.id.edInch);
        buttonCalculate=findViewById(R.id.buttonCalculate);
        tvDisplay=findViewById(R.id.tvDisplay);
        tvAdvice=findViewById(R.id.tvAdvice);
        tvStatus=findViewById(R.id.tvStatus);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(edWeight.getText().toString().isEmpty()){
                    edWeight.setError("Weight is required");
                    return;
                }
                if(edFeet.getText().toString().isEmpty()){
                    edFeet.setError("Feet is required");
                    return;
                }
                if(edInch.getText().toString().isEmpty()){
                    edInch.setError("Inch is required");
                    return;
                }


                double weight=Double.parseDouble(edWeight.getText().toString());
                double feet=Double.parseDouble(edFeet.getText().toString());
                double inch=Double.parseDouble(edInch.getText().toString());
                double hight = feet * 0.3048 + inch * 0.0254;
                double BMI = weight / (hight * hight);
                String bmiText = String.format("%.2f", BMI);
                tvDisplay.setText("Your BMI: " + bmiText);
                // conditon for advice
                String advice,status;

                if (BMI < 18.5) {

                    status = "⚠️ ওজন কম";

                    advice = "আপনার ওজন স্বাভাবিকের তুলনায় কম।\n\n"
                            + "• পুষ্টিকর ও সুষম খাবার খান।\n"
                            + "• প্রোটিনসমৃদ্ধ খাবার বেশি খান।\n"
                            + "• পর্যাপ্ত ঘুম ও বিশ্রাম নিন।\n"
                            + "• প্রয়োজনে চিকিৎসকের পরামর্শ নিন।";

                } else if (BMI >= 18.5 && BMI < 25) {

                    status = "✅ স্বাভাবিক ওজন";

                    advice = "অভিনন্দন! আপনার ওজন স্বাভাবিক সীমার মধ্যে রয়েছে।\n\n"
                            + "• সুষম খাদ্য গ্রহণ করুন।\n"
                            + "• প্রতিদিন ব্যায়াম করুন।\n"
                            + "• পর্যাপ্ত পানি পান করুন।\n"
                            + "• স্বাস্থ্যকর জীবনযাপন বজায় রাখুন।";

                } else {

                    status = "⚠️ অতিরিক্ত ওজন";

                    advice = "আপনার ওজন স্বাভাবিকের তুলনায় বেশি।\n\n"
                            + "• তেল-চর্বিযুক্ত খাবার কম খান।\n"
                            + "• প্রতিদিন ৩০–৬০ মিনিট ব্যায়াম করুন।\n"
                            + "• ফল ও শাকসবজি বেশি খান।\n"
                            + "• প্রয়োজনে চিকিৎসকের পরামর্শ নিন।";
                }

                tvStatus.setText(status);
                tvAdvice.setText(advice);;


            }
        });


    }
}