package com.example.dailyquote;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    LinearLayout root, listBox;
    EditText quoteInput, authorInput;
    Spinner categorySpinner;
    final String[] categories={"文学","历史","哲学","人生","教育","其他"};

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        buildUi();
        AlarmScheduler.schedule(this);
        if (android.os.Build.VERSION.SDK_INT>=33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},8);
        refreshList();
    }

    void buildUi() {
        ScrollView scroll=new ScrollView(this);
        root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20),dp(24),dp(20),dp(24)); root.setBackgroundColor(0xFFF6F1E8);
        scroll.addView(root); setContentView(scroll);
        TextView title=new TextView(this); title.setText("每日佳句"); title.setTextSize(27); title.setTextColor(0xFF302A25); root.addView(title);
        TextView sub=new TextView(this); sub.setText("把喜欢的句子，留给每一个清晨。"); sub.setTextColor(0xFF8B7765); sub.setPadding(0,dp(5),0,dp(18)); root.addView(sub);
        quoteInput=new EditText(this); quoteInput.setHint("输入你想收藏的句子"); quoteInput.setMinLines(2); quoteInput.setGravity(Gravity.TOP); root.addView(quoteInput);
        authorInput=new EditText(this); authorInput.setHint("出处 / 作者（选填）"); root.addView(authorInput);
        categorySpinner=new Spinner(this); categorySpinner.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,categories)); root.addView(categorySpinner);
        Button add=new Button(this); add.setText("添加到收藏"); add.setOnClickListener(v->addQuote()); root.addView(add);
        Button refresh=new Button(this); refresh.setText("换一句今日佳句"); refresh.setOnClickListener(v->{QuoteStore.chooseNew(this); updateWidgets(); Toast.makeText(this,"今日佳句已更换",Toast.LENGTH_SHORT).show();}); root.addView(refresh);
        TextView label=new TextView(this); label.setText("我的句子收藏"); label.setTextSize(19); label.setTextColor(0xFF302A25); label.setPadding(0,dp(22),0,dp(8)); root.addView(label);
        listBox=new LinearLayout(this); listBox.setOrientation(LinearLayout.VERTICAL); root.addView(listBox);
    }
    void addQuote() {
        String text=quoteInput.getText().toString().trim();
        if (text.isEmpty()) { quoteInput.setError("先写下一句喜欢的话"); return; }
        List<QuoteStore.Quote> list=QuoteStore.all(this);
        list.add(0,new QuoteStore.Quote(text,authorInput.getText().toString().trim(),categories[categorySpinner.getSelectedItemPosition()]));
        QuoteStore.save(this,list); quoteInput.setText(""); authorInput.setText(""); refreshList();
        Toast.makeText(this,"已收藏",Toast.LENGTH_SHORT).show();
        updateWidgets();
    }
    void refreshList() {
        listBox.removeAllViews();
        List<QuoteStore.Quote> list=QuoteStore.all(this);
        for (int i=0;i<list.size();i++) {
            final int pos=i; QuoteStore.Quote q=list.get(i);
            LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(12),dp(10),dp(12),dp(10)); card.setBackgroundColor(0xFFFFFFFF);
            TextView body=new TextView(this); body.setText("“"+q.text+"”"); body.setTextColor(0xFF302A25); body.setTextSize(16); card.addView(body);
            TextView meta=new TextView(this); meta.setText((q.author.isEmpty()?"未注明":q.author)+" · "+q.category); meta.setTextColor(0xFF8B7765); meta.setPadding(0,dp(5),0,0); card.addView(meta);
            Button del=new Button(this); del.setText("删除"); del.setOnClickListener(v->{List<QuoteStore.Quote> a=QuoteStore.all(this); a.remove(pos); QuoteStore.save(this,a); refreshList(); updateWidgets();}); card.addView(del);
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(10); listBox.addView(card,lp);
        }
    }
    void updateWidgets() {
        android.appwidget.AppWidgetManager m=android.appwidget.AppWidgetManager.getInstance(this);
        QuoteWidget.update(this,m,m.getAppWidgetIds(new android.content.ComponentName(this,QuoteWidget.class)));
    }
    int dp(int v) { return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
}
