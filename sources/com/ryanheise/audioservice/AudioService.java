package com.ryanheise.audioservice;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.LruCache;
import android.util.Size;
import android.view.KeyEvent;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.VolumeProviderCompat;
import androidx.media.app.NotificationCompat;
import androidx.media.utils.MediaConstants;
import androidx.media3.common.C0104C;
import androidx.media3.extractor.p003ts.PsExtractor;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.embedding.engine.FlutterEngine;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.bv2;
import p000.k61;
import p000.rx1;
import p000.xu2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioService extends MediaBrowserServiceCompat {
    private static final long AUTO_ENABLED_ACTIONS = 3669711;
    private static final String BROWSABLE_ROOT_ID = "root";
    public static final String CONTENT_STYLE_BROWSABLE_HINT = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT";
    public static final int CONTENT_STYLE_CATEGORY_GRID_ITEM_HINT_VALUE = 4;
    public static final int CONTENT_STYLE_CATEGORY_LIST_ITEM_HINT_VALUE = 3;
    public static final int CONTENT_STYLE_GRID_ITEM_HINT_VALUE = 2;
    public static final int CONTENT_STYLE_LIST_ITEM_HINT_VALUE = 1;
    public static final String CONTENT_STYLE_PLAYABLE_HINT = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT";
    public static final String CONTENT_STYLE_SUPPORTED = "android.media.browse.CONTENT_STYLE_SUPPORTED";
    public static final String CUSTOM_ACTION_FAST_FORWARD = "com.ryanheise.audioservice.action.FAST_FORWARD";
    public static final String CUSTOM_ACTION_REWIND = "com.ryanheise.audioservice.action.REWIND";
    public static final String CUSTOM_ACTION_STOP = "com.ryanheise.audioservice.action.STOP";
    public static final int KEYCODE_BYPASS_PAUSE = 130;
    public static final int KEYCODE_BYPASS_PLAY = 91;
    public static final int MAX_COMPACT_ACTIONS = 3;
    public static final String NOTIFICATION_CLICK_ACTION = "com.ryanheise.audioservice.NOTIFICATION_CLICK";
    private static final int NOTIFICATION_ID = 1124;
    private static final String RECENT_ROOT_ID = "recent";
    private static final int REQUEST_CONTENT_INTENT = 1000;
    private static final String SHARED_PREFERENCES_NAME = "audio_service_preferences";
    private static PendingIntent contentIntent;
    static AudioService instance;
    private static ServiceListener listener;
    private Bitmap artBitmap;
    private LruCache<String, Bitmap> artBitmapCache;
    private int[] compactActionIndices;
    private AudioServiceConfig config;
    private FlutterEngine flutterEngine;
    private MediaMetadataCompat mediaMetadata;
    private MediaSessionCompat mediaSession;
    private MediaSessionCallback mediaSessionCallback;
    private String notificationChannelId;
    private boolean notificationCreated;
    private int repeatMode;
    private int shuffleMode;
    private VolumeProviderCompat volumeProvider;
    private PowerManager.WakeLock wakeLock;
    private static List<MediaSessionCompat.QueueItem> queue = new ArrayList();
    private static final Map<String, MediaMetadataCompat> mediaMetadataCache = new HashMap();
    private List<MediaControl> controls = new ArrayList();
    private List<xu2> nativeActions = new ArrayList();
    private List<PlaybackStateCompat.CustomAction> customActions = new ArrayList();
    private boolean playing = false;
    private AudioProcessingState processingState = AudioProcessingState.idle;
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ryanheise.audioservice.AudioService$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C12433 {
        static final /* synthetic */ int[] $SwitchMap$com$ryanheise$audioservice$AudioProcessingState;

        static {
            int[] iArr = new int[AudioProcessingState.values().length];
            $SwitchMap$com$ryanheise$audioservice$AudioProcessingState = iArr;
            try {
                iArr[AudioProcessingState.idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ryanheise$audioservice$AudioProcessingState[AudioProcessingState.loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ryanheise$audioservice$AudioProcessingState[AudioProcessingState.buffering.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ryanheise$audioservice$AudioProcessingState[AudioProcessingState.ready.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$ryanheise$audioservice$AudioProcessingState[AudioProcessingState.completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$ryanheise$audioservice$AudioProcessingState[AudioProcessingState.error.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface ServiceListener {
        void onAddQueueItem(MediaMetadataCompat mediaMetadataCompat);

        void onAddQueueItemAt(MediaMetadataCompat mediaMetadataCompat, int i);

        void onAdjustVolume(int i);

        void onClick(MediaButton mediaButton);

        void onClose();

        void onCustomAction(String str, Bundle bundle);

        void onDestroy();

        void onFastForward();

        void onLoadChildren(String str, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle);

        void onLoadItem(String str, MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result);

        void onPause();

        void onPlay();

        void onPlayFromMediaId(String str, Bundle bundle);

        void onPlayFromSearch(String str, Bundle bundle);

        void onPlayFromUri(Uri uri, Bundle bundle);

        void onPlayMediaItem(MediaMetadataCompat mediaMetadataCompat);

        void onPrepare();

        void onPrepareFromMediaId(String str, Bundle bundle);

        void onPrepareFromSearch(String str, Bundle bundle);

        void onPrepareFromUri(Uri uri, Bundle bundle);

        void onRemoveQueueItem(MediaMetadataCompat mediaMetadataCompat);

        void onRemoveQueueItemAt(int i);

        void onRewind();

        void onSearch(String str, Bundle bundle, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result);

        void onSeekTo(long j);

        void onSetCaptioningEnabled(boolean z);

        void onSetPlaybackSpeed(float f);

        void onSetRating(RatingCompat ratingCompat);

        void onSetRating(RatingCompat ratingCompat, Bundle bundle);

        void onSetRepeatMode(int i);

        void onSetShuffleMode(int i);

        void onSetVolumeTo(int i);

        void onSkipToNext();

        void onSkipToPrevious();

        void onSkipToQueueItem(long j);

        void onStop();

        void onTaskRemoved();
    }

    private void acquireWakeLock() {
        if (this.wakeLock.isHeld()) {
            return;
        }
        this.wakeLock.acquire();
    }

    private void activateMediaSession() {
        if (this.mediaSession.isActive()) {
            return;
        }
        this.mediaSession.setActive(true);
    }

    private Notification buildNotification() {
        int[] iArr = this.compactActionIndices;
        if (iArr == null) {
            int iMin = Math.min(3, this.nativeActions.size());
            int[] iArr2 = new int[iMin];
            for (int i = 0; i < iMin; i++) {
                iArr2[i] = i;
            }
            iArr = iArr2;
        }
        bv2 notificationBuilder = getNotificationBuilder();
        MediaMetadataCompat mediaMetadataCompat = this.mediaMetadata;
        if (mediaMetadataCompat != null) {
            MediaDescriptionCompat description = mediaMetadataCompat.getDescription();
            if (description.getTitle() != null) {
                CharSequence title = description.getTitle();
                notificationBuilder.getClass();
                notificationBuilder.f1771e = bv2.m1652b(title);
            }
            if (description.getSubtitle() != null) {
                CharSequence subtitle = description.getSubtitle();
                notificationBuilder.getClass();
                notificationBuilder.f1772f = bv2.m1652b(subtitle);
            }
            if (description.getDescription() != null) {
                CharSequence description2 = description.getDescription();
                notificationBuilder.getClass();
                notificationBuilder.f1779m = bv2.m1652b(description2);
            }
            synchronized (this) {
                try {
                    Bitmap bitmap = this.artBitmap;
                    if (bitmap != null) {
                        notificationBuilder.m1656e(bitmap);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.config.androidNotificationClickStartsActivity) {
            notificationBuilder.f1773g = this.mediaSession.getController().getSessionActivity();
        }
        int i2 = this.config.notificationColor;
        if (i2 != -1) {
            notificationBuilder.f1787u = i2;
        }
        for (xu2 xu2Var : this.nativeActions) {
            if (xu2Var != null) {
                notificationBuilder.f1768b.add(xu2Var);
            } else {
                notificationBuilder.getClass();
            }
        }
        NotificationCompat.MediaStyle mediaSession = new NotificationCompat.MediaStyle().setMediaSession(this.mediaSession.getSessionToken());
        if (Build.VERSION.SDK_INT < 33) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        if (this.config.androidNotificationOngoing) {
            mediaSession.setShowCancelButton(true);
            mediaSession.setCancelButtonIntent(buildMediaButtonPendingIntent(1L));
            notificationBuilder.m1655d(2, true);
        }
        notificationBuilder.m1658g(mediaSession);
        return notificationBuilder.m1653a();
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int i6 = i3 / 2;
        int i7 = i4 / 2;
        while (i6 / i5 >= i2 && i7 / i5 >= i) {
            i5 *= 2;
        }
        return i5;
    }

    private void createChannel() {
        NotificationManager notificationManager = getNotificationManager();
        if (notificationManager.getNotificationChannel(this.notificationChannelId) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(this.notificationChannelId, this.config.androidNotificationChannelName, 2);
            notificationChannel.setShowBadge(this.config.androidShowNotificationBadge);
            String str = this.config.androidNotificationChannelDescription;
            if (str != null) {
                notificationChannel.setDescription(str);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    private void deactivateMediaSession() {
        if (this.mediaSession.isActive()) {
            this.mediaSession.setActive(false);
        }
        getNotificationManager().cancel(NOTIFICATION_ID);
    }

    private void enterPlayingState() {
        Intent intent = new Intent(this, (Class<?>) AudioService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            rx1.m9708u(this, intent);
        } else {
            startService(intent);
        }
        if (!this.mediaSession.isActive()) {
            this.mediaSession.setActive(true);
        }
        acquireWakeLock();
        this.mediaSession.setSessionActivity(contentIntent);
        internalStartForeground();
    }

    private void exitForegroundState() {
        stopForeground(2);
        releaseWakeLock();
    }

    private void exitPlayingState() {
        if (this.config.androidStopForegroundOnPause) {
            exitForegroundState();
        }
    }

    public static MediaMetadataCompat getMediaMetadata(String str) {
        return mediaMetadataCache.get(str);
    }

    private bv2 getNotificationBuilder() {
        if (Build.VERSION.SDK_INT >= 26) {
            createChannel();
        }
        bv2 bv2Var = new bv2(this, this.notificationChannelId);
        bv2Var.f1788v = 1;
        bv2Var.f1777k = false;
        bv2Var.f1765A.deleteIntent = buildDeletePendingIntent();
        bv2Var.f1765A.icon = getResourceId(this.config.androidNotificationIcon);
        return bv2Var;
    }

    private NotificationManager getNotificationManager() {
        return (NotificationManager) getSystemService("notification");
    }

    public static void init(ServiceListener serviceListener) {
        listener = serviceListener;
    }

    private void internalStartForeground() {
        startForeground(NOTIFICATION_ID, buildNotification());
        this.notificationCreated = true;
    }

    private Bundle mapToBundle(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                bundle.putInt(string, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(string, ((Long) value).longValue());
            } else {
                bundle.putString(string, value.toString());
            }
        }
        return bundle;
    }

    private boolean needCustomMediaControl(MediaControl mediaControl) {
        return mediaControl.customAction != null;
    }

    private MediaMetadataCompat putArtToMetadata(MediaMetadataCompat mediaMetadataCompat) {
        return new MediaMetadataCompat.Builder(mediaMetadataCompat).putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, this.artBitmap).putBitmap(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, this.artBitmap).build();
    }

    private void releaseMediaSession() {
        if (this.mediaSession == null) {
            return;
        }
        deactivateMediaSession();
        this.mediaSession.release();
        this.mediaSession = null;
    }

    private void releaseWakeLock() {
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
    }

    public static int toKeyCode(long j) {
        if (j == 4) {
            return 91;
        }
        if (j == 2) {
            return 130;
        }
        return PlaybackStateCompat.toKeyCode(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNotification() {
        if (this.notificationCreated) {
            getNotificationManager().notify(NOTIFICATION_ID, buildNotification());
        }
    }

    public PendingIntent buildDeletePendingIntent() {
        Intent intent = new Intent(this, (Class<?>) MediaButtonReceiver.class);
        intent.setAction(MediaButtonReceiver.ACTION_NOTIFICATION_DELETE);
        return PendingIntent.getBroadcast(this, 0, intent, C0104C.BUFFER_FLAG_NOT_DEPENDED_ON);
    }

    public PendingIntent buildMediaButtonPendingIntent(long j) {
        int keyCode = toKeyCode(j);
        if (keyCode == 0) {
            return null;
        }
        Intent intent = new Intent(this, (Class<?>) MediaButtonReceiver.class);
        intent.setAction("android.intent.action.MEDIA_BUTTON");
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, keyCode));
        return PendingIntent.getBroadcast(this, keyCode, intent, C0104C.BUFFER_FLAG_NOT_DEPENDED_ON);
    }

    public void configure(AudioServiceConfig audioServiceConfig) {
        this.config = audioServiceConfig;
        String str = audioServiceConfig.androidNotificationChannelId;
        if (str == null) {
            str = getApplication().getPackageName() + ".channel";
        }
        this.notificationChannelId = str;
        if (audioServiceConfig.activityClassName != null) {
            Context applicationContext = getApplicationContext();
            Intent intent = new Intent((String) null);
            intent.setComponent(new ComponentName(applicationContext, audioServiceConfig.activityClassName));
            intent.setAction(NOTIFICATION_CLICK_ACTION);
            contentIntent = PendingIntent.getActivity(applicationContext, 1000, intent, 201326592);
        } else {
            contentIntent = null;
        }
        if (audioServiceConfig.androidResumeOnClick) {
            return;
        }
        this.mediaSession.setMediaButtonReceiver(null);
    }

    public xu2 createAction(String str, String str2, long j) {
        return new xu2(str2, getResourceId(str), buildMediaButtonPendingIntent(j));
    }

    public PlaybackStateCompat.CustomAction createCustomAction(MediaControl mediaControl) {
        int resourceId = getResourceId(mediaControl.icon);
        CustomMediaAction customMediaAction = mediaControl.customAction;
        if (customMediaAction != null) {
            return new PlaybackStateCompat.CustomAction.Builder(customMediaAction.name, mediaControl.label, resourceId).setExtras(mapToBundle(mediaControl.customAction.extras)).build();
        }
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        long j = mediaControl.actionCode;
        if (j == 1) {
            return new PlaybackStateCompat.CustomAction.Builder(CUSTOM_ACTION_STOP, mediaControl.label, resourceId).build();
        }
        if (j == 64) {
            return new PlaybackStateCompat.CustomAction.Builder(CUSTOM_ACTION_FAST_FORWARD, mediaControl.label, resourceId).build();
        }
        if (j == 8) {
            return new PlaybackStateCompat.CustomAction.Builder(CUSTOM_ACTION_REWIND, mediaControl.label, resourceId).build();
        }
        return null;
    }

    public MediaMetadataCompat createMediaMetadata(String str, String str2, String str3, String str4, String str5, Long l, String str6, Boolean bool, String str7, String str8, String str9, RatingCompat ratingCompat, Map<?, ?> map) {
        MediaMetadataCompat.Builder builderPutString = new MediaMetadataCompat.Builder().putString(MediaMetadataCompat.METADATA_KEY_MEDIA_ID, str).putString(MediaMetadataCompat.METADATA_KEY_TITLE, str2);
        if (str3 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, str3);
        }
        if (str4 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, str4);
        }
        if (str5 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_GENRE, str5);
        }
        if (l != null) {
            builderPutString.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, l.longValue());
        }
        if (str6 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI, str6);
        }
        if (bool != null) {
            builderPutString.putLong("playable_long", bool.booleanValue() ? 1L : 0L);
        }
        if (str7 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE, str7);
        }
        if (str8 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, str8);
        }
        if (str9 != null) {
            builderPutString.putString(MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION, str9);
        }
        if (ratingCompat != null) {
            builderPutString.putRating(MediaMetadataCompat.METADATA_KEY_RATING, ratingCompat);
        }
        if (map != null) {
            Iterator<?> it = map.keySet().iterator();
            while (it.hasNext()) {
                String str10 = (String) it.next();
                Object obj = map.get(str10);
                if (obj instanceof Long) {
                    builderPutString.putLong(str10, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    builderPutString.putLong(str10, ((Integer) obj).intValue());
                } else if (obj instanceof String) {
                    builderPutString.putString(str10, (String) obj);
                } else if (obj instanceof Boolean) {
                    builderPutString.putLong(str10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                } else if (obj instanceof Double) {
                    builderPutString.putString(str10, obj.toString());
                }
            }
        }
        MediaMetadataCompat mediaMetadataCompatBuild = builderPutString.build();
        mediaMetadataCache.put(str, mediaMetadataCompatBuild);
        return mediaMetadataCompatBuild;
    }

    public AudioServiceConfig getConfig() {
        return this.config;
    }

    public int getPlaybackState() {
        int i = C12433.$SwitchMap$com$ryanheise$audioservice$AudioProcessingState[this.processingState.ordinal()];
        if (i == 2) {
            return 8;
        }
        if (i == 3) {
            return 6;
        }
        if (i == 4) {
            return this.playing ? 3 : 2;
        }
        if (i != 5) {
            return i != 6 ? 0 : 7;
        }
        return this.playing ? 3 : 2;
    }

    public AudioProcessingState getProcessingState() {
        return this.processingState;
    }

    public int getRepeatMode() {
        return this.repeatMode;
    }

    public int getResourceId(String str) {
        String[] strArrSplit = str.split("/");
        String str2 = strArrSplit[0];
        return getResources().getIdentifier(strArrSplit[1], str2, getApplicationContext().getPackageName());
    }

    public int getShuffleMode() {
        return this.shuffleMode;
    }

    public void handleDeleteNotification() {
        ServiceListener serviceListener = listener;
        if (serviceListener == null) {
            return;
        }
        serviceListener.onClose();
    }

    public boolean isPlaying() {
        return this.playing;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[Catch: Exception -> 0x003d, FileNotFoundException | IOException -> 0x0065, TryCatch #0 {Exception -> 0x003d, blocks: (B:6:0x000c, B:10:0x001f, B:12:0x0025, B:14:0x0038, B:17:0x0040, B:19:0x0046, B:20:0x004a, B:23:0x0054, B:25:0x0060, B:45:0x00b5, B:31:0x006b, B:33:0x0071, B:35:0x007b, B:37:0x0086, B:39:0x0097, B:41:0x009d, B:36:0x007f, B:43:0x00a8, B:44:0x00ad), top: B:50:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[Catch: Exception -> 0x003d, FileNotFoundException | IOException -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x003d, blocks: (B:6:0x000c, B:10:0x001f, B:12:0x0025, B:14:0x0038, B:17:0x0040, B:19:0x0046, B:20:0x004a, B:23:0x0054, B:25:0x0060, B:45:0x00b5, B:31:0x006b, B:33:0x0071, B:35:0x007b, B:37:0x0086, B:39:0x0097, B:41:0x009d, B:36:0x007f, B:43:0x00a8, B:44:0x00ad), top: B:50:0x000c }] */
    public Bitmap loadArtBitmap(String str, String str2) {
        FileDescriptor fileDescriptor;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap bitmapDecodeFileDescriptor = this.artBitmapCache.get(str);
        if (bitmapDecodeFileDescriptor != null) {
            return bitmapDecodeFileDescriptor;
        }
        try {
            Uri uri = Uri.parse(str);
            boolean zEquals = "content".equals(uri.getScheme());
            if (!zEquals) {
                fileDescriptor = null;
            } else {
                if (str2 == null) {
                    parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    }
                    return null;
                }
                try {
                    if (Build.VERSION.SDK_INT < 29) {
                        parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                        }
                        return null;
                    }
                    Size size = new Size(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM);
                    ContentResolver contentResolver = getContentResolver();
                    int width = this.config.artDownscaleWidth;
                    if (width == -1) {
                        width = size.getWidth();
                    }
                    int height = this.config.artDownscaleHeight;
                    if (height == -1) {
                        height = size.getHeight();
                    }
                    bitmapDecodeFileDescriptor = contentResolver.loadThumbnail(uri, new Size(width, height), null);
                    if (bitmapDecodeFileDescriptor == null) {
                        return null;
                    }
                    fileDescriptor = null;
                } catch (FileNotFoundException | IOException unused) {
                }
            }
            if (!zEquals || fileDescriptor != null) {
                if (this.config.artDownscaleWidth != -1) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    if (fileDescriptor != null) {
                        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    } else {
                        BitmapFactory.decodeFile(uri.getPath(), options);
                    }
                    AudioServiceConfig audioServiceConfig = this.config;
                    options.inSampleSize = calculateInSampleSize(options, audioServiceConfig.artDownscaleWidth, audioServiceConfig.artDownscaleHeight);
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFileDescriptor = fileDescriptor != null ? BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options) : BitmapFactory.decodeFile(uri.getPath(), options);
                } else {
                    bitmapDecodeFileDescriptor = fileDescriptor != null ? BitmapFactory.decodeFileDescriptor(fileDescriptor) : BitmapFactory.decodeFile(uri.getPath());
                }
            }
            this.artBitmapCache.put(str, bitmapDecodeFileDescriptor);
            return bitmapDecodeFileDescriptor;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        super.onCreate();
        instance = this;
        this.repeatMode = 0;
        this.shuffleMode = 0;
        this.notificationCreated = false;
        this.playing = false;
        this.processingState = AudioProcessingState.idle;
        this.mediaSession = new MediaSessionCompat(this, "media-session");
        configure(new AudioServiceConfig(getApplicationContext()));
        this.mediaSession.setFlags(4);
        this.mediaSession.setPlaybackState(new PlaybackStateCompat.Builder().setActions(AUTO_ENABLED_ACTIONS).build());
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        MediaSessionCallback mediaSessionCallback = new MediaSessionCallback();
        this.mediaSessionCallback = mediaSessionCallback;
        mediaSessionCompat.setCallback(mediaSessionCallback);
        setSessionToken(this.mediaSession.getSessionToken());
        this.mediaSession.setQueue(queue);
        this.wakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, AudioService.class.getName());
        this.artBitmapCache = new LruCache<String, Bitmap>(((int) (Runtime.getRuntime().maxMemory() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)) / 8) { // from class: com.ryanheise.audioservice.AudioService.1
            @Override // android.util.LruCache
            public int sizeOf(String str, Bitmap bitmap) {
                return bitmap.getByteCount() / 1024;
            }
        };
        this.flutterEngine = AudioServicePlugin.getFlutterEngine(this);
        System.out.println("flutterEngine warmed up");
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ServiceListener serviceListener = listener;
        if (serviceListener != null) {
            serviceListener.onDestroy();
            listener = null;
        }
        this.mediaMetadata = null;
        this.artBitmap = null;
        queue.clear();
        mediaMetadataCache.clear();
        this.controls.clear();
        this.artBitmapCache.evictAll();
        this.compactActionIndices = null;
        releaseMediaSession();
        stopForeground(this.config.androidResumeOnClick ? 2 : 1);
        releaseWakeLock();
        instance = null;
        this.notificationCreated = false;
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public MediaBrowserServiceCompat.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
        Boolean boolValueOf = bundle == null ? null : Boolean.valueOf(bundle.getBoolean(MediaBrowserServiceCompat.BrowserRoot.EXTRA_RECENT));
        if (boolValueOf == null) {
            boolValueOf = Boolean.FALSE;
        }
        return new MediaBrowserServiceCompat.BrowserRoot(boolValueOf.booleanValue() ? RECENT_ROOT_ID : BROWSABLE_ROOT_ID, this.config.getBrowsableRootExtras());
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void onLoadChildren(String str, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle) {
        ServiceListener serviceListener = listener;
        if (serviceListener == null) {
            result.sendResult(new ArrayList());
        } else {
            serviceListener.onLoadChildren(str, result, bundle);
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void onLoadItem(String str, MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result) {
        ServiceListener serviceListener = listener;
        if (serviceListener == null) {
            result.sendResult(null);
        } else {
            serviceListener.onLoadItem(str, result);
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void onSearch(String str, Bundle bundle, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        ServiceListener serviceListener = listener;
        if (serviceListener == null) {
            result.sendResult(new ArrayList());
        } else {
            serviceListener.onSearch(str, bundle, result);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        androidx.media.session.MediaButtonReceiver.handleIntent(this.mediaSession, intent);
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        ServiceListener serviceListener = listener;
        if (serviceListener != null) {
            serviceListener.onTaskRemoved();
        }
        super.onTaskRemoved(intent);
    }

    public void playMediaItem(MediaDescriptionCompat mediaDescriptionCompat) {
        this.mediaSessionCallback.onPlayMediaItem(mediaDescriptionCompat);
    }

    public synchronized void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        try {
            String string = mediaMetadataCompat.getString("artCacheFile");
            if (string != null) {
                this.artBitmap = loadArtBitmap(string, null);
                mediaMetadataCompat = putArtToMetadata(mediaMetadataCompat);
            } else {
                String string2 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI);
                if (string2 == null || !string2.startsWith("content:")) {
                    this.artBitmap = null;
                } else {
                    this.artBitmap = loadArtBitmap(string2, mediaMetadataCompat.getString("loadThumbnailUri"));
                    mediaMetadataCompat = putArtToMetadata(mediaMetadataCompat);
                }
            }
            this.mediaMetadata = mediaMetadataCompat;
            this.mediaSession.setMetadata(mediaMetadataCompat);
            this.handler.removeCallbacksAndMessages(null);
            this.handler.post(new k61(this, 8));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setPlaybackInfo(int i, Integer num, Integer num2, Integer num3) {
        if (i == 1) {
            this.mediaSession.setPlaybackToLocal(3);
            this.volumeProvider = null;
        } else if (i == 2) {
            if (this.volumeProvider != null && num.intValue() == this.volumeProvider.getVolumeControl() && num2.intValue() == this.volumeProvider.getMaxVolume()) {
                this.volumeProvider.setCurrentVolume(num3.intValue());
            } else {
                this.volumeProvider = new VolumeProviderCompat(num.intValue(), num2.intValue(), num3.intValue()) { // from class: com.ryanheise.audioservice.AudioService.2
                    @Override // androidx.media.VolumeProviderCompat
                    public void onAdjustVolume(int i2) {
                        if (AudioService.listener == null) {
                            return;
                        }
                        AudioService.listener.onAdjustVolume(i2);
                    }

                    @Override // androidx.media.VolumeProviderCompat
                    public void onSetVolumeTo(int i2) {
                        if (AudioService.listener == null) {
                            return;
                        }
                        AudioService.listener.onSetVolumeTo(i2);
                    }
                };
            }
            this.mediaSession.setPlaybackToRemote(this.volumeProvider);
        }
    }

    public synchronized void setQueue(List<MediaSessionCompat.QueueItem> list) {
        queue = list;
        this.mediaSession.setQueue(list);
    }

    public void setState(List<MediaControl> list, long j, int[] iArr, AudioProcessingState audioProcessingState, boolean z, long j2, long j3, float f, long j4, Integer num, String str, int i, int i2, boolean z2, Long l) {
        boolean z3 = list.equals(this.controls) ? !Arrays.equals(iArr, this.compactActionIndices) : true;
        this.controls = list;
        this.nativeActions.clear();
        this.customActions.clear();
        for (MediaControl mediaControl : list) {
            PlaybackStateCompat.CustomAction customActionCreateCustomAction = createCustomAction(mediaControl);
            if (customActionCreateCustomAction != null) {
                this.customActions.add(customActionCreateCustomAction);
            } else {
                this.nativeActions.add(createAction(mediaControl.icon, mediaControl.label, mediaControl.actionCode));
            }
        }
        this.compactActionIndices = iArr;
        boolean z4 = this.playing;
        AudioProcessingState audioProcessingState2 = this.processingState;
        this.processingState = audioProcessingState;
        this.playing = z;
        this.repeatMode = i;
        this.shuffleMode = i2;
        PlaybackStateCompat.Builder bufferedPosition = new PlaybackStateCompat.Builder().setActions(j | AUTO_ENABLED_ACTIONS).setState(getPlaybackState(), j2, f, j4).setBufferedPosition(j3);
        Iterator<PlaybackStateCompat.CustomAction> it = this.customActions.iterator();
        while (it.hasNext()) {
            bufferedPosition.addCustomAction(it.next());
        }
        if (l != null) {
            bufferedPosition.setActiveQueueItemId(l.longValue());
        }
        if (num != null && str != null) {
            bufferedPosition.setErrorMessage(num.intValue(), str);
        } else if (str != null) {
            bufferedPosition.setErrorMessage(-987654, str);
        }
        if (this.mediaMetadata != null) {
            Bundle bundle = new Bundle();
            bundle.putString(MediaConstants.PLAYBACK_STATE_EXTRAS_KEY_MEDIA_ID, this.mediaMetadata.getDescription().getMediaId());
            bufferedPosition.setExtras(bundle);
        }
        this.mediaSession.setPlaybackState(bufferedPosition.build());
        this.mediaSession.setRepeatMode(i);
        this.mediaSession.setShuffleMode(i2);
        this.mediaSession.setCaptioningEnabled(z2);
        if (!z4 && z) {
            enterPlayingState();
        } else if (z4 && !z) {
            exitPlayingState();
        }
        AudioProcessingState audioProcessingState3 = AudioProcessingState.idle;
        if (audioProcessingState2 != audioProcessingState3 && audioProcessingState == audioProcessingState3) {
            stop();
        } else {
            if (audioProcessingState == audioProcessingState3 || !z3) {
                return;
            }
            updateNotification();
        }
    }

    public void stop() {
        deactivateMediaSession();
        stopSelf();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public class MediaSessionCallback extends MediaSessionCompat.Callback {
        public MediaSessionCallback() {
        }

        private MediaButton eventToButton(KeyEvent keyEvent) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 79 || keyCode == 85) {
                return MediaButton.media;
            }
            if (keyCode != 87) {
                return keyCode != 88 ? MediaButton.media : MediaButton.previous;
            }
            return MediaButton.next;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onAddQueueItem(AudioService.getMediaMetadata(mediaDescriptionCompat.getMediaId()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onCustomAction(String str, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            if (AudioService.CUSTOM_ACTION_STOP.equals(str)) {
                AudioService.listener.onStop();
                return;
            }
            if (AudioService.CUSTOM_ACTION_FAST_FORWARD.equals(str)) {
                AudioService.listener.onFastForward();
            } else if (AudioService.CUSTOM_ACTION_REWIND.equals(str)) {
                AudioService.listener.onRewind();
            } else {
                AudioService.listener.onCustomAction(str, bundle);
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onFastForward() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onFastForward();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public boolean onMediaButtonEvent(Intent intent) {
            if (AudioService.listener == null) {
                return false;
            }
            KeyEvent keyEvent = (KeyEvent) intent.getExtras().getParcelable("android.intent.extra.KEY_EVENT");
            if (keyEvent.getAction() != 0) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79) {
                if (keyCode == 130) {
                    onPause();
                    return true;
                }
                if (keyCode != 126 && keyCode != 127) {
                    switch (keyCode) {
                        case 85:
                        case 87:
                        case 88:
                            break;
                        case 86:
                            onStop();
                            return true;
                        case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                            onRewind();
                            return true;
                        case 90:
                            onFastForward();
                            return true;
                        case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
                            onPlay();
                            return true;
                        default:
                            return true;
                    }
                }
            }
            AudioService.listener.onClick(eventToButton(keyEvent));
            return true;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPause() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPause();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPlay() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPlay();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPlayFromMediaId(String str, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPlayFromMediaId(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPlayFromSearch(String str, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPlayFromSearch(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPlayFromUri(Uri uri, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPlayFromUri(uri, bundle);
        }

        public void onPlayMediaItem(MediaDescriptionCompat mediaDescriptionCompat) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onPlayMediaItem(AudioService.getMediaMetadata(mediaDescriptionCompat.getMediaId()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPrepare() {
            if (AudioService.listener == null) {
                return;
            }
            if (!AudioService.this.mediaSession.isActive()) {
                AudioService.this.mediaSession.setActive(true);
            }
            AudioService.listener.onPrepare();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPrepareFromMediaId(String str, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            if (!AudioService.this.mediaSession.isActive()) {
                AudioService.this.mediaSession.setActive(true);
            }
            AudioService.listener.onPrepareFromMediaId(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPrepareFromSearch(String str, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            if (!AudioService.this.mediaSession.isActive()) {
                AudioService.this.mediaSession.setActive(true);
            }
            AudioService.listener.onPrepareFromSearch(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onPrepareFromUri(Uri uri, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            if (!AudioService.this.mediaSession.isActive()) {
                AudioService.this.mediaSession.setActive(true);
            }
            AudioService.listener.onPrepareFromUri(uri, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onRemoveQueueItem(AudioService.getMediaMetadata(mediaDescriptionCompat.getMediaId()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onRewind() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onRewind();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSeekTo(long j) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSeekTo(j);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetCaptioningEnabled(boolean z) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetCaptioningEnabled(z);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetPlaybackSpeed(float f) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetPlaybackSpeed(f);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetRating(RatingCompat ratingCompat) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetRating(ratingCompat);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetRepeatMode(int i) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetRepeatMode(i);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetShuffleMode(int i) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetShuffleMode(i);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSkipToNext() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSkipToNext();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSkipToPrevious() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSkipToPrevious();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSkipToQueueItem(long j) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSkipToQueueItem(j);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onStop() {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onStop();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onSetRating(RatingCompat ratingCompat, Bundle bundle) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onSetRating(ratingCompat, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (AudioService.listener == null) {
                return;
            }
            AudioService.listener.onAddQueueItemAt(AudioService.getMediaMetadata(mediaDescriptionCompat.getMediaId()), i);
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void onLoadChildren(String str, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        onLoadChildren(str, result, null);
    }
}
