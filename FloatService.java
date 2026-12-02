package com.example.floating;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.*;
import android.view.*;
import android.widget.*;

public class FloatService extends Service {
 private WindowManager wm; private View bubble; private WindowManager.LayoutParams params;
 @Override public IBinder onBind(Intent i){return null;}
 @Override public void onCreate(){
  super.onCreate();
  NotificationChannel c=new NotificationChannel("float","Floating control",NotificationManager.IMPORTANCE_LOW);
  getSystemService(NotificationManager.class).createNotificationChannel(c);
  startForeground(1,new Notification.Builder(this,"float").setContentTitle("Floating Auto Draw is on").setSmallIcon(android.R.drawable.ic_menu_edit).build());
  wm=(WindowManager)getSystemService(WINDOW_SERVICE);
  TextView v=new TextView(this); v.setText("✎"); v.setTextColor(Color.WHITE); v.setTextSize(25); v.setGravity(Gravity.CENTER);
  GradientDrawable bg=new GradientDrawable(); bg.setShape(1); bg.setColor(0xEE1976D2); v.setBackground(bg); bubble=v;
  int size=(int)(58*getResources().getDisplayMetrics().density);
  params=new WindowManager.LayoutParams(size,size,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);
  params.gravity=Gravity.TOP|Gravity.START; params.x=40; params.y=250;
  v.setOnTouchListener(new View.OnTouchListener(){float sx,sy;int x,y;long down;
   public boolean onTouch(View view,MotionEvent e){
    if(e.getAction()==0){sx=e.getRawX();sy=e.getRawY();x=params.x;y=params.y;down=System.currentTimeMillis();return true;}
    if(e.getAction()==2){params.x=x+(int)(e.getRawX()-sx);params.y=y+(int)(e.getRawY()-sy);wm.updateViewLayout(bubble,params);return true;}
    if(e.getAction()==1){if(Math.abs(e.getRawX()-sx)<10&&Math.abs(e.getRawY()-sy)<10){Intent a=new Intent(FloatService.this,MainActivity.class);a.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(a);}return true;}return true;
   }});
  wm.addView(bubble,params);
 }
 @Override public void onDestroy(){if(bubble!=null){wm.removeView(bubble);bubble=null;}super.onDestroy();}
}
