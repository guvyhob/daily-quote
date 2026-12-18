package com.example.dailyquote;
import android.app.*;
import android.content.*;
import java.util.Calendar;
public class AlarmScheduler {
    public static void schedule(Context c) {
        AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        Intent i=new Intent(c,DailyAlarmReceiver.class);
        PendingIntent pi=PendingIntent.getBroadcast(c,22,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        Calendar t=Calendar.getInstance();
        t.set(Calendar.HOUR_OF_DAY,8); t.set(Calendar.MINUTE,0); t.set(Calendar.SECOND,0);
        if (t.getTimeInMillis()<=System.currentTimeMillis()) t.add(Calendar.DAY_OF_YEAR,1);
        am.setInexactRepeating(AlarmManager.RTC_WAKEUP,t.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);
    }
}
