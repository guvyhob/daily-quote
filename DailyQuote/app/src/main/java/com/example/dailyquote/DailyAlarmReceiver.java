package com.example.dailyquote;

import android.app.*;
import android.content.*;
import android.os.Build;

public class DailyAlarmReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        QuoteStore.Quote q=QuoteStore.today(context);
        QuoteWidget.update(context, AppWidgetManagerHolder.manager(context), AppWidgetManagerHolder.ids(context));
        NotificationManager nm=(NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT>=26) nm.createNotificationChannel(new NotificationChannel("daily_quote","每日佳句",NotificationManager.IMPORTANCE_DEFAULT));
        Intent open=new Intent(context,MainActivity.class);
        PendingIntent pi=PendingIntent.getActivity(context,1,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(context,"daily_quote"):new Notification.Builder(context);
        b.setSmallIcon(android.R.drawable.ic_menu_edit).setContentTitle("今天的佳句").setContentText(q.text)
            .setStyle(new Notification.BigTextStyle().bigText("“"+q.text+"”\n— "+q.author))
            .setContentIntent(pi).setAutoCancel(true);
        nm.notify(1001,b.build());
    }
}
class AppWidgetManagerHolder {
    static android.appwidget.AppWidgetManager manager(Context c) { return android.appwidget.AppWidgetManager.getInstance(c); }
    static int[] ids(Context c) { return manager(c).getAppWidgetIds(new android.content.ComponentName(c,QuoteWidget.class)); }
}
