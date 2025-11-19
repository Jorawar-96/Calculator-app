package com.example.brocalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView resulttv,solutiontv;
    MaterialButton buttonc,buttonOpenBracket,buttonCloseBracket;
    MaterialButton buttonDiv,button7,button8,button9,buttonmul,button4,button5,button6,buttonsub,button1,button2,button3,buttonadd,buttonEquLs,button0,buttonac,buttondot;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        resulttv = findViewById(R.id.result_tv);
        solutiontv=findViewById(R.id.solution_tv);

        assignId(buttonc,R.id.button_c);
        assignId(buttonOpenBracket,R.id.button_open_bracket);
        assignId(buttonCloseBracket,R.id.button_close_bracket);
        assignId(buttonDiv,R.id.button_div);
        assignId(button7,R.id.button_7);
        assignId(button8,R.id.button_8);
        assignId(button9,R.id.button_9);
        assignId(buttonmul,R.id.button_Mul);
        assignId(button4,R.id.button_4);
        assignId(button5,R.id.button_5);
        assignId(button6,R.id.button_6);
        assignId(buttonsub,R.id.button_sub);
        assignId(button3,R.id.button_3);
        assignId(button2,R.id.button_2);
        assignId(button1,R.id.button_1);
        assignId(buttonadd,R.id.button_add);
        assignId(buttondot,R.id.button_dot);
        assignId(buttonac,R.id.button_ac);
        assignId(button0,R.id.button_0);
        assignId(buttonEquLs,R.id.button_equalto);
    }
    void assignId(MaterialButton btn,int id){
        btn=findViewById(id);
        btn.setOnClickListener(this);
    }
    @Override
    public void onClick(View view){
        MaterialButton button = (MaterialButton) view;
        String buttonText = button.getText().toString();
        String dataToCalculate = solutiontv.getText().toString();

        if(buttonText.equals("AC")){
            resulttv.setText("0");
            solutiontv.setText("");
            return;
        }
        if (buttonText.equals("=")){
            solutiontv.setText(resulttv.getText());
            return;
        }
        if(buttonText.equals("C")) {
            if (dataToCalculate != null && !dataToCalculate.isEmpty()) {
                dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
            }
        }else {
            dataToCalculate = dataToCalculate + buttonText;
        }


        String finalResult = getResult(dataToCalculate);
        solutiontv.setText(dataToCalculate);

        if(!finalResult.equals("Err")){
            resulttv.setText(finalResult);
        }
    }

    String getResult(String data){
        if (data.isEmpty()){
            return "0";
        }
        try {
            Context context = Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects();
            String finalResult = context.evaluateString(scriptable,data,"Javascript",1,null).toString();
//            if (finalResult.equals("Undefined")){
//                return data;
//            }
            if(finalResult.endsWith(".0")){
                finalResult = finalResult.replace(".0","");
            }
            return finalResult;
        }catch (Exception e){
            return "Err";
        }
    }
}