package com.lch.os.systemui;
import android.service.notification.NotificationListenerService;import android.service.notification.StatusBarNotification;import android.content.Intent;import android.os.Bundle;import java.util.*;
public class LCHNotificationListener extends NotificationListenerService{
 void save(){StatusBarNotification[] active=getActiveNotifications();ArrayList<String> rows=new ArrayList<>();if(active!=null){Arrays.sort(active,(a,b)->Long.compare(a.getPostTime(),b.getPostTime()));for(StatusBarNotification s:active){if(rows.size()>=30)break;Bundle x=s.getNotification().extras;String title=x.getCharSequence("android.title","알림").toString().replace("\\t"," ").replace("\\n"," ");CharSequence cs=x.getCharSequence("android.text","");String body=cs==null?"":cs.toString().replace("\\t"," ").replace("\\n"," ");String app=s.getPackageName();rows.add(app+"\\t"+title+"\\t"+body);}}StringBuilder joined=new StringBuilder();for(String row:rows){if(joined.length()>0)joined.append("\\n");joined.append(row);}getSharedPreferences("systemui",0).edit().putString("notifs",joined.toString()).apply();sendBroadcast(new Intent("com.lch.os.systemui.NOTIFICATIONS_CHANGED"));}
 public void onListenerConnected(){super.onListenerConnected();save();}
 public void onNotificationPosted(StatusBarNotification s){save();}
 public void onNotificationRemoved(StatusBarNotification s){save();}
}