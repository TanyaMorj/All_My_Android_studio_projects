package com.example.prj36;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import org.xmlpull.v1.XmlPullParser;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Main extends AppCompatActivity {

    private ListView listView;
    private List<ValueElements> valueList;
    private ValAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act); // Предполагается, что ваш XML файл называется activity_main.xml

        listView = findViewById(R.id.list1);
        valueList = new ArrayList<>();

        // Чтение и парсинг XML
        parseXML();

        // Создание адаптера и установка его в ListView
        adapter = new ValAdapter(valueList);
        listView.setAdapter(adapter);
    }

    private void parseXML() {
        try {
            // Открываем файл из папки res/xml/
            InputStream inputStream = getResources().openRawResource(R.xml.data);

            XmlPullParser parser = getResources().getXml(R.xml.data);

            String currentTag = "";
            ValueElements currentValute = null;

            int eventType = parser.getEventType();

            while (eventType != XmlPullParser.END_DOCUMENT) {
                switch (eventType) {
                    case XmlPullParser.START_TAG:
                        currentTag = parser.getName();
                        if ("Valute".equals(currentTag)) {
                            currentValute = new ValueElements();
                            String id = parser.getAttributeValue(null, "ID");
                            if (currentValute != null) {
                                currentValute.setID(id);
                            }
                        }
                        break;

                    case XmlPullParser.TEXT:
                        String text = parser.getText();
                        if (currentValute != null && !text.trim().isEmpty()) {
                            switch (currentTag) {
                                case "NumCode":
                                    currentValute.setNumCode(text);
                                    break;
                                case "CharCode":
                                    currentValute.setCharCode(text);
                                    break;
                                case "Nominal":
                                    currentValute.setNominal(text);
                                    break;
                                case "Name":
                                    currentValute.setName(text);
                                    break;
                                case "Value":
                                    currentValute.setValue(text.replace(',', '.'));
                                    break;
                                case "VunitRate":
                                    currentValute.setVunitRate(text.replace(',', '.'));
                                    break;
                            }
                        }
                        break;

                    case XmlPullParser.END_TAG:
                        if ("Valute".equals(parser.getName()) && currentValute != null) {
                            valueList.add(currentValute);
                            currentValute = null;
                        }
                        currentTag = "";
                        break;
                }
                eventType = parser.next();
            }

            inputStream.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}