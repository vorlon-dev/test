package com.ryanheise.audioservice;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.ktor.http.LinkHeader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioServicePlugin implements FlutterPlugin, ActivityAware {
    private static final String CHANNEL_CLIENT = "com.ryanheise.audio_service.client.methods";
    private static final String CHANNEL_HANDLER = "com.ryanheise.audio_service.handler.methods";
    private static AudioHandlerInterface audioHandlerInterface = null;
    private static MethodChannel.Result configureResult = null;
    private static String flutterEngineId = "audio_service_engine";
    private static boolean flutterReady;
    private static ClientInterface mainClientInterface;
    private static MediaBrowserCompat mediaBrowser;
    private static MediaControllerCompat mediaController;
    private ActivityPluginBinding activityPluginBinding;
    private Context applicationContext;
    private ClientInterface clientInterface;
    private final MediaBrowserCompat.ConnectionCallback connectionCallback = new MediaBrowserCompat.ConnectionCallback() { // from class: com.ryanheise.audioservice.AudioServicePlugin.2
        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            if (AudioServicePlugin.this.applicationContext == null) {
                return;
            }
            try {
                AudioServicePlugin.mediaController = new MediaControllerCompat(AudioServicePlugin.this.applicationContext, AudioServicePlugin.mediaBrowser.getSessionToken());
                Activity activity = AudioServicePlugin.mainClientInterface != null ? AudioServicePlugin.mainClientInterface.activity : null;
                if (activity != null) {
                    MediaControllerCompat.setMediaController(activity, AudioServicePlugin.mediaController);
                }
                AudioServicePlugin.mediaController.registerCallback(AudioServicePlugin.controllerCallback);
                if (AudioServicePlugin.configureResult != null) {
                    AudioServicePlugin.configureResult.success(AudioServicePlugin.mapOf(new Object[0]));
                    AudioServicePlugin.configureResult = null;
                }
            } catch (Exception e) {
                System.out.println("onConnected error: " + e.getMessage());
                e.printStackTrace();
                if (AudioServicePlugin.configureResult == null) {
                    AudioServicePlugin.this.clientInterface.setServiceConnectionFailed(true);
                    return;
                }
                AudioServicePlugin.configureResult.error("onConnected error: " + e.getMessage(), null, null);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            if (AudioServicePlugin.configureResult != null) {
                AudioServicePlugin.configureResult.error("Unable to bind to AudioService. Please ensure you have declared a <service> element as described in the README.", null, null);
            } else {
                AudioServicePlugin.this.clientInterface.setServiceConnectionFailed(true);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            System.out.println("### UNHANDLED: onConnectionSuspended");
        }
    };
    private FlutterPlugin.FlutterPluginBinding flutterPluginBinding;
    private PluginRegistry.NewIntentListener newIntentListener;
    private static final Set<ClientInterface> clientInterfaces = new HashSet();
    private static final long bootTime = System.currentTimeMillis() - SystemClock.elapsedRealtime();
    private static final MediaControllerCompat.Callback controllerCallback = new MediaControllerCompat.Callback() { // from class: com.ryanheise.audioservice.AudioServicePlugin.1
    };

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class ClientInterface implements MethodChannel.MethodCallHandler {
        private Activity activity;
        private final MethodChannel channel;
        private Context context;
        public final BinaryMessenger messenger;
        private boolean serviceConnectionFailed;
        private boolean wrongEngineDetected;

        public ClientInterface(BinaryMessenger binaryMessenger) {
            this.messenger = binaryMessenger;
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, AudioServicePlugin.CHANNEL_CLIENT);
            this.channel = methodChannel;
            methodChannel.setMethodCallHandler(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActivity(Activity activity) {
            this.activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setContext(Context context) {
            this.context = context;
        }

        @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
            try {
                if (this.wrongEngineDetected) {
                    throw new IllegalStateException("The Activity class declared in your AndroidManifest.xml is wrong or has not provided the correct FlutterEngine. Please see the README for instructions.");
                }
                String str = methodCall.method;
                if (str.hashCode() == -804429082 && str.equals("configure")) {
                    if (this.serviceConnectionFailed) {
                        throw new IllegalStateException("Unable to bind to AudioService. Please ensure you have declared a <service> element as described in the README.");
                    }
                    AudioServicePlugin.flutterReady = true;
                    Map map = (Map) ((Map) methodCall.arguments).get("config");
                    AudioServiceConfig audioServiceConfig = new AudioServiceConfig(this.context.getApplicationContext());
                    audioServiceConfig.androidNotificationClickStartsActivity = ((Boolean) map.get("androidNotificationClickStartsActivity")).booleanValue();
                    audioServiceConfig.androidNotificationOngoing = ((Boolean) map.get("androidNotificationOngoing")).booleanValue();
                    audioServiceConfig.androidResumeOnClick = ((Boolean) map.get("androidResumeOnClick")).booleanValue();
                    audioServiceConfig.androidNotificationChannelId = (String) map.get("androidNotificationChannelId");
                    audioServiceConfig.androidNotificationChannelName = (String) map.get("androidNotificationChannelName");
                    audioServiceConfig.androidNotificationChannelDescription = (String) map.get("androidNotificationChannelDescription");
                    audioServiceConfig.notificationColor = map.get("notificationColor") == null ? -1 : AudioServicePlugin.getInt(map.get("notificationColor")).intValue();
                    audioServiceConfig.androidNotificationIcon = (String) map.get("androidNotificationIcon");
                    audioServiceConfig.androidShowNotificationBadge = ((Boolean) map.get("androidShowNotificationBadge")).booleanValue();
                    audioServiceConfig.androidStopForegroundOnPause = ((Boolean) map.get("androidStopForegroundOnPause")).booleanValue();
                    audioServiceConfig.artDownscaleWidth = map.get("artDownscaleWidth") != null ? ((Integer) map.get("artDownscaleWidth")).intValue() : -1;
                    audioServiceConfig.artDownscaleHeight = map.get("artDownscaleHeight") != null ? ((Integer) map.get("artDownscaleHeight")).intValue() : -1;
                    audioServiceConfig.setBrowsableRootExtras((Map) map.get("androidBrowsableRootExtras"));
                    Activity activity = this.activity;
                    if (activity != null) {
                        audioServiceConfig.activityClassName = activity.getClass().getName();
                    }
                    audioServiceConfig.save();
                    AudioService audioService = AudioService.instance;
                    if (audioService != null) {
                        audioService.configure(audioServiceConfig);
                    }
                    AudioServicePlugin.mainClientInterface = this;
                    if (AudioServicePlugin.audioHandlerInterface == null) {
                        AudioServicePlugin.audioHandlerInterface = new AudioHandlerInterface(this.messenger);
                        AudioService.init(AudioServicePlugin.audioHandlerInterface);
                    } else {
                        if (AudioServicePlugin.audioHandlerInterface.messenger != this.messenger) {
                            AudioServicePlugin.audioHandlerInterface.switchToMessenger(this.messenger);
                        }
                        AudioServicePlugin.audioHandlerInterface.invokePendingMethods();
                    }
                    if (AudioServicePlugin.mediaController != null) {
                        result.success(AudioServicePlugin.mapOf(new Object[0]));
                    } else {
                        AudioServicePlugin.configureResult = result;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                result.error(e.getMessage(), null, null);
            }
        }

        public void setServiceConnectionFailed(boolean z) {
            this.serviceConnectionFailed = z;
        }

        public void setWrongEngineDetected(boolean z) {
            this.wrongEngineDetected = z;
        }

        public boolean wasLaunchedFromRecents() {
            return (this.activity.getIntent().getFlags() & 1048576) == 1048576;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class MethodInvocation {
        public final Object arg;
        public final String method;
        public final MethodChannel.Result result;

        public MethodInvocation(String str, Object obj, MethodChannel.Result result) {
            this.method = str;
            this.arg = obj;
            this.result = result;
        }
    }

    private static MediaDescriptionCompat addExtrasToMediaDescription(MediaDescriptionCompat mediaDescriptionCompat, Map<?, ?> map) {
        if (map == null || map.isEmpty()) {
            return mediaDescriptionCompat;
        }
        Bundle bundle = new Bundle();
        if (mediaDescriptionCompat.getExtras() != null) {
            bundle.putAll(mediaDescriptionCompat.getExtras());
        }
        bundle.putAll(mapToBundle(map));
        return new MediaDescriptionCompat.Builder().setTitle(mediaDescriptionCompat.getTitle()).setSubtitle(mediaDescriptionCompat.getSubtitle()).setDescription(mediaDescriptionCompat.getDescription()).setIconBitmap(mediaDescriptionCompat.getIconBitmap()).setIconUri(mediaDescriptionCompat.getIconUri()).setMediaId(mediaDescriptionCompat.getMediaId()).setMediaUri(mediaDescriptionCompat.getMediaUri()).setExtras(bundle).build();
    }

    public static AudioHandlerInterface audioHandlerInterface() throws Exception {
        AudioHandlerInterface audioHandlerInterface2 = audioHandlerInterface;
        if (audioHandlerInterface2 != null) {
            return audioHandlerInterface2;
        }
        throw new Exception("Background audio task not running");
    }

    public static Map<String, Object> bundleToMap(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Serializable serializable = bundle.getSerializable(str);
            if (serializable != null) {
                map.put(str, serializable);
            }
        }
        return map;
    }

    private void connect() {
        if (mediaBrowser == null) {
            MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(this.applicationContext, new ComponentName(this.applicationContext, (Class<?>) AudioService.class), this.connectionCallback, null);
            mediaBrowser = mediaBrowserCompat;
            mediaBrowserCompat.connect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaMetadataCompat createMediaMetadata(Map<?, ?> map) {
        return AudioService.instance.createMediaMetadata((String) map.get(TtmlNode.ATTR_ID), (String) map.get(LinkHeader.Parameters.Title), (String) map.get("album"), (String) map.get("artist"), (String) map.get("genre"), getLong(map.get("duration")), (String) map.get("artUri"), (Boolean) map.get("playable"), (String) map.get("displayTitle"), (String) map.get("displaySubtitle"), (String) map.get("displayDescription"), raw2rating((Map) map.get("rating")), (Map) map.get("extras"));
    }

    private void disconnect() {
        ClientInterface clientInterface = mainClientInterface;
        Activity activity = clientInterface != null ? clientInterface.activity : null;
        if (activity != null) {
            activity.setIntent(new Intent("android.intent.action.MAIN"));
        }
        MediaControllerCompat mediaControllerCompat = mediaController;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(controllerCallback);
            mediaController = null;
        }
        MediaBrowserCompat mediaBrowserCompat = mediaBrowser;
        if (mediaBrowserCompat != null) {
            mediaBrowserCompat.disconnect();
            mediaBrowser = null;
        }
    }

    public static synchronized void disposeFlutterEngine() {
        Iterator<ClientInterface> it = clientInterfaces.iterator();
        while (it.hasNext()) {
            if (it.next().activity != null) {
                return;
            }
        }
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(flutterEngineId);
        if (flutterEngine != null) {
            flutterEngine.destroy();
            FlutterEngineCache.getInstance().remove(flutterEngineId);
        }
    }

    public static synchronized FlutterEngine getFlutterEngine(Context context) {
        FlutterEngine flutterEngine;
        String initialRoute;
        Uri data;
        Uri data2;
        try {
            flutterEngine = FlutterEngineCache.getInstance().get(flutterEngineId);
            if (flutterEngine == null) {
                flutterEngine = new FlutterEngine(context.getApplicationContext());
                if (context instanceof FlutterActivity) {
                    FlutterActivity flutterActivity = (FlutterActivity) context;
                    initialRoute = flutterActivity.getInitialRoute();
                    if (initialRoute == null && flutterActivity.shouldHandleDeeplinking() && (data2 = flutterActivity.getIntent().getData()) != null) {
                        initialRoute = data2.getPath();
                        if (data2.getQuery() != null && !data2.getQuery().isEmpty()) {
                            initialRoute = initialRoute + "?" + data2.getQuery();
                        }
                    }
                } else if (context instanceof AudioServiceFragmentActivity) {
                    AudioServiceFragmentActivity audioServiceFragmentActivity = (AudioServiceFragmentActivity) context;
                    initialRoute = audioServiceFragmentActivity.getInitialRoute();
                    if (initialRoute == null && audioServiceFragmentActivity.shouldHandleDeeplinking() && (data = audioServiceFragmentActivity.getIntent().getData()) != null) {
                        initialRoute = data.getPath();
                        if (data.getQuery() != null && !data.getQuery().isEmpty()) {
                            initialRoute = initialRoute + "?" + data.getQuery();
                        }
                    }
                } else {
                    initialRoute = null;
                }
                if (initialRoute == null) {
                    initialRoute = "/";
                }
                flutterEngine.getNavigationChannel().setInitialRoute(initialRoute);
                flutterEngine.getDartExecutor().executeDartEntrypoint(DartExecutor.DartEntrypoint.createDefault());
                FlutterEngineCache.getInstance().put(flutterEngineId, flutterEngine);
            }
        } catch (Throwable th) {
            throw th;
        }
        return flutterEngine;
    }

    public static String getFlutterEngineId() {
        return flutterEngineId;
    }

    public static Integer getInt(Object obj) {
        return (obj == null || (obj instanceof Integer)) ? (Integer) obj : Integer.valueOf((int) ((Long) obj).longValue());
    }

    public static Long getLong(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$registerOnNewIntentListener$0(Intent intent) {
        this.clientInterface.activity.setIntent(intent);
        sendNotificationClicked();
        return true;
    }

    public static Map<String, Object> mapOf(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    public static Bundle mapToBundle(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        Iterator<?> it = map.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof String) {
                bundle.putString(str, (String) obj);
            }
        }
        return bundle;
    }

    private static List<Map<?, ?>> mediaItems2raw(List<MediaBrowserCompat.MediaItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<MediaBrowserCompat.MediaItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mediaMetadata2raw(AudioService.getMediaMetadata(it.next().getDescription().getMediaId())));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<?, ?> mediaMetadata2raw(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat == null) {
            return null;
        }
        MediaDescriptionCompat description = mediaMetadataCompat.getDescription();
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, description.getMediaId());
        map.put(LinkHeader.Parameters.Title, metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_TITLE));
        map.put("album", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_ALBUM));
        if (description.getIconUri() != null) {
            map.put("artUri", description.getIconUri().toString());
        }
        map.put("artist", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_ARTIST));
        map.put("genre", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_GENRE));
        if (mediaMetadataCompat.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
            map.put("duration", Long.valueOf(mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION)));
        }
        map.put("playable", Boolean.valueOf(mediaMetadataCompat.getLong("playable_long") != 0));
        map.put("displayTitle", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE));
        map.put("displaySubtitle", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE));
        map.put("displayDescription", metadataToString(mediaMetadataCompat, MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION));
        if (mediaMetadataCompat.containsKey(MediaMetadataCompat.METADATA_KEY_RATING)) {
            map.put("rating", rating2raw(mediaMetadataCompat.getRating(MediaMetadataCompat.METADATA_KEY_RATING)));
        }
        Map<String, Object> mapBundleToMap = bundleToMap(mediaMetadataCompat.getBundle());
        if (mapBundleToMap.size() > 0) {
            map.put("extras", mapBundleToMap);
        }
        return map;
    }

    private static String metadataToString(MediaMetadataCompat mediaMetadataCompat, String str) {
        CharSequence text = mediaMetadataCompat.getText(str);
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    private static List<Map<?, ?>> queue2raw(List<MediaSessionCompat.QueueItem> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MediaSessionCompat.QueueItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mediaMetadata2raw(AudioService.getMediaMetadata(it.next().getDescription().getMediaId())));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, Object> rating2raw(RatingCompat ratingCompat) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("type", Integer.valueOf(ratingCompat.getRatingStyle()));
        if (!ratingCompat.isRated()) {
            map.put("value", null);
            return map;
        }
        switch (ratingCompat.getRatingStyle()) {
            case 0:
                map.put("value", null);
                break;
            case 1:
                map.put("value", Boolean.valueOf(ratingCompat.hasHeart()));
                break;
            case 2:
                map.put("value", Boolean.valueOf(ratingCompat.isThumbUp()));
                break;
            case 3:
            case 4:
            case 5:
                map.put("value", Float.valueOf(ratingCompat.getStarRating()));
                break;
            case 6:
                map.put("value", Float.valueOf(ratingCompat.getPercentRating()));
                break;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<MediaSessionCompat.QueueItem> raw2queue(List<Map<?, ?>> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Map<?, ?> map : list) {
            arrayList.add(new MediaSessionCompat.QueueItem(addExtrasToMediaDescription(createMediaMetadata(map).getDescription(), (Map) map.get("extras")), i));
            i++;
        }
        return arrayList;
    }

    private static RatingCompat raw2rating(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        Integer num = (Integer) map.get("type");
        Object obj = map.get("value");
        if (obj == null) {
            return RatingCompat.newUnratedRating(num.intValue());
        }
        switch (num.intValue()) {
            case 1:
                return RatingCompat.newHeartRating(((Boolean) obj).booleanValue());
            case 2:
                return RatingCompat.newThumbRating(((Boolean) obj).booleanValue());
            case 3:
            case 4:
            case 5:
                return RatingCompat.newStarRating(num.intValue(), ((Integer) obj).intValue());
            case 6:
                return RatingCompat.newPercentageRating(((Double) obj).floatValue());
            default:
                return RatingCompat.newUnratedRating(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaBrowserCompat.MediaItem rawToMediaItem(Map<?, ?> map) {
        return new MediaBrowserCompat.MediaItem(addExtrasToMediaDescription(createMediaMetadata(map).getDescription(), (Map) map.get("extras")), ((Boolean) map.get("playable")).booleanValue() ? 2 : 1);
    }

    private void registerOnNewIntentListener() {
        ActivityPluginBinding activityPluginBinding = this.activityPluginBinding;
        PluginRegistry.NewIntentListener newIntentListener = new PluginRegistry.NewIntentListener() { // from class: ng
            @Override // io.flutter.plugin.common.PluginRegistry.NewIntentListener
            public final boolean onNewIntent(Intent intent) {
                return this.f11137a.lambda$registerOnNewIntentListener$0(intent);
            }
        };
        this.newIntentListener = newIntentListener;
        activityPluginBinding.addOnNewIntentListener(newIntentListener);
    }

    private void sendNotificationClicked() {
        Activity activity = this.clientInterface.activity;
        if (audioHandlerInterface == null || activity.getIntent().getAction() == null) {
            return;
        }
        audioHandlerInterface.invokeMethod("onNotificationClicked", mapOf("clicked", Boolean.valueOf(activity.getIntent().getAction().equals(AudioService.NOTIFICATION_CLICK_ACTION))));
    }

    public static void setFlutterEngineId(String str) {
        flutterEngineId = str;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activityPluginBinding = activityPluginBinding;
        this.clientInterface.setActivity(activityPluginBinding.getActivity());
        this.clientInterface.setContext(activityPluginBinding.getActivity());
        this.clientInterface.setWrongEngineDetected(this.flutterPluginBinding.getBinaryMessenger() != getFlutterEngine(activityPluginBinding.getActivity()).getDartExecutor());
        mainClientInterface = this.clientInterface;
        registerOnNewIntentListener();
        if (mediaController != null) {
            MediaControllerCompat.setMediaController(mainClientInterface.activity, mediaController);
        }
        if (mediaBrowser == null) {
            connect();
        }
        Activity activity = mainClientInterface.activity;
        if (this.clientInterface.wasLaunchedFromRecents()) {
            activity.setIntent(new Intent("android.intent.action.MAIN"));
        }
        sendNotificationClicked();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.flutterPluginBinding = flutterPluginBinding;
        ClientInterface clientInterface = new ClientInterface(flutterPluginBinding.getBinaryMessenger());
        this.clientInterface = clientInterface;
        clientInterface.setContext(this.flutterPluginBinding.getApplicationContext());
        clientInterfaces.add(this.clientInterface);
        if (this.applicationContext == null) {
            this.applicationContext = this.flutterPluginBinding.getApplicationContext();
        }
        if (audioHandlerInterface == null) {
            AudioHandlerInterface audioHandlerInterface2 = new AudioHandlerInterface(this.flutterPluginBinding.getBinaryMessenger());
            audioHandlerInterface = audioHandlerInterface2;
            AudioService.init(audioHandlerInterface2);
        }
        if (mediaBrowser == null) {
            connect();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activityPluginBinding.removeOnNewIntentListener(this.newIntentListener);
        this.activityPluginBinding = null;
        this.newIntentListener = null;
        this.clientInterface.setActivity(null);
        this.clientInterface.setContext(this.flutterPluginBinding.getApplicationContext());
        if (clientInterfaces.size() == 1) {
            disconnect();
        }
        if (this.clientInterface == mainClientInterface) {
            mainClientInterface = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.activityPluginBinding.removeOnNewIntentListener(this.newIntentListener);
        this.activityPluginBinding = null;
        this.clientInterface.setActivity(null);
        this.clientInterface.setContext(this.flutterPluginBinding.getApplicationContext());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Set<ClientInterface> set = clientInterfaces;
        if (set.size() == 1) {
            disconnect();
        }
        set.remove(this.clientInterface);
        this.clientInterface.setContext(null);
        this.clientInterface = null;
        this.applicationContext = null;
        AudioHandlerInterface audioHandlerInterface2 = audioHandlerInterface;
        if (audioHandlerInterface2 != null && audioHandlerInterface2.messenger == this.flutterPluginBinding.getBinaryMessenger()) {
            System.out.println("### destroying audio handler interface");
            audioHandlerInterface.destroy();
            audioHandlerInterface = null;
        }
        this.flutterPluginBinding = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.activityPluginBinding = activityPluginBinding;
        this.clientInterface.setActivity(activityPluginBinding.getActivity());
        this.clientInterface.setContext(activityPluginBinding.getActivity());
        registerOnNewIntentListener();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class AudioHandlerInterface implements MethodChannel.MethodCallHandler, AudioService.ServiceListener {
        private static final int SILENCE_SAMPLE_RATE = 44100;
        public MethodChannel channel;
        public BinaryMessenger messenger;
        private AudioTrack silenceAudioTrack;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private List<MethodInvocation> methodInvocationQueue = new LinkedList();

        public AudioHandlerInterface(BinaryMessenger binaryMessenger) {
            this.messenger = binaryMessenger;
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, AudioServicePlugin.CHANNEL_HANDLER);
            this.channel = methodChannel;
            methodChannel.setMethodCallHandler(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void destroy() {
            AudioTrack audioTrack = this.silenceAudioTrack;
            if (audioTrack != null) {
                audioTrack.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onMethodCall$1(MethodChannel.Result result, Exception exc) {
            result.error("UNEXPECTED_ERROR", "Unexpected error", Log.getStackTraceString(exc));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMethodCall$2(Map map, MethodChannel.Result result) {
            try {
                AudioService.instance.setMetadata(AudioServicePlugin.createMediaMetadata((Map) map.get("mediaItem")));
                this.handler.post(new RunnableC1251b(1, result));
            } catch (Exception e) {
                this.handler.post(new RunnableC1252c(result, e, 1));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onMethodCall$4(MethodChannel.Result result, Exception exc) {
            result.error("UNEXPECTED_ERROR", "Unexpected error", Log.getStackTraceString(exc));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMethodCall$5(Map map, MethodChannel.Result result) {
            try {
                AudioService.instance.setQueue(AudioServicePlugin.raw2queue((List) map.get("queue")));
                this.handler.post(new RunnableC1251b(0, result));
            } catch (Exception e) {
                this.handler.post(new RunnableC1252c(result, e, 0));
            }
        }

        public void invokeMethod(String str, Object obj, MethodChannel.Result result) {
            if (AudioServicePlugin.flutterReady) {
                this.channel.invokeMethod(str, obj, result);
            } else {
                this.methodInvocationQueue.add(new MethodInvocation(str, obj, result));
            }
        }

        public void invokePendingMethods() {
            for (MethodInvocation methodInvocation : this.methodInvocationQueue) {
                this.channel.invokeMethod(methodInvocation.method, methodInvocation.arg, methodInvocation.result);
            }
            this.methodInvocationQueue.clear();
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onAddQueueItem(MediaMetadataCompat mediaMetadataCompat) {
            invokeMethod("addQueueItem", AudioServicePlugin.mapOf("mediaItem", AudioServicePlugin.mediaMetadata2raw(mediaMetadataCompat)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onAddQueueItemAt(MediaMetadataCompat mediaMetadataCompat, int i) {
            invokeMethod("insertQueueItem", AudioServicePlugin.mapOf("mediaItem", AudioServicePlugin.mediaMetadata2raw(mediaMetadataCompat), "index", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onAdjustVolume(int i) {
            invokeMethod("androidAdjustRemoteVolume", AudioServicePlugin.mapOf("direction", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onClick(MediaButton mediaButton) {
            invokeMethod("click", AudioServicePlugin.mapOf("button", Integer.valueOf(mediaButton.ordinal())));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onClose() {
            invokeMethod("onNotificationDeleted", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onCustomAction(String str, Bundle bundle) {
            invokeMethod("customAction", AudioServicePlugin.mapOf("name", str, "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onDestroy() {
            AudioServicePlugin.disposeFlutterEngine();
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onFastForward() {
            invokeMethod("fastForward", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onLoadChildren(String str, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle) {
            if (AudioServicePlugin.audioHandlerInterface != null) {
                HashMap map = new HashMap();
                map.put("parentMediaId", str);
                map.put("options", AudioServicePlugin.bundleToMap(bundle));
                AudioServicePlugin.audioHandlerInterface.invokeMethod("getChildren", map, new MethodChannel.Result() { // from class: com.ryanheise.audioservice.AudioServicePlugin.AudioHandlerInterface.1
                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void error(String str2, String str3, Object obj) {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void success(Object obj) {
                        List list = (List) ((Map) obj).get("children");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(AudioServicePlugin.rawToMediaItem((Map) it.next()));
                        }
                        result.sendResult(arrayList);
                    }
                });
            }
            result.detach();
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onLoadItem(String str, final MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result) {
            if (AudioServicePlugin.audioHandlerInterface != null) {
                HashMap map = new HashMap();
                map.put("mediaId", str);
                AudioServicePlugin.audioHandlerInterface.invokeMethod("getMediaItem", map, new MethodChannel.Result() { // from class: com.ryanheise.audioservice.AudioServicePlugin.AudioHandlerInterface.2
                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void error(String str2, String str3, Object obj) {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void success(Object obj) {
                        Map map2 = (Map) ((Map) obj).get("mediaItem");
                        if (map2 == null) {
                            result.sendResult(null);
                        } else {
                            result.sendResult(AudioServicePlugin.rawToMediaItem(map2));
                        }
                    }
                });
            }
            result.detach();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
            int[] iArr;
            try {
                final Map map = (Map) methodCall.arguments;
                String str = methodCall.method;
                final int i = 1;
                switch (str.hashCode()) {
                    case -615448875:
                        if (str.equals("setMediaItem")) {
                            final int i2 = 0;
                            Executors.newSingleThreadExecutor().execute(new Runnable(this) { // from class: com.ryanheise.audioservice.a

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ AudioServicePlugin.AudioHandlerInterface f3151b;

                                {
                                    this.f3151b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i3 = i2;
                                    MethodChannel.Result result2 = result;
                                    Map map2 = map;
                                    AudioServicePlugin.AudioHandlerInterface audioHandlerInterface = this.f3151b;
                                    switch (i3) {
                                        case 0:
                                            audioHandlerInterface.lambda$onMethodCall$2(map2, result2);
                                            break;
                                        default:
                                            audioHandlerInterface.lambda$onMethodCall$5(map2, result2);
                                            break;
                                    }
                                }
                            });
                        }
                        break;
                    case -3300612:
                        if (str.equals("androidForceEnableMediaButtons")) {
                            if (this.silenceAudioTrack == null) {
                                AudioTrack audioTrack = new AudioTrack(3, SILENCE_SAMPLE_RATE, 2, 3, 2048, 0);
                                this.silenceAudioTrack = audioTrack;
                                audioTrack.write(new byte[2048], 0, 2048);
                            }
                            this.silenceAudioTrack.reloadStaticData();
                            this.silenceAudioTrack.play();
                            result.success(null);
                        }
                        break;
                    case 534585782:
                        if (str.equals("setAndroidPlaybackInfo")) {
                            Map map2 = (Map) map.get("playbackInfo");
                            AudioService.instance.setPlaybackInfo(((Integer) map2.get("playbackType")).intValue(), (Integer) map2.get("volumeControlType"), (Integer) map2.get("maxVolume"), (Integer) map2.get("volume"));
                            result.success(null);
                        }
                        break;
                    case 699379795:
                        if (str.equals("stopService")) {
                            AudioService audioService = AudioService.instance;
                            if (audioService != null) {
                                audioService.stop();
                            }
                            result.success(null);
                        }
                        break;
                    case 1402657231:
                        if (str.equals("setQueue")) {
                            Executors.newSingleThreadExecutor().execute(new Runnable(this) { // from class: com.ryanheise.audioservice.a

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ AudioServicePlugin.AudioHandlerInterface f3151b;

                                {
                                    this.f3151b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i3 = i;
                                    MethodChannel.Result result2 = result;
                                    Map map3 = map;
                                    AudioServicePlugin.AudioHandlerInterface audioHandlerInterface = this.f3151b;
                                    switch (i3) {
                                        case 0:
                                            audioHandlerInterface.lambda$onMethodCall$2(map3, result2);
                                            break;
                                        default:
                                            audioHandlerInterface.lambda$onMethodCall$5(map3, result2);
                                            break;
                                    }
                                }
                            });
                        }
                        break;
                    case 1404470607:
                        if (str.equals("setState")) {
                            Map map3 = (Map) map.get("state");
                            AudioProcessingState audioProcessingState = AudioProcessingState.values()[((Integer) map3.get("processingState")).intValue()];
                            boolean zBooleanValue = ((Boolean) map3.get("playing")).booleanValue();
                            List<Map> list = (List) map3.get("controls");
                            List list2 = (List) map3.get("androidCompactActionIndices");
                            List list3 = (List) map3.get("systemActions");
                            long jLongValue = AudioServicePlugin.getLong(map3.get("updatePosition")).longValue();
                            long jLongValue2 = AudioServicePlugin.getLong(map3.get("bufferedPosition")).longValue();
                            float fDoubleValue = (float) ((Double) map3.get("speed")).doubleValue();
                            long jCurrentTimeMillis = map3.get("updateTime") == null ? System.currentTimeMillis() : AudioServicePlugin.getLong(map3.get("updateTime")).longValue();
                            Integer num = (Integer) map3.get("errorCode");
                            String str2 = (String) map3.get("errorMessage");
                            int iIntValue = ((Integer) map3.get("repeatMode")).intValue();
                            int iIntValue2 = ((Integer) map3.get("shuffleMode")).intValue();
                            Long l = AudioServicePlugin.getLong(map3.get("queueIndex"));
                            boolean zBooleanValue2 = ((Boolean) map3.get("captioningEnabled")).booleanValue();
                            long j = jCurrentTimeMillis - AudioServicePlugin.bootTime;
                            ArrayList arrayList = new ArrayList();
                            long jIntValue = 0;
                            for (Map map4 : list) {
                                String str3 = (String) map4.get("androidIcon");
                                String str4 = (String) map4.get("label");
                                int i3 = i;
                                long jIntValue2 = i << ((Integer) map4.get("action")).intValue();
                                jIntValue |= jIntValue2;
                                Map map5 = (Map) map4.get("customAction");
                                arrayList.add(new MediaControl(str3, str4, jIntValue2, map5 != null ? new CustomMediaAction((String) map5.get("name"), (Map) map5.get("extras")) : null));
                                i = i3;
                            }
                            int i4 = i;
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                jIntValue |= (long) (i4 << ((Integer) it.next()).intValue());
                            }
                            if (list2 != null) {
                                int iMin = Math.min(3, list2.size());
                                int[] iArr2 = new int[iMin];
                                for (int i5 = 0; i5 < iMin; i5++) {
                                    iArr2[i5] = ((Integer) list2.get(i5)).intValue();
                                }
                                iArr = iArr2;
                            } else {
                                iArr = null;
                            }
                            AudioService.instance.setState(arrayList, jIntValue, iArr, audioProcessingState, zBooleanValue, jLongValue, jLongValue2, fDoubleValue, j, num, str2, iIntValue, iIntValue2, zBooleanValue2, l);
                            result.success(null);
                        }
                        break;
                    case 1742026028:
                        if (str.equals("notifyChildrenChanged")) {
                            AudioService.instance.notifyChildrenChanged((String) map.get("parentMediaId"), AudioServicePlugin.mapToBundle((Map) map.get("options")));
                            result.success(null);
                        }
                        break;
                    default:
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
                result.error(e.getMessage(), null, null);
            }
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPause() {
            invokeMethod("pause", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPlay() {
            invokeMethod("play", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPlayFromMediaId(String str, Bundle bundle) {
            invokeMethod("playFromMediaId", AudioServicePlugin.mapOf("mediaId", str, "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPlayFromSearch(String str, Bundle bundle) {
            invokeMethod("playFromSearch", AudioServicePlugin.mapOf("query", str, "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPlayFromUri(Uri uri, Bundle bundle) {
            invokeMethod("playFromUri", AudioServicePlugin.mapOf("uri", uri.toString(), "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPlayMediaItem(MediaMetadataCompat mediaMetadataCompat) {
            invokeMethod("playMediaItem", AudioServicePlugin.mapOf("mediaItem", AudioServicePlugin.mediaMetadata2raw(mediaMetadataCompat)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPrepare() {
            invokeMethod("prepare", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPrepareFromMediaId(String str, Bundle bundle) {
            invokeMethod("prepareFromMediaId", AudioServicePlugin.mapOf("mediaId", str, "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPrepareFromSearch(String str, Bundle bundle) {
            invokeMethod("prepareFromSearch", AudioServicePlugin.mapOf("query", str, "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onPrepareFromUri(Uri uri, Bundle bundle) {
            invokeMethod("prepareFromUri", AudioServicePlugin.mapOf("uri", uri.toString(), "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onRemoveQueueItem(MediaMetadataCompat mediaMetadataCompat) {
            invokeMethod("removeQueueItem", AudioServicePlugin.mapOf("mediaItem", AudioServicePlugin.mediaMetadata2raw(mediaMetadataCompat)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onRemoveQueueItemAt(int i) {
            invokeMethod("removeQueueItemAt", AudioServicePlugin.mapOf("index", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onRewind() {
            invokeMethod("rewind", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSearch(String str, Bundle bundle, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
            if (AudioServicePlugin.audioHandlerInterface != null) {
                HashMap map = new HashMap();
                map.put("query", str);
                map.put("extras", AudioServicePlugin.bundleToMap(bundle));
                AudioServicePlugin.audioHandlerInterface.invokeMethod("search", map, new MethodChannel.Result() { // from class: com.ryanheise.audioservice.AudioServicePlugin.AudioHandlerInterface.3
                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void error(String str2, String str3, Object obj) {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                        result.sendError(new Bundle());
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void success(Object obj) {
                        List list = (List) ((Map) obj).get("mediaItems");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(AudioServicePlugin.rawToMediaItem((Map) it.next()));
                        }
                        result.sendResult(arrayList);
                    }
                });
            }
            result.detach();
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSeekTo(long j) {
            invokeMethod("seek", AudioServicePlugin.mapOf("position", Long.valueOf(j * 1000)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetCaptioningEnabled(boolean z) {
            invokeMethod("setCaptioningEnabled", AudioServicePlugin.mapOf("enabled", Boolean.valueOf(z)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetPlaybackSpeed(float f) {
            invokeMethod("setSpeed", AudioServicePlugin.mapOf("speed", Float.valueOf(f)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetRating(RatingCompat ratingCompat, Bundle bundle) {
            invokeMethod("setRating", AudioServicePlugin.mapOf("rating", AudioServicePlugin.rating2raw(ratingCompat), "extras", AudioServicePlugin.bundleToMap(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetRepeatMode(int i) {
            invokeMethod("setRepeatMode", AudioServicePlugin.mapOf("repeatMode", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetShuffleMode(int i) {
            invokeMethod("setShuffleMode", AudioServicePlugin.mapOf("shuffleMode", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetVolumeTo(int i) {
            invokeMethod("androidSetRemoteVolume", AudioServicePlugin.mapOf("volumeIndex", Integer.valueOf(i)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSkipToNext() {
            invokeMethod("skipToNext", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSkipToPrevious() {
            invokeMethod("skipToPrevious", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSkipToQueueItem(long j) {
            invokeMethod("skipToQueueItem", AudioServicePlugin.mapOf("index", Long.valueOf(j)));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onStop() {
            invokeMethod("stop", AudioServicePlugin.mapOf(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onTaskRemoved() {
            invokeMethod("onTaskRemoved", AudioServicePlugin.mapOf(new Object[0]));
        }

        public void switchToMessenger(BinaryMessenger binaryMessenger) {
            this.channel.setMethodCallHandler(null);
            this.messenger = binaryMessenger;
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, AudioServicePlugin.CHANNEL_HANDLER);
            this.channel = methodChannel;
            methodChannel.setMethodCallHandler(this);
        }

        public void invokeMethod(String str, Object obj) {
            invokeMethod(str, obj, null);
        }

        @Override // com.ryanheise.audioservice.AudioService.ServiceListener
        public void onSetRating(RatingCompat ratingCompat) {
            invokeMethod("setRating", AudioServicePlugin.mapOf("rating", AudioServicePlugin.rating2raw(ratingCompat), "extras", null));
        }
    }
}
