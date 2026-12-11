package com.ryanheise.audio_session;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioFocusRequestCompat;
import androidx.media.AudioManagerCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.gu0;
import p000.n32;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AndroidAudioManager implements MethodChannel.MethodCallHandler {
    private static Singleton singleton;
    MethodChannel channel;
    BinaryMessenger messenger;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Singleton {
        private Context applicationContext;
        private Object audioDeviceCallback;
        private AudioFocusRequestCompat audioFocusRequest;
        private AudioManager audioManager;
        private BroadcastReceiver noisyReceiver;
        private BroadcastReceiver scoReceiver;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private List<AndroidAudioManager> instances = new ArrayList();
        private List<AudioDeviceInfo> devices = new ArrayList();

        public Singleton(Context context) {
            this.applicationContext = context;
            this.audioManager = (AudioManager) context.getSystemService("audio");
            initAudioDeviceCallback();
        }

        private AudioAttributesCompat decodeAudioAttributes(Map<?, ?> map) {
            AudioAttributesCompat.Builder builder = new AudioAttributesCompat.Builder();
            if (map.get("contentType") != null) {
                builder.setContentType(((Integer) map.get("contentType")).intValue());
            }
            if (map.get("flags") != null) {
                builder.setFlags(((Integer) map.get("flags")).intValue());
            }
            if (map.get("usage") != null) {
                builder.setUsage(((Integer) map.get("usage")).intValue());
            }
            return builder.build();
        }

        private void disposeAudioDeviceCallback() {
            this.audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) this.audioDeviceCallback);
        }

        private void initAudioDeviceCallback() {
            AudioDeviceCallback audioDeviceCallback = new AudioDeviceCallback() { // from class: com.ryanheise.audio_session.AndroidAudioManager.Singleton.1
                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Singleton.this.invokeMethod("onAudioDevicesAdded", AndroidAudioManager.encodeAudioDevices(audioDeviceInfoArr));
                }

                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                    Singleton.this.invokeMethod("onAudioDevicesRemoved", AndroidAudioManager.encodeAudioDevices(audioDeviceInfoArr));
                }
            };
            this.audioDeviceCallback = audioDeviceCallback;
            this.audioManager.registerAudioDeviceCallback(audioDeviceCallback, this.handler);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$requestAudioFocus$0(int i) {
            if (i == -1) {
                abandonAudioFocus();
            }
            invokeMethod("onAudioFocusChanged", Integer.valueOf(i));
        }

        private void registerNoisyReceiver() {
            if (this.noisyReceiver != null) {
                return;
            }
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.ryanheise.audio_session.AndroidAudioManager.Singleton.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                        Singleton.this.invokeMethod("onBecomingNoisy", new Object[0]);
                    }
                }
            };
            this.noisyReceiver = broadcastReceiver;
            ym4.m11668A(this.applicationContext, broadcastReceiver, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        }

        private void registerScoReceiver() {
            if (this.scoReceiver != null) {
                return;
            }
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.ryanheise.audio_session.AndroidAudioManager.Singleton.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Singleton.this.invokeMethod("onScoAudioStateUpdated", Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1)), Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -1)));
                }
            };
            this.scoReceiver = broadcastReceiver;
            ym4.m11668A(this.applicationContext, broadcastReceiver, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        }

        private void unregisterNoisyReceiver() {
            Context context;
            BroadcastReceiver broadcastReceiver = this.noisyReceiver;
            if (broadcastReceiver == null || (context = this.applicationContext) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
            this.noisyReceiver = null;
        }

        private void unregisterScoReceiver() {
            Context context;
            BroadcastReceiver broadcastReceiver = this.scoReceiver;
            if (broadcastReceiver == null || (context = this.applicationContext) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
            this.scoReceiver = null;
        }

        public boolean abandonAudioFocus() {
            if (this.applicationContext == null) {
                return false;
            }
            unregisterNoisyReceiver();
            unregisterScoReceiver();
            AudioFocusRequestCompat audioFocusRequestCompat = this.audioFocusRequest;
            if (audioFocusRequestCompat == null) {
                return true;
            }
            int iAbandonAudioFocusRequest = AudioManagerCompat.abandonAudioFocusRequest(this.audioManager, audioFocusRequestCompat);
            this.audioFocusRequest = null;
            return iAbandonAudioFocusRequest == 1;
        }

        public void add(AndroidAudioManager androidAudioManager) {
            this.instances.add(androidAudioManager);
        }

        public Object adjustStreamVolume(int i, int i2, int i3) {
            this.audioManager.adjustStreamVolume(i, i2, i3);
            return null;
        }

        public Object adjustSuggestedStreamVolume(int i, int i2, int i3) {
            this.audioManager.adjustSuggestedStreamVolume(i, i2, i3);
            return null;
        }

        public Object adjustVolume(int i, int i2) {
            this.audioManager.adjustVolume(i, i2);
            return null;
        }

        public Object clearCommunicationDevice() {
            AndroidAudioManager.requireApi(31);
            this.audioManager.clearCommunicationDevice();
            return null;
        }

        public Object dispatchMediaKeyEvent(Map<?, ?> map) {
            this.audioManager.dispatchMediaKeyEvent(new KeyEvent(AndroidAudioManager.getLong(map.get("downTime")).longValue(), AndroidAudioManager.getLong(map.get("eventTime")).longValue(), ((Integer) map.get("action")).intValue(), ((Integer) map.get("keyCode")).intValue(), ((Integer) map.get("repeatCount")).intValue(), ((Integer) map.get("metaState")).intValue(), ((Integer) map.get("deviceId")).intValue(), ((Integer) map.get("scanCode")).intValue(), ((Integer) map.get("flags")).intValue(), ((Integer) map.get("source")).intValue()));
            return null;
        }

        public void dispose() {
            abandonAudioFocus();
            disposeAudioDeviceCallback();
            this.applicationContext = null;
            this.audioManager = null;
        }

        public Object generateAudioSessionId() {
            AndroidAudioManager.requireApi(21);
            return Integer.valueOf(this.audioManager.generateAudioSessionId());
        }

        public Object getAllowedCapturePolicy() {
            AndroidAudioManager.requireApi(29);
            return Integer.valueOf(this.audioManager.getAllowedCapturePolicy());
        }

        public List<Map<String, Object>> getAvailableCommunicationDevices() {
            AndroidAudioManager.requireApi(31);
            this.devices = this.audioManager.getAvailableCommunicationDevices();
            ArrayList arrayList = new ArrayList();
            Iterator<AudioDeviceInfo> it = this.devices.iterator();
            while (it.hasNext()) {
                arrayList.add(AndroidAudioManager.encodeAudioDevice(it.next()));
            }
            return arrayList;
        }

        public Map<String, Object> getCommunicationDevice() {
            AndroidAudioManager.requireApi(31);
            return AndroidAudioManager.encodeAudioDevice(this.audioManager.getCommunicationDevice());
        }

        public Object getDevices(int i) {
            AndroidAudioManager.requireApi(23);
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : this.audioManager.getDevices(i)) {
                arrayList.add(AndroidAudioManager.mapOf(TtmlNode.ATTR_ID, Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : null, "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", AndroidAudioManager.intArrayToList(audioDeviceInfo.getSampleRates()), "channelMasks", AndroidAudioManager.intArrayToList(audioDeviceInfo.getChannelMasks()), "channelIndexMasks", AndroidAudioManager.intArrayToList(audioDeviceInfo.getChannelIndexMasks()), "channelCounts", AndroidAudioManager.intArrayToList(audioDeviceInfo.getChannelCounts()), "encodings", AndroidAudioManager.intArrayToList(audioDeviceInfo.getEncodings()), "type", Integer.valueOf(audioDeviceInfo.getType())));
            }
            return arrayList;
        }

        public Object getMicrophones() throws IOException {
            AndroidAudioManager.requireApi(28);
            ArrayList arrayList = new ArrayList();
            for (MicrophoneInfo microphoneInfo : this.audioManager.getMicrophones()) {
                ArrayList arrayList2 = new ArrayList();
                for (Pair<Float, Float> pair : microphoneInfo.getFrequencyResponse()) {
                    arrayList2.add(new ArrayList(Arrays.asList(Double.valueOf(((Float) pair.first).floatValue()), Double.valueOf(((Float) pair.second).floatValue()))));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Pair<Integer, Integer> pair2 : microphoneInfo.getChannelMapping()) {
                    arrayList3.add(new ArrayList(Arrays.asList((Integer) pair2.first, (Integer) pair2.second)));
                }
                arrayList.add(AndroidAudioManager.mapOf("description", microphoneInfo.getDescription(), TtmlNode.ATTR_ID, Integer.valueOf(microphoneInfo.getId()), "type", Integer.valueOf(microphoneInfo.getType()), "address", microphoneInfo.getAddress(), "location", Integer.valueOf(microphoneInfo.getLocation()), "group", Integer.valueOf(microphoneInfo.getGroup()), "indexInTheGroup", Integer.valueOf(microphoneInfo.getIndexInTheGroup()), "position", AndroidAudioManager.coordinate3fToList(microphoneInfo.getPosition()), "orientation", AndroidAudioManager.coordinate3fToList(microphoneInfo.getOrientation()), "frequencyResponse", arrayList2, "channelMapping", arrayList3, "sensitivity", Float.valueOf(microphoneInfo.getSensitivity()), "maxSpl", Float.valueOf(microphoneInfo.getMaxSpl()), "minSpl", Float.valueOf(microphoneInfo.getMinSpl()), "directionality", Integer.valueOf(microphoneInfo.getDirectionality())));
            }
            return arrayList;
        }

        public Object getMode() {
            return Integer.valueOf(this.audioManager.getMode());
        }

        public Object getParameters(String str) {
            return this.audioManager.getParameters(str);
        }

        public Object getProperty(String str) {
            return this.audioManager.getProperty(str);
        }

        public Object getRingerMode() {
            return Integer.valueOf(this.audioManager.getRingerMode());
        }

        public Object getStreamMaxVolume(int i) {
            return Integer.valueOf(this.audioManager.getStreamMaxVolume(i));
        }

        public Object getStreamMinVolume(int i) {
            AndroidAudioManager.requireApi(28);
            return Integer.valueOf(this.audioManager.getStreamMinVolume(i));
        }

        public Object getStreamVolume(int i) {
            return Integer.valueOf(this.audioManager.getStreamVolume(i));
        }

        public Object getStreamVolumeDb(int i, int i2, int i3) {
            AndroidAudioManager.requireApi(28);
            return Float.valueOf(this.audioManager.getStreamVolumeDb(i, i2, i3));
        }

        public void invokeMethod(String str, Object... objArr) {
            for (AndroidAudioManager androidAudioManager : this.instances) {
                androidAudioManager.channel.invokeMethod(str, new ArrayList(Arrays.asList(objArr)));
            }
        }

        public Object isBluetoothScoAvailableOffCall() {
            return Boolean.valueOf(this.audioManager.isBluetoothScoAvailableOffCall());
        }

        public Object isBluetoothScoOn() {
            return Boolean.valueOf(this.audioManager.isBluetoothScoOn());
        }

        public boolean isEmpty() {
            return this.instances.size() == 0;
        }

        public Object isHapticPlaybackSupported() {
            AndroidAudioManager.requireApi(29);
            return Boolean.valueOf(AudioManager.isHapticPlaybackSupported());
        }

        public Object isMicrophoneMute() {
            return Boolean.valueOf(this.audioManager.isMicrophoneMute());
        }

        public Object isMusicActive() {
            return Boolean.valueOf(this.audioManager.isMusicActive());
        }

        public Object isSpeakerphoneOn() {
            return Boolean.valueOf(this.audioManager.isSpeakerphoneOn());
        }

        public Object isStreamMute(int i) {
            AndroidAudioManager.requireApi(23);
            return Boolean.valueOf(this.audioManager.isStreamMute(i));
        }

        public Object isVolumeFixed() {
            AndroidAudioManager.requireApi(21);
            return Boolean.valueOf(this.audioManager.isVolumeFixed());
        }

        public Object loadSoundEffects() {
            this.audioManager.loadSoundEffects();
            return null;
        }

        public Object playSoundEffect(int i, Double d) {
            AudioManager audioManager = this.audioManager;
            if (d != null) {
                audioManager.playSoundEffect(i, (float) d.doubleValue());
                return null;
            }
            audioManager.playSoundEffect(i);
            return null;
        }

        public void remove(AndroidAudioManager androidAudioManager) {
            this.instances.remove(androidAudioManager);
        }

        public boolean requestAudioFocus(List<?> list) {
            if (this.audioFocusRequest != null) {
                return true;
            }
            Map map = (Map) list.get(0);
            AudioFocusRequestCompat.Builder builder = new AudioFocusRequestCompat.Builder(((Integer) map.get("gainType")).intValue());
            builder.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.ryanheise.audio_session.a
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    this.f3149a.lambda$requestAudioFocus$0(i);
                }
            });
            if (map.get("audioAttributes") != null) {
                builder.setAudioAttributes(decodeAudioAttributes((Map) map.get("audioAttributes")));
            }
            if (map.get("willPauseWhenDucked") != null) {
                builder.setWillPauseWhenDucked(((Boolean) map.get("willPauseWhenDucked")).booleanValue());
            }
            AudioFocusRequestCompat audioFocusRequestCompatBuild = builder.build();
            this.audioFocusRequest = audioFocusRequestCompatBuild;
            boolean z = AudioManagerCompat.requestAudioFocus(this.audioManager, audioFocusRequestCompatBuild) == 1;
            if (z) {
                registerNoisyReceiver();
                registerScoReceiver();
            }
            return z;
        }

        public Object setAllowedCapturePolicy(int i) {
            AndroidAudioManager.requireApi(29);
            this.audioManager.setAllowedCapturePolicy(i);
            return null;
        }

        public Object setBluetoothScoOn(boolean z) {
            this.audioManager.setBluetoothScoOn(z);
            return null;
        }

        public boolean setCommunicationDevice(Integer num) {
            AndroidAudioManager.requireApi(31);
            for (AudioDeviceInfo audioDeviceInfo : this.devices) {
                if (audioDeviceInfo.getId() == num.intValue()) {
                    return this.audioManager.setCommunicationDevice(audioDeviceInfo);
                }
            }
            return false;
        }

        public Object setMicrophoneMute(boolean z) {
            this.audioManager.setMicrophoneMute(z);
            return null;
        }

        public Object setMode(int i) {
            this.audioManager.setMode(i);
            return null;
        }

        public Object setParameters(String str) {
            this.audioManager.setParameters(str);
            return null;
        }

        public Object setRingerMode(int i) {
            this.audioManager.setRingerMode(i);
            return null;
        }

        public Object setSpeakerphoneOn(boolean z) {
            this.audioManager.setSpeakerphoneOn(z);
            return null;
        }

        public Object setStreamVolume(int i, int i2, int i3) {
            this.audioManager.setStreamVolume(i, i2, i3);
            return null;
        }

        public Object startBluetoothSco() {
            this.audioManager.startBluetoothSco();
            return null;
        }

        public Object stopBluetoothSco() {
            this.audioManager.stopBluetoothSco();
            return null;
        }

        public Object unloadSoundEffects() {
            this.audioManager.unloadSoundEffects();
            return null;
        }
    }

    public AndroidAudioManager(Context context, BinaryMessenger binaryMessenger) {
        if (singleton == null) {
            singleton = new Singleton(context);
        }
        this.messenger = binaryMessenger;
        this.channel = new MethodChannel(binaryMessenger, "com.ryanheise.android_audio_manager");
        singleton.add(this);
        this.channel.setMethodCallHandler(this);
    }

    public static ArrayList<Double> coordinate3fToList(MicrophoneInfo.Coordinate3F coordinate3F) {
        ArrayList<Double> arrayList = new ArrayList<>();
        arrayList.add(Double.valueOf(coordinate3F.x));
        arrayList.add(Double.valueOf(coordinate3F.y));
        arrayList.add(Double.valueOf(coordinate3F.z));
        return arrayList;
    }

    public static ArrayList<Double> doubleArrayToList(double[] dArr) {
        ArrayList<Double> arrayList = new ArrayList<>();
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static Map<String, Object> encodeAudioDevice(AudioDeviceInfo audioDeviceInfo) {
        return mapOf(TtmlNode.ATTR_ID, Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : null, "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", audioDeviceInfo.getSampleRates(), "channelMasks", audioDeviceInfo.getChannelMasks(), "channelIndexMasks", audioDeviceInfo.getChannelIndexMasks(), "channelCounts", audioDeviceInfo.getChannelCounts(), "encodings", audioDeviceInfo.getEncodings(), "type", Integer.valueOf(audioDeviceInfo.getType()));
    }

    public static List<?> encodeAudioDevices(AudioDeviceInfo[] audioDeviceInfoArr) {
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            arrayList.add(encodeAudioDevice(audioDeviceInfo));
        }
        return arrayList;
    }

    public static Long getLong(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    public static ArrayList<Integer> intArrayToList(int[] iArr) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static Map<String, Object> mapOf(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    public static void requireApi(int i) {
        if (Build.VERSION.SDK_INT >= i) {
            return;
        }
        gu0.m4315f(n32.m7629e(i, "Requires API level "));
    }

    public void dispose() {
        this.channel.setMethodCallHandler(null);
        singleton.remove(this);
        if (singleton.isEmpty()) {
            singleton.dispose();
            singleton = null;
        }
        this.channel = null;
        this.messenger = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        try {
            List<?> list = (List) methodCall.arguments;
            String str = methodCall.method;
            switch (str.hashCode()) {
                case -1758921066:
                    if (str.equals("getCommunicationDevice")) {
                        result.success(singleton.getCommunicationDevice());
                        return;
                    }
                    break;
                case -1698305881:
                    if (str.equals("getDevices")) {
                        result.success(singleton.getDevices(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case -1679670739:
                    if (str.equals("isMicrophoneMute")) {
                        result.success(singleton.isMicrophoneMute());
                        return;
                    }
                    break;
                case -1582239800:
                    if (str.equals("getStreamMaxVolume")) {
                        result.success(singleton.getStreamMaxVolume(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case -1562927400:
                    if (str.equals("isSpeakerphoneOn")) {
                        result.success(singleton.isSpeakerphoneOn());
                        return;
                    }
                    break;
                case -1524320654:
                    if (str.equals("isHapticPlaybackSupported")) {
                        result.success(singleton.isHapticPlaybackSupported());
                        return;
                    }
                    break;
                case -1504647535:
                    if (str.equals("requestAudioFocus")) {
                        result.success(Boolean.valueOf(singleton.requestAudioFocus(list)));
                        return;
                    }
                    break;
                case -1413157019:
                    if (str.equals("setMicrophoneMute")) {
                        result.success(singleton.setMicrophoneMute(((Boolean) list.get(0)).booleanValue()));
                        return;
                    }
                    break;
                case -1296413680:
                    if (str.equals("setSpeakerphoneOn")) {
                        result.success(singleton.setSpeakerphoneOn(((Boolean) list.get(0)).booleanValue()));
                        return;
                    }
                    break;
                case -1285190630:
                    if (str.equals("isBluetoothScoOn")) {
                        result.success(singleton.isBluetoothScoOn());
                        return;
                    }
                    break;
                case -1197068311:
                    if (str.equals("adjustStreamVolume")) {
                        result.success(singleton.adjustStreamVolume(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                        return;
                    }
                    break;
                case -1091382445:
                    if (str.equals("getMicrophones")) {
                        result.success(singleton.getMicrophones());
                        return;
                    }
                    break;
                case -1079290158:
                    if (str.equals("setAllowedCapturePolicy")) {
                        result.success(singleton.setAllowedCapturePolicy(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case -1018676910:
                    if (str.equals("setBluetoothScoOn")) {
                        result.success(singleton.setBluetoothScoOn(((Boolean) list.get(0)).booleanValue()));
                        return;
                    }
                    break;
                case -809761226:
                    if (str.equals("getStreamMinVolume")) {
                        result.success(singleton.getStreamMinVolume(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case -763512583:
                    if (str.equals("loadSoundEffects")) {
                        result.success(singleton.loadSoundEffects());
                        return;
                    }
                    break;
                case -694417919:
                    if (str.equals("isMusicActive")) {
                        result.success(singleton.isMusicActive());
                        return;
                    }
                    break;
                case -580980717:
                    if (str.equals("startBluetoothSco")) {
                        result.success(singleton.startBluetoothSco());
                        return;
                    }
                    break;
                case -445792758:
                    if (str.equals("setCommunicationDevice")) {
                        result.success(Boolean.valueOf(singleton.setCommunicationDevice((Integer) list.get(0))));
                        return;
                    }
                    break;
                case -380792370:
                    if (str.equals("getStreamVolumeDb")) {
                        result.success(singleton.getStreamVolumeDb(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                        return;
                    }
                    break;
                case -75324903:
                    if (str.equals("getMode")) {
                        result.success(singleton.getMode());
                        return;
                    }
                    break;
                case 152385829:
                    if (str.equals("dispatchMediaKeyEvent")) {
                        result.success(singleton.dispatchMediaKeyEvent((Map) list.get(0)));
                        return;
                    }
                    break;
                case 160987616:
                    if (str.equals("getParameters")) {
                        result.success(singleton.getParameters((String) list.get(0)));
                        return;
                    }
                    break;
                case 186762163:
                    if (str.equals("stopBluetoothSco")) {
                        result.success(singleton.stopBluetoothSco());
                        return;
                    }
                    break;
                case 276698416:
                    if (str.equals("getStreamVolume")) {
                        result.success(singleton.getStreamVolume(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case 469094495:
                    if (str.equals("isBluetoothScoAvailableOffCall")) {
                        result.success(singleton.isBluetoothScoAvailableOffCall());
                        return;
                    }
                    break;
                case 623794710:
                    if (str.equals("getRingerMode")) {
                        result.success(singleton.getRingerMode());
                        return;
                    }
                    break;
                case 935118828:
                    if (str.equals("setParameters")) {
                        result.success(singleton.setParameters((String) list.get(0)));
                        return;
                    }
                    break;
                case 954131337:
                    if (str.equals("adjustVolume")) {
                        result.success(singleton.adjustVolume(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue()));
                        return;
                    }
                    break;
                case 976310915:
                    if (str.equals("isStreamMute")) {
                        result.success(singleton.isStreamMute(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case 1084758859:
                    if (str.equals("getProperty")) {
                        result.success(singleton.getProperty((String) list.get(0)));
                        return;
                    }
                    break;
                case 1163405254:
                    if (str.equals("getAllowedCapturePolicy")) {
                        result.success(singleton.getAllowedCapturePolicy());
                        return;
                    }
                    break;
                case 1187450940:
                    if (str.equals("setStreamVolume")) {
                        result.success(singleton.setStreamVolume(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                        return;
                    }
                    break;
                case 1241312831:
                    if (str.equals("clearCommunicationDevice")) {
                        result.success(singleton.clearCommunicationDevice());
                        return;
                    }
                    break;
                case 1258134830:
                    if (str.equals("adjustSuggestedStreamVolume")) {
                        result.success(singleton.adjustSuggestedStreamVolume(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                        return;
                    }
                    break;
                case 1357290231:
                    if (str.equals("abandonAudioFocus")) {
                        result.success(Boolean.valueOf(singleton.abandonAudioFocus()));
                        return;
                    }
                    break;
                case 1378317714:
                    if (str.equals("unloadSoundEffects")) {
                        result.success(singleton.unloadSoundEffects());
                        return;
                    }
                    break;
                case 1397925922:
                    if (str.equals("setRingerMode")) {
                        result.success(singleton.setRingerMode(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case 1504508844:
                    if (str.equals("playSoundEffect")) {
                        result.success(singleton.playSoundEffect(((Integer) list.get(0)).intValue(), (Double) list.get(1)));
                        return;
                    }
                    break;
                case 1570996442:
                    if (str.equals("getAvailableCommunicationDevices")) {
                        result.success(singleton.getAvailableCommunicationDevices());
                        return;
                    }
                    break;
                case 1984784677:
                    if (str.equals("setMode")) {
                        result.success(singleton.setMode(((Integer) list.get(0)).intValue()));
                        return;
                    }
                    break;
                case 1986792688:
                    if (str.equals("isVolumeFixed")) {
                        result.success(singleton.isVolumeFixed());
                        return;
                    }
                    break;
                case 2093966320:
                    if (str.equals("generateAudioSessionId")) {
                        result.success(singleton.generateAudioSessionId());
                        return;
                    }
                    break;
            }
            result.notImplemented();
        } catch (Exception e) {
            e.printStackTrace();
            result.error("Error: " + e, null, null);
        }
    }
}
