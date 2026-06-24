package com.example.task4;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Объявление переменных
    private EditText firstNumber;
    private EditText secondNumber;
    private TextView resultText;
    private Button plusButton;
    private Button minusButton;
    private Button multiplyButton;
    private Button divideButton;

    private static final String TAG = "Calculator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "Приложение запущено!");

        firstNumber = findViewById(R.id.firstNumber);
        secondNumber = findViewById(R.id.secondNumber);
        resultText = findViewById(R.id.resultText);
        plusButton = findViewById(R.id.plusButton);
        minusButton = findViewById(R.id.minusButton);
        multiplyButton = findViewById(R.id.multiplyButton);
        divideButton = findViewById(R.id.divideButton);

        setupButtonListeners();
    }

    private void setupButtonListeners() {
        // Сложение
        plusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "Нажата кнопка +");
                calculate('+');
            }
        });

        // Вычитание
        minusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "Нажата кнопка -");
                calculate('-');
            }
        });

        // Умножение
        multiplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "Нажата кнопка ×");
                calculate('*');
            }
        });

        // Деление
        divideButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "Нажата кнопка ÷");
                calculate('/');
            }
        });
    }

    // Главный метод для вычислений
    private void calculate(char operation) {
        try {
            // Получение чисел
            String firstText = firstNumber.getText().toString();
            String secondText = secondNumber.getText().toString();

            // Проверка пустых полей
            if (firstText.isEmpty() || secondText.isEmpty()) {
                resultText.setText("Введите оба числа!");
                return;
            }

            // Преобразуем текст в числа
            int num1 = Integer.parseInt(firstText);
            int num2 = Integer.parseInt(secondText);
            int result = 0;

            Log.d(TAG, "Числа получены: " + num1 + " и " + num2);

            switch (operation) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        resultText.setText("Нельзя делить на ноль!");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            Log.d(TAG, "Результат вычисления: " + result);

            String resultString = num1 + " " + operation + " " + num2 + " = " + result;
            resultText.setText(resultString);

        } catch (Exception e) {
            Log.e(TAG, "Ошибка: " + e.getMessage()); // Сообщение об ошибке
            resultText.setText("Ошибка вычисления!");
        }
    }
}