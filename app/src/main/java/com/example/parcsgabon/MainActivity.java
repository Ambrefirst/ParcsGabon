package com.example.parcsgabon;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    static class Park { final String name, province, detail; Park(String n,String p,String d){name=n;province=p;detail=d;} }
    private final List<Park> parks = Arrays.asList(
        new Park("Loango","Ogooué-Maritime","Forêt, lagunes et plages sauvages"), new Park("Lopé","Ogooué-Ivindo","Savane et forêt classées à l’UNESCO"),
        new Park("Ivindo","Ogooué-Ivindo","Chutes spectaculaires et forêt équatoriale"), new Park("Moukalaba-Doudou","Ngounié","Un refuge majeur des grands singes"),
        new Park("Akanda","Estuaire","Mangroves et oiseaux du littoral"), new Park("Pongara","Estuaire","Plages de ponte des tortues marines"),
        new Park("Minkébé","Woleu-Ntem","L’une des plus vastes forêts intactes"), new Park("Mayumba","Nyanga","Littoral et baleines à bosse"), new Park("Plateaux Batéké","Haut-Ogooué","Plateaux, savanes et canyons"));
    private final List<Park> visible = new ArrayList<>(parks);
    private GridView grid; private ListView list; private TextView count;
    @Override public void onCreate(Bundle state) { super.onCreate(state); setContentView(R.layout.activity_main); grid=findViewById(R.id.parkGrid); list=findViewById(R.id.parkList); count=findViewById(R.id.resultCount);
        Spinner spinner=findViewById(R.id.filterSpinner); List<String> filters=new ArrayList<>(); filters.add("Toutes les provinces"); for(Park p:parks) if(!filters.contains(p.province)) filters.add(p.province);
        'ArrayAdapter<String> filterAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, filters) {
            private TextView styledText(String value, int padding) {
                TextView text = new TextView(MainActivity.this);
                text.setText(value);
                text.setTextColor(0xFFF4FBFF);
                text.setTextSize(15);
                text.setPadding(padding, 12, padding, 12);
                return text;
            }
            @Override public View getView(int position, View recycled, ViewGroup parent) {
                return styledText(getItem(position), 12);
            }
            @Override public View getDropDownView(int position, View recycled, ViewGroup parent) {
                TextView row = styledText(getItem(position), 16);
                row.setBackgroundColor(0xFF103341);
                return row;
            }
        };
        spinner.setAdapter(filterAdapter);'
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){ public void onNothingSelected(android.widget.AdapterView<?> a){} public void onItemSelected(android.widget.AdapterView<?> a,View v,int pos,long id){filter(pos==0?"Toutes les provinces":filters.get(pos));}});
        grid.setOnItemClickListener((p,v,pos,id)->show(visible.get(pos))); list.setOnItemClickListener((p,v,pos,id)->show(visible.get(pos))); refresh(); }
    private void filter(String province){visible.clear(); for(Park p:parks)if(province.equals("Toutes les provinces")||p.province.equals(province))visible.add(p); refresh();}
    private void refresh(){count.setText(visible.size()+" PARC"+(visible.size()==1?"":"S")+" À EXPLORER"); grid.setAdapter(new BaseAdapter(){public int getCount(){return visible.size();} public Object getItem(int p){return visible.get(p);} public long getItemId(int p){return p;} public View getView(int pos,View cv,ViewGroup parent){Park park=visible.get(pos); LinearLayout box=new LinearLayout(MainActivity.this);box.setOrientation(LinearLayout.VERTICAL);box.setGravity(Gravity.CENTER);box.setPadding(8,12,8,12);box.setBackgroundColor(0xFF103341);TextView index=new TextView(MainActivity.this);index.setText(String.format(java.util.Locale.getDefault(),"%02d",pos+1));index.setTextColor(0xFF00F59B);index.setTextSize(13);index.setTypeface(null,1);TextView title=new TextView(MainActivity.this);title.setText(park.name);title.setTextColor(0xFFF4FBFF);title.setTextSize(16);title.setTypeface(null,1);title.setGravity(Gravity.CENTER);TextView sub=new TextView(MainActivity.this);sub.setText(park.province);sub.setTextColor(0xFFFFD400);sub.setTextSize(12);sub.setGravity(Gravity.CENTER);box.addView(index);box.addView(title);box.addView(sub);return box;}});
        list.setAdapter(new ArrayAdapter<Park>(this,android.R.layout.simple_list_item_2,android.R.id.text1,visible){@Override public View getView(int pos,View cv,ViewGroup parent){View row=super.getView(pos,cv,parent);Park p=getItem(pos);((TextView)row.findViewById(android.R.id.text1)).setText(p.name);((TextView)row.findViewById(android.R.id.text1)).setTextColor(0xFFF4FBFF);((TextView)row.findViewById(android.R.id.text2)).setText(p.province+" · "+p.detail);((TextView)row.findViewById(android.R.id.text2)).setTextColor(0xFF91AEB8);row.setBackgroundColor(0xFF071D2B);return row;}}); }
    private void show(Park p){Toast.makeText(this,p.name+" — "+p.detail,Toast.LENGTH_LONG).show();}
}



