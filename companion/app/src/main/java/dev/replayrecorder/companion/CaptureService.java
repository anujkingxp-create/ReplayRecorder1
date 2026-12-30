package dev.replayrecorder.companion;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.IBinder;

public final class CaptureService extends Service {
    static final String EXTRA_RESULT_CODE = "result_code";
    static final String EXTRA_DATA = "result_data";
    private static final String CHANNEL = "replay_capture";
    private MediaProjection projection;

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        createChannel();
        Notification notification = new Notification.Builder(this, CHANNEL)
            .setContentTitle("Replay Recorder")
            .setContentText("Screen-capture permission granted; encoder integration is not yet included.")
            .setSmallIcon(android.R.drawable.presence_video_online).build();
        startForeground(1, notification);
        if (intent != null && intent.hasExtra(EXTRA_DATA)) {
            MediaProjectionManager manager = (MediaProjectionManager)getSystemService(MEDIA_PROJECTION_SERVICE);
            projection = manager.getMediaProjection(intent.getIntExtra(EXTRA_RESULT_CODE, 0),
                (Intent)intent.getParcelableExtra(EXTRA_DATA));
        }
        // MediaProjection is acquired, but no VirtualDisplay/MediaRecorder encoder is wired yet.
        return START_NOT_STICKY;
    }

    private void createChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel c = new NotificationChannel(CHANNEL, "Screen recording", NotificationManager.IMPORTANCE_LOW);
            getSystemService(NotificationManager.class).createNotificationChannel(c);
        }
    }
    @Override public void onDestroy() { if (projection != null) projection.stop(); super.onDestroy(); }
    @Override public IBinder onBind(Intent intent) { return null; }
}
