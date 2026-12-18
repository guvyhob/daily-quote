package com.example.dailyquote;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.*;
import android.widget.RemoteViews;

public class QuoteWidget extends AppWidgetProvider {
    @Override public void onUpdate(Context context, AppWidgetManager manager, int[] ids) { update(context, manager, ids); }
    @Override public void onReceive(Context context, Intent intent) {
        super.onReceive(context,intent);
        if ("com.example.dailyquote.REFRESH".equals(intent.getAction())) {
            QuoteStore.chooseNew(context);
            update(context, AppWidgetManager.getInstance(context), AppWidgetManager.getInstance(context).getAppWidgetIds(
                new ComponentName(context, QuoteWidget.class)));
        }
    }
    static void update(Context c, AppWidgetManager m, int[] ids) {
        QuoteStore.Quote q=QuoteStore.today(c);
        for (int id:ids) {
            RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget_quote);
            v.setTextViewText(R.id.quote_text,"“"+q.text+"”");
            v.setTextViewText(R.id.quote_author,"— "+(q.author.isEmpty()?"每日摘录":q.author));
            Intent open=new Intent(c,MainActivity.class);
            PendingIntent pi=PendingIntent.getActivity(c,0,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
            v.setOnClickPendingIntent(R.id.quote_text,pi);
            v.setOnClickPendingIntent(R.id.quote_author,pi);
            m.updateAppWidget(id,v);
        }
    }
}
