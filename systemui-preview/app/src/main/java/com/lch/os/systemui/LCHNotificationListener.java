package com.lch.os.systemui;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.content.Intent;
import android.os.Bundle;
import java.util.*;
public class LCHNotificationListener extends NotificationListenerService {
    private void save() {
        StatusBarNotification[] active = getActiveNotifications();
        ArrayList<String> rows = new ArrayList<>();
        if (active != null) {
            Arrays.sort(active, (a, b) -> Long.compare(a.getPostTime(), b.getPostTime()));
            for (StatusBarNotification item : active) {
                if (rows.size() >= 30) break;
                Bundle extras = item.getNotification().extras;
                CharSequence titleValue = extras.getCharSequence("android.title");
                CharSequence bodyValue = extras.getCharSequence("android.text");
                String title = (titleValue == null ? "알림" : titleValue.toString()).replace("\t", " ").replace("\n", " ");
                String body = (bodyValue == null ? "" : bodyValue.toString()).replace("\t", " ").replace("\n", " ");
                rows.add(item.getPackageName() + "\t" + title + "\t" + body);
            }
        }
        StringBuilder joined = new StringBuilder();
        for (String row : rows) {
            if (joined.length() > 0) joined.append("\n");
            joined.append(row);
        }
        getSharedPreferences("systemui", 0).edit().putString("notifs", joined.toString()).apply();
        sendBroadcast(new Intent("com.lch.os.systemui.NOTIFICATIONS_CHANGED"));
    }
    @Override public void onListenerConnected() { super.onListenerConnected(); save(); }
    @Override public void onNotificationPosted(StatusBarNotification item) { save(); }
    @Override public void onNotificationRemoved(StatusBarNotification item) { save(); }
}