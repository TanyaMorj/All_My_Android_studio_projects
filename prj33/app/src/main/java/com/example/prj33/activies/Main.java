package com.example.prj33.activies;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import java.sql.Time;

import androidx.annotation.Nullable;

import com.example.prj33.R;
import com.example.prj33.adapter.List_Adapter;

import java.util.List;

public class Main extends Main_All{

    // private ArrayAdapter<String> arad;
    private List_Adapter li_ad;
    String pol_st;
    int pol_id;
    Notes nt;
    int sp;
    protected MainApp myApp;
    List<Notes> notes;

    // Добавленные поля
    private Spinner spinner1, spinner2;
    private Button btnAdd;
    private ArrayAdapter<String> spinnerAdapter1, spinnerAdapter2;

    ListView li;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        li = (ListView) findViewById(R.id.list1);
        myApp = (MainApp)getApplicationContext();
        notes = myApp.getNotes();

        // Инициализация новых элементов
        initSpinners();

        li_ad = new List_Adapter(notes);
        li.setAdapter(li_ad);

        li.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                sp = position;
                Perehod(String.valueOf(sp), notes.get(position), notes.get(position).getData());
            }
        });
    }

    private void initSpinners() {
        // Находим элементы на экране
        spinner1 = findViewById(R.id.spinner1);
        spinner2 = findViewById(R.id.spinner2);
        btnAdd = findViewById(R.id.btnAdd);

        // Создаем данные для выпадающих списков
        String[] spinnerData1 = {"Работа", "Учеба", "Личное", "Покупки", "Развлечения"};
        String[] spinnerData2 = {"Высокий", "Средний", "Низкий"};

        // Создаем адаптеры для Spinner
        spinnerAdapter1 = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, spinnerData1);
        spinnerAdapter2 = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, spinnerData2);

        // Устанавливаем стиль выпадающего списка
        spinnerAdapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAdapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Привязываем адаптеры к Spinner
        spinner1.setAdapter(spinnerAdapter1);
        spinner2.setAdapter(spinnerAdapter2);

        // Устанавливаем обработчик для кнопки "Добавить"
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNoteFromSpinners();
            }
        });
    }

    private void addNoteFromSpinners() {
        // Получаем выбранные значения из Spinner
        String selectedText1 = spinner1.getSelectedItem().toString();
        String selectedText2 = spinner2.getSelectedItem().toString();

        // Проверяем, что значения выбраны
        if (selectedText1.isEmpty() || selectedText2.isEmpty()) {
            return;
        }

        // Создаем текущее время
        Time currentTime = new Time(System.currentTimeMillis());

        // Создаем новую заметку
        // Для p_etext1 используем первый Spinner
        // Для p_etext2 используем второй Spinner
        // Для p_etext3 используем текущее время
        Notes newNote = new Notes(selectedText1, selectedText2, currentTime);

        // Добавляем заметку в список
        notes.add(newNote);

        // Обновляем адаптер списка
        li_ad.notifyDataSetChanged();

        // Опционально: можно очистить выбранные значения в Spinner
        // spinner1.setSelection(0);
        // spinner2.setSelection(0);

        // Прокручиваем список к последнему элементу
        li.smoothScrollToPosition(notes.size() - 1);
    }

    public void Perehod(String pos, Notes elm, Time dat) {
        Intent intt = new Intent(this, Passive.class);
        intt.putExtra(EXTRA_NOTES, elm);
        intt.putExtra(EXTRA_ID, pos);
        intt.putExtra(EXTRA_DATA, dat);
        startActivityForResult(intt, EDIT_ACTION);
    }

    public void Add_click(View view) {
        Intent intt = new Intent(this, Passive.class);
        intt.putExtra(EXTRA_NOTES, new Notes("", "", null));
        intt.putExtra(EXTRA_DATA, new Time(System.currentTimeMillis()));
        startActivityForResult(intt, CREATE_ACTION);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK) {
            switch (requestCode) {
                case CREATE_ACTION:
                    Bundle extras = data.getExtras();
                    nt = (Notes) extras.getSerializable(EXTRA_NOTES);
                    notes.add(nt);
                    break;
                case EDIT_ACTION:
                    Bundle extras2 = data.getExtras();
                    pol_st = extras2.getString(EXTRA_TEXT);
                    nt = (Notes) extras2.getSerializable(EXTRA_NOTES);
                    pol_id = Integer.parseInt(extras2.getString(EXTRA_ID));
                    notes.set(pol_id, nt);
                    break;
            }
        }

        // Обновляем адаптер после изменений
        li_ad.notifyDataSetChanged();
    }
}