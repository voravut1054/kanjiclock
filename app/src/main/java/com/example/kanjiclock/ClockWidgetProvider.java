package com.example.kanjiclock;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.util.Calendar;

public class ClockWidgetProvider extends AppWidgetProvider {

    static final String ACTION_TICK = "com.example.kanjiclock.TICK";

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] appWidgetIds) {
        updateAll(context);
        scheduleNext(context);
    }

    @Override
    public void onEnabled(Context context) {
        scheduleNext(context);
    }

    @Override
    public void onDisabled(Context context) {
        AlarmManager am = context.getSystemService(AlarmManager.class);
        if (am != null) am.cancel(tickIntent(context));
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (ACTION_TICK.equals(action)
                || Intent.ACTION_TIME_CHANGED.equals(action)
                || Intent.ACTION_TIMEZONE_CHANGED.equals(action)
                || Intent.ACTION_BOOT_COMPLETED.equals(action)) {
            updateAll(context);
            scheduleNext(context);
        }
    }

    private static PendingIntent tickIntent(Context context) {
        Intent i = new Intent(context, ClockWidgetProvider.class).setAction(ACTION_TICK);
        return PendingIntent.getBroadcast(context, 0, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /** ตั้งปลุกแบบนาฬิกาปลุก (แม่นกว่า ระบบไม่เลื่อน) ให้ตรงต้นนาทีถัดไป */
    private static void scheduleNext(Context context) {
        AlarmManager am = context.getSystemService(AlarmManager.class);
        if (am == null) return;
        long now = System.currentTimeMillis();
        long next = (now / 60000L + 1) * 60000L + 200L; // +0.2 วินาที กันปลุกก่อนขอบนาที
        PendingIntent pi = tickIntent(context);
        try {
            Intent open = new Intent(context, MainActivity.class);
            PendingIntent show = PendingIntent.getActivity(context, 1, open,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            am.setAlarmClock(new AlarmManager.AlarmClockInfo(next, show), pi);
        } catch (SecurityException e) {
            am.setAndAllowWhileIdle(AlarmManager.RTC, next, pi);
        }
    }

    static void updateAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        ComponentName cn = new ComponentName(context, ClockWidgetProvider.class);
        int[] ids = manager.getAppWidgetIds(cn);
        if (ids == null || ids.length == 0) return;

        Calendar c = Calendar.getInstance();
        KanjiTime.Result r = KanjiTime.of(
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                c.get(Calendar.MONTH) + 1,
                c.get(Calendar.DAY_OF_MONTH),
                c.get(Calendar.DAY_OF_WEEK));

        long now = System.currentTimeMillis();
        long localMinutes = (now + c.getTimeZone().getOffset(now)) / 60000L;
        KanjiWords.Word w = KanjiWords.forMinute(localMinutes);
        int dow = c.get(Calendar.DAY_OF_WEEK);

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_clock);
        views.setTextViewText(R.id.tv_date_en, KanjiWords.dateEnglish(
                c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH), dow));
        views.setTextViewText(R.id.tv_digital, r.digital);
        views.setTextViewText(R.id.tv_word_kanji, w.kanji);
        views.setTextViewText(R.id.tv_word_reading, w.romaji + "・" + w.kana);
        views.setTextViewText(R.id.tv_word_meaning, w.meaning);
        views.setTextViewText(R.id.tv_weekday, KanjiWords.weekday(dow));
        manager.updateAppWidget(ids, views);
    }
}
