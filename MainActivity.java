package com.example.floating;

import android.app.*;
import android.os.*;
import android.content.*;
import android.net.Uri;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class MainActivity extends ComponentActivity {
  private TextView status;
  private Uri imageUri;
  private ActivityResultLauncher<String> picker;
  @Override public void onCreate(Bundle b) {
    super.onCreate(b);
    LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(28,36,28,28);
    TextView title=new TextView(this); title.setText("Floating Auto Draw"); title.setTextSize(24); root.addView(title);
    status=new TextView(this); status.setText("1) Enable overlay and accessibility permissions.\n2) Choose an image.\n3) Open your drawing app and start from the floating button."); root.addView(status);
    Button on=new Button(this); on.setText("ON – Show floating icon"); on.setOnClickListener(v->{
      if(!Settings.canDrawOverlays(this)){startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName())));return;}
      if(Build.VERSION.SDK_INT>=26) startForegroundService(new Intent(this,FloatService.class)); else startService(new Intent(this,FloatService.class));
    }); root.addView(on);
    Button off=new Button(this); off.setText("OFF – Hide floating icon"); off.setOnClickListener(v->stopService(new Intent(this,FloatService.class))); root.addView(off);
    Button access=new Button(this); access.setText("Enable drawing accessibility service"); access.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))); root.addView(access);
    picker=registerForActivityResult(new ActivityResultContracts.GetContent(), uri->{if(uri!=null){imageUri=uri; getSharedPreferences("draw",0).edit().putString("image",uri.toString()).apply(); status.setText("Image selected. Open a drawing app, then tap the floating icon.");}});
    Button choose=new Button(this); choose.setText("Choose image from Gallery"); choose.setOnClickListener(v->picker.launch("image/*")); root.addView(choose);
    Button info=new Button(this); info.setText("How to use"); info.setOnClickListener(v->new AlertDialog.Builder(this).setMessage("This starter project provides the floating control and gesture permission integration. Full image-to-stroke tracing and square target calibration are not implemented yet.").setPositiveButton("OK",null).show()); root.addView(info);
    setContentView(root);
  }
}
