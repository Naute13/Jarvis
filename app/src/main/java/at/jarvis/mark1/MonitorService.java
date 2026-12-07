package at.jarvis.mark1;
import android.app.*;import android.content.*;import android.os.*;
public class MonitorService extends Service {
 public int onStartCommand(Intent i,int flags,int id){ if(i!=null && "STOP".equals(i.getAction())){stopSelf();return START_NOT_STICKY;} NotificationManager n=getSystemService(NotificationManager.class);n.createNotificationChannel(new NotificationChannel("monitor","JARVIS Hintergrunddienst",NotificationManager.IMPORTANCE_LOW)); PendingIntent stop=PendingIntent.getService(this,1,new Intent(this,MonitorService.class).setAction("STOP"),PendingIntent.FLAG_IMMUTABLE);startForeground(1,new Notification.Builder(this,"monitor").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("J.A.R.V.I.S.").setContentText("Lokaler Dienst aktiv – noch keine KI-Ausführung").setOngoing(true).addAction(new Notification.Action.Builder(null,"Stoppen",stop).build()).build());return START_NOT_STICKY; }
 public IBinder onBind(Intent i){return null;}
}
