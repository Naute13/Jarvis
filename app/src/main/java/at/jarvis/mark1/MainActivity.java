package at.jarvis.mark1;
import android.app.*; import android.os.*; import android.content.*; import android.graphics.Color; import android.speech.tts.TextToSpeech; import android.widget.*; import java.util.Locale;
public class MainActivity extends Activity {
 TextToSpeech tts; boolean ready; TextView log; android.content.SharedPreferences prefs;
 void record(String s){ String v=java.time.LocalDateTime.now().withNano(0)+"  "+s+"\n"+prefs.getString("log",""); prefs.edit().putString("log",v.substring(0,Math.min(v.length(),16000))).apply(); log.setText(prefs.getString("log","")); }
 void speak(String s){ if(ready) tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,"jarvis"); }
 void button(LinearLayout l,String s,Runnable r){ Button b=new Button(this); b.setText(s); l.addView(b); b.setOnClickListener(v->r.run()); }
 public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("local",0); tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS){ready=tts.setLanguage(Locale.GERMANY)>=0;}});
 ScrollView scroll=new ScrollView(this); LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(32,100,32,48); l.setBackgroundColor(Color.rgb(5,15,25)); scroll.addView(l); setContentView(scroll);
 TextView title=new TextView(this); title.setText("J.A.R.V.I.S.\nMARK I • 0.1.0"); title.setTextSize(30); title.setTextColor(Color.CYAN); l.addView(title);
 TextView info=new TextView(this); info.setText("Lokaler Prototyp • KI noch nicht verbunden"); l.addView(info);
 EditText input=new EditText(this); input.setHint("Aufgabe eingeben"); l.addView(input);
 button(l,"Aufgabe lokal speichern",()->{String s=input.getText().toString().trim(); if(!s.isEmpty()){record("Aufgabe gespeichert: "+s); input.setText(""); speak("Aufgabe gespeichert, Sir.");}});
 button(l,"Sprachausgabe testen",()->speak("Guten Tag, Sir. System bereit."));
 button(l,"Hintergrunddienst starten",()->{if(Build.VERSION.SDK_INT>=33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=0){requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},1);return;} startForegroundService(new Intent(this,MonitorService.class));record("Start des Hintergrunddienstes angefordert");});
 button(l,"NOT-AUS",()->{stopService(new Intent(this,MonitorService.class));if(tts!=null)tts.stop();record("Not-Aus ausgelöst");});
 button(l,"Protokoll löschen",()->{prefs.edit().remove("log").apply();log.setText("");});
 log=new TextView(this);log.setTextIsSelectable(true);log.setText(prefs.getString("log",""));l.addView(log);
 }
 protected void onDestroy(){if(tts!=null)tts.shutdown();super.onDestroy();}
}
