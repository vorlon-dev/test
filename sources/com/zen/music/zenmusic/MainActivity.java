package com.zen.music.zenmusic;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ryanheise.audioservice.AudioServiceActivity;
import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.dsp.core.BiquadFilter;
import com.zen.music.zenmusic.dsp.core.models.FilterType;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQBand;
import com.zen.music.zenmusic.dsp.core.parser.ParametricEQParser;
import com.zen.music.zenmusic.innertube.ZenInnertubeResolver;
import com.zen.music.zenmusic.liquid.ZenLiquidGlassEngine;
import com.zen.music.zenmusic.liquid.ZenLiquidGlassViewFactory;
import com.zen.music.zenmusic.lossless.NativeAudioEngine;
import com.zen.music.zenmusic.lossless.NativeAudioEngineKt;
import com.zen.music.zenmusic.lossless.SpatialAudioState;
import com.zen.music.zenmusic.lossless.VocalRemovalState;
import com.zen.music.zenmusic.material3.Material3Tokens;
import com.zen.music.zenmusic.p006ai.AiRemixAnalyzer;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import p000.C0522cg;
import p000.RunnableC0473bd;
import p000.RunnableC1395eo;
import p000.a82;
import p000.c93;
import p000.gf2;
import p000.h10;
import p000.hf2;
import p000.i10;
import p000.if2;
import p000.j10;
import p000.jd1;
import p000.jf2;
import p000.jh2;
import p000.jr0;
import p000.lf2;
import p000.mr0;
import p000.ne4;
import p000.nr0;
import p000.nz1;
import p000.o74;
import p000.oe4;
import p000.pe4;
import p000.qe4;
import p000.qg1;
import p000.si0;
import p000.tu0;
import p000.vx5;
import p000.w95;
import p000.x72;
import p000.xt0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MainActivity extends AudioServiceActivity {
    private EventChannel.EventSink audioDeviceEvents;
    private BroadcastReceiver audioReceiver;
    private MethodChannel.Result bluetoothPermissionResult;
    private EventChannel.EventSink volumeEvents;
    private BroadcastReceiver volumeReceiver;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Object AUDIO_DEVICE_TOKEN = new Object();

    private final List<BiquadFilter> activeFilters(ParametricEQ parametricEQ) {
        List<ParametricEQBand> bands = parametricEQ.getBands();
        ArrayList<ParametricEQBand> arrayList = new ArrayList();
        for (Object obj : bands) {
            if (((ParametricEQBand) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        for (ParametricEQBand parametricEQBand : arrayList) {
            arrayList2.add(new BiquadFilter(44100, parametricEQBand.getFrequency(), parametricEQBand.getGain(), parametricEQBand.getQ(), parametricEQBand.getFilterType()));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    private final ParametricEQBand bandFromMap(Map<?, ?> map) {
        String upperCase;
        FilterType filterType;
        Object obj = map.get("filterType");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        } else {
            upperCase = null;
        }
        if (upperCase != null) {
            switch (upperCase) {
                case "HPQ":
                    filterType = FilterType.HPQ;
                    break;
                case "HSC":
                    filterType = FilterType.HSC;
                    break;
                case "LPQ":
                    filterType = FilterType.LPQ;
                    break;
                case "LSC":
                    filterType = FilterType.LSC;
                    break;
                default:
                    filterType = FilterType.PK;
                    break;
            }
        } else {
            filterType = FilterType.PK;
        }
        FilterType filterType2 = filterType;
        Object obj2 = map.get("frequency");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        double dDoubleValue = number != null ? number.doubleValue() : 0.0d;
        Object obj3 = map.get("gain");
        Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
        double dDoubleValue2 = number2 != null ? number2.doubleValue() : 0.0d;
        Object obj4 = map.get("q");
        Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
        double dDoubleValue3 = number3 != null ? number3.doubleValue() : 1.41d;
        Object obj5 = map.get("enabled");
        Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        return new ParametricEQBand(dDoubleValue, dDoubleValue2, dDoubleValue3, filterType2, bool != null ? bool.booleanValue() : true);
    }

    private final Integer btBatteryLevel(String str, String str2) {
        BluetoothAdapter adapter;
        Integer num;
        Set<BluetoothDevice> bondedDevices;
        try {
            Object systemService = getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            if (bluetoothManager != null && (adapter = bluetoothManager.getAdapter()) != null && (Build.VERSION.SDK_INT < 31 || ym4.m11690e(this, "android.permission.BLUETOOTH_CONNECT") == 0)) {
                a82 a82VarM6405E = jd1.m6405E();
                if (str2 != null && str2.length() != 0 && o74.m7975V0(str2, ServerSentEventKt.COLON, false)) {
                    try {
                        BluetoothDevice remoteDevice = adapter.getRemoteDevice(str2);
                        if (remoteDevice != null) {
                            a82VarM6405E.add(remoteDevice);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (a82VarM6405E.isEmpty() && str != null && str.length() != 0 && (bondedDevices = adapter.getBondedDevices()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : bondedDevices) {
                        if (nz1.m7903b(((BluetoothDevice) obj).getName(), str)) {
                            arrayList.add(obj);
                        }
                    }
                    a82VarM6405E.addAll(arrayList);
                }
                a82 a82VarM6422c = jd1.m6422c(a82VarM6405E);
                if (!a82VarM6422c.isEmpty()) {
                    ListIterator listIterator = a82VarM6422c.listIterator(0);
                    while (true) {
                        x72 x72Var = (x72) listIterator;
                        if (!x72Var.hasNext()) {
                            break;
                        }
                        try {
                            Object objInvoke = BluetoothDevice.class.getMethod("getBatteryLevel", null).invoke((BluetoothDevice) x72Var.next(), null);
                            num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                        } catch (Exception unused2) {
                        }
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (1 <= iIntValue && iIntValue < 101) {
                                return num;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return null;
    }

    private final String connectedBluetoothDeviceName() {
        AudioDeviceInfo audioDeviceInfo;
        CharSequence productName;
        Object systemService = getSystemService("audio");
        systemService.getClass();
        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(2);
        devices.getClass();
        int length = devices.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = devices[i2];
            if (audioDeviceInfo.getType() == 8) {
                break;
            }
            i2++;
        }
        if (audioDeviceInfo == null) {
            int length2 = devices.length;
            while (true) {
                if (i >= length2) {
                    audioDeviceInfo = null;
                    break;
                }
                audioDeviceInfo = devices[i];
                if (audioDeviceInfo.getType() == 7) {
                    break;
                }
                i++;
            }
        }
        if (audioDeviceInfo == null || (productName = audioDeviceInfo.getProductName()) == null) {
            return null;
        }
        return productName.toString();
    }

    private final double dBAt(List<BiquadFilter> list, double d, double d2) {
        Iterator<BiquadFilter> it = list.iterator();
        double dMagnitudeAt = 1.0d;
        while (it.hasNext()) {
            dMagnitudeAt *= it.next().magnitudeAt(d2);
        }
        return (dMagnitudeAt <= 0.0d ? -120.0d : 20.0d * Math.log10(dMagnitudeAt)) + d;
    }

    private final ParametricEQ eqFromCall(MethodCall methodCall) {
        List list = (List) methodCall.argument("bands");
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Map<?, ?> map = obj instanceof Map ? (Map) obj : null;
            ParametricEQBand parametricEQBandBandFromMap = map != null ? bandFromMap(map) : null;
            if (parametricEQBandBandFromMap != null) {
                arrayList.add(parametricEQBandBandFromMap);
            }
        }
        Object objArgument = methodCall.argument("preamp");
        Number number = objArgument instanceof Number ? (Number) objArgument : null;
        return new ParametricEQ(number != null ? number.doubleValue() : 0.0d, arrayList, (Map) null, 4, (si0) null);
    }

    private final Map<String, Object> eqToMap(ParametricEQ parametricEQ) {
        c93 c93Var = new c93("preamp", Double.valueOf(parametricEQ.getPreamp()));
        List<ParametricEQBand> bands = parametricEQ.getBands();
        ArrayList arrayList = new ArrayList(j10.m6215t0(bands, 10));
        for (ParametricEQBand parametricEQBand : bands) {
            arrayList.add(jh2.m6506L(new c93("filterType", parametricEQBand.getFilterType().name()), new c93("frequency", Double.valueOf(parametricEQBand.getFrequency())), new c93("gain", Double.valueOf(parametricEQBand.getGain())), new c93("q", Double.valueOf(parametricEQBand.getQ())), new c93("enabled", Boolean.valueOf(parametricEQBand.getEnabled()))));
        }
        return jh2.m6506L(c93Var, new c93("bands", arrayList), new c93(TtmlNode.TAG_METADATA, parametricEQ.getMetadata()));
    }

    private final List<Double> magnitudeResponse(ParametricEQ parametricEQ, int i, double d, double d2) {
        if (d2 <= 2.0d * d) {
            d2 = 100.0d * d;
        }
        List<BiquadFilter> listActiveFilters = activeFilters(parametricEQ);
        double d3 = d2 / d;
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        while (i2 < i) {
            MainActivity mainActivity = this;
            arrayList.add(Double.valueOf(mainActivity.dBAt(listActiveFilters, parametricEQ.getPreamp(), Math.pow(d3, i <= 1 ? 0.0d : ((double) i2) / ((double) (i - 1))) * d)));
            i2++;
            this = mainActivity;
        }
        return arrayList;
    }

    private final List<Map<String, Object>> outputDevices() {
        String str;
        String string;
        String address;
        Object systemService = getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        ArrayList arrayList = new ArrayList();
        boolean z = Build.VERSION.SDK_INT < 31 || ym4.m11690e(this, "android.permission.BLUETOOTH_CONNECT") == 0;
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        devices.getClass();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            Integer numBtBatteryLevel = null;
            numBtBatteryLevel = null;
            if (type == 2) {
                str = "speaker";
            } else if (type == 3 || type == 4) {
                str = "wired";
            } else if (type == 7 || type == 8) {
                str = "bluetooth";
            } else if (type != 9) {
                str = (type == 11 || type == 12 || type == 22) ? "usb" : null;
            } else {
                str = "hdmi";
            }
            if (str != null) {
                if (audioDeviceInfo.getType() == 8 && z) {
                    try {
                        address = audioDeviceInfo.getAddress();
                    } catch (Exception unused) {
                        address = null;
                    }
                    CharSequence productName = audioDeviceInfo.getProductName();
                    numBtBatteryLevel = btBatteryLevel(productName != null ? productName.toString() : null, address);
                }
                CharSequence productName2 = audioDeviceInfo.getProductName();
                if (productName2 == null || (string = productName2.toString()) == null) {
                    string = "Audio device";
                }
                arrayList.add(jh2.m6506L(new c93("name", string), new c93("type", str), new c93("battery", numBtBatteryLevel), new c93(TtmlNode.ATTR_ID, Integer.valueOf(audioDeviceInfo.getId()))));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushAudioDeviceName() {
        EventChannel.EventSink eventSink = this.audioDeviceEvents;
        if (eventSink != null) {
            eventSink.success(connectedBluetoothDeviceName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushVolume() {
        Object systemService = getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        EventChannel.EventSink eventSink = this.volumeEvents;
        if (eventSink != null) {
            eventSink.success(jh2.m6506L(new c93("volume", Integer.valueOf(audioManager.getStreamVolume(3))), new c93("max", Integer.valueOf(audioManager.getStreamMaxVolume(3)))));
        }
    }

    private final void registerAiRemixChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/ai_remix").setMethodCallHandler(new lf2(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerAiRemixChannel$lambda$0(MainActivity mainActivity, MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        if (!nz1.m7903b(methodCall.method, "analyze")) {
            result.notImplemented();
            return;
        }
        String str = (String) methodCall.argument("path");
        if (str == null || o74.m7986g1(str)) {
            result.error("BAD_ARGS", "path required", null);
            return;
        }
        String str2 = (String) methodCall.argument("modelPath");
        Object objArgument = methodCall.argument("contract");
        Map map = objArgument instanceof Map ? (Map) objArgument : null;
        if (map == null) {
            map = nr0.f11321a;
        }
        new Thread(new xt0(str, str2, map, mainActivity, result, 4)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerAiRemixChannel$lambda$0$0(String str, String str2, Map map, MainActivity mainActivity, MethodChannel.Result result) {
        Map<String, Object> mapM6506L;
        try {
            mapM6506L = AiRemixAnalyzer.INSTANCE.analyze(str, str2, map);
        } catch (Throwable unused) {
            mapM6506L = jh2.m6506L(new c93("bpm", Double.valueOf(0.0d)), new c93("source", "dsp"));
        }
        mainActivity.mainHandler.post(new hf2(result, mapM6506L, 5));
    }

    private final void registerAppConfigChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/appconfig").setMethodCallHandler(new qg1(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerAppConfigChannel$lambda$0(MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        if (nz1.m7903b(methodCall.method, "losslessEndpoint")) {
            result.success(BuildConfig.ZEN_LOSSLESS_ENDPOINT);
        } else {
            result.notImplemented();
        }
    }

    private final void registerAudioChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/audio").setMethodCallHandler(new lf2(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void registerAudioChannel$lambda$0(MainActivity mainActivity, MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case 40613902:
                    if (str.equals("requestBluetoothPermission")) {
                        if (Build.VERSION.SDK_INT < 31 || ym4.m11690e(mainActivity, "android.permission.BLUETOOTH_CONNECT") == 0) {
                            result.success(Boolean.TRUE);
                            return;
                        } else {
                            mainActivity.bluetoothPermissionResult = result;
                            ym4.m11669B(mainActivity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
                            return;
                        }
                    }
                    break;
                case 670514716:
                    if (str.equals("setVolume")) {
                        Object obj = methodCall.arguments;
                        Number number = obj instanceof Number ? (Number) obj : null;
                        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                        if (numValueOf == null) {
                            result.error("BAD_ARGS", "volume int expected", null);
                            return;
                        }
                        Object systemService = mainActivity.getSystemService("audio");
                        systemService.getClass();
                        AudioManager audioManager = (AudioManager) systemService;
                        audioManager.setStreamVolume(3, w95.m10942f(numValueOf.intValue(), 0, audioManager.getStreamMaxVolume(3)), 0);
                        result.success(null);
                        return;
                    }
                    break;
                case 885131792:
                    if (str.equals("getVolume")) {
                        Object systemService2 = mainActivity.getSystemService("audio");
                        systemService2.getClass();
                        AudioManager audioManager2 = (AudioManager) systemService2;
                        result.success(jh2.m6506L(new c93("volume", Integer.valueOf(audioManager2.getStreamVolume(3))), new c93("max", Integer.valueOf(audioManager2.getStreamMaxVolume(3)))));
                        return;
                    }
                    break;
                case 1871857247:
                    if (str.equals("listDevices")) {
                        result.success(mainActivity.outputDevices());
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    private final void registerAudioDeviceEvents(FlutterEngine flutterEngine) {
        new EventChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/audio_device").setStreamHandler(new EventChannel.StreamHandler() { // from class: com.zen.music.zenmusic.MainActivity.registerAudioDeviceEvents.1
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                BroadcastReceiver broadcastReceiver = MainActivity.this.audioReceiver;
                if (broadcastReceiver != null) {
                    try {
                        MainActivity.this.getApplicationContext().unregisterReceiver(broadcastReceiver);
                    } catch (Exception unused) {
                    }
                }
                MainActivity.this.audioReceiver = null;
                MainActivity.this.audioDeviceEvents = null;
                MainActivity.this.mainHandler.removeCallbacksAndMessages(MainActivity.this.AUDIO_DEVICE_TOKEN);
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                MainActivity.this.audioDeviceEvents = eventSink;
                BroadcastReceiver broadcastReceiver = MainActivity.this.audioReceiver;
                if (broadcastReceiver != null) {
                    try {
                        MainActivity.this.getApplicationContext().unregisterReceiver(broadcastReceiver);
                    } catch (Exception unused) {
                    }
                }
                MainActivity.this.scheduleAudioDevicePushes();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
                intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
                final MainActivity mainActivity = MainActivity.this;
                BroadcastReceiver broadcastReceiver2 = new BroadcastReceiver() { // from class: com.zen.music.zenmusic.MainActivity$registerAudioDeviceEvents$1$onListen$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        mainActivity.scheduleAudioDevicePushes();
                    }
                };
                MainActivity.this.audioReceiver = broadcastReceiver2;
                try {
                    ym4.m11668A(MainActivity.this.getApplicationContext(), broadcastReceiver2, intentFilter);
                } catch (Throwable th) {
                    Log.w("ZenAudio", "audio device receiver failed", th);
                    MainActivity.this.audioReceiver = null;
                }
            }
        });
    }

    private final void registerDspChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/dsp").setMethodCallHandler(new lf2(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void registerDspChannel$lambda$0(final MainActivity mainActivity, MethodCall methodCall, final MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2031203834:
                    if (str.equals("responseAtFrequencies")) {
                        ParametricEQ parametricEQEqFromCall = mainActivity.eqFromCall(methodCall);
                        Iterable iterable = (List) methodCall.argument("frequencies");
                        if (iterable == null) {
                            iterable = mr0.f10746a;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            Number number = obj instanceof Number ? (Number) obj : null;
                            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
                            if (dValueOf != null) {
                                arrayList.add(dValueOf);
                            }
                        }
                        if (parametricEQEqFromCall == null) {
                            result.error("BAD_ARGS", "bands list expected", null);
                            return;
                        } else {
                            new Thread(new RunnableC1395eo(mainActivity, parametricEQEqFromCall, arrayList, result, 11)).start();
                            return;
                        }
                    }
                    break;
                case -1276384561:
                    if (str.equals("magnitudeResponseDb")) {
                        final ParametricEQ parametricEQEqFromCall2 = mainActivity.eqFromCall(methodCall);
                        if (parametricEQEqFromCall2 == null) {
                            result.error("BAD_ARGS", "bands list expected", null);
                            return;
                        }
                        Object objArgument = methodCall.argument("points");
                        Number number2 = objArgument instanceof Number ? (Number) objArgument : null;
                        final int iM10942f = number2 != null ? w95.m10942f(number2.intValue(), 8, 512) : 128;
                        Object objArgument2 = methodCall.argument("minHz");
                        Number number3 = objArgument2 instanceof Number ? (Number) objArgument2 : null;
                        double dM10938d = number3 != null ? w95.m10938d(number3.doubleValue(), 1.0d, 999.0d) : 20.0d;
                        Object objArgument3 = methodCall.argument("maxHz");
                        Number number4 = objArgument3 instanceof Number ? (Number) objArgument3 : null;
                        final double dDoubleValue = number4 != null ? number4.doubleValue() : 20000.0d;
                        final double d = dM10938d;
                        new Thread(new Runnable() { // from class: kf2
                            @Override // java.lang.Runnable
                            public final void run() {
                                MainActivity.registerDspChannel$lambda$0$1(this.f9176a, parametricEQEqFromCall2, iM10942f, d, dDoubleValue, result);
                            }
                        }).start();
                        return;
                    }
                    break;
                case -733902135:
                    if (str.equals("available")) {
                        result.success(Boolean.TRUE);
                        return;
                    }
                    break;
                case -418037867:
                    if (str.equals("validatePreset")) {
                        ParametricEQ parametricEQEqFromCall3 = mainActivity.eqFromCall(methodCall);
                        if (parametricEQEqFromCall3 == null) {
                            result.error("BAD_ARGS", "bands list expected", null);
                            return;
                        } else {
                            result.success(ParametricEQParser.INSTANCE.validate(parametricEQEqFromCall3));
                            return;
                        }
                    }
                    break;
                case 503089087:
                    if (str.equals("parsePresetText")) {
                        String str2 = (String) methodCall.argument("text");
                        if (str2 == null) {
                            str2 = "";
                        }
                        new Thread(new gf2(str2, mainActivity, result, 7)).start();
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDspChannel$lambda$0$0(String str, MainActivity mainActivity, MethodChannel.Result result) {
        ParametricEQ text;
        try {
            text = ParametricEQParser.INSTANCE.parseText(str);
        } catch (Throwable unused) {
            text = null;
        }
        mainActivity.mainHandler.post(new RunnableC0473bd(result, text, mainActivity, 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDspChannel$lambda$0$0$0(MethodChannel.Result result, ParametricEQ parametricEQ, MainActivity mainActivity) {
        result.success(parametricEQ != null ? mainActivity.eqToMap(parametricEQ) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDspChannel$lambda$0$1(MainActivity mainActivity, ParametricEQ parametricEQ, int i, double d, double d2, MethodChannel.Result result) {
        mainActivity.mainHandler.post(new jf2(result, mainActivity.magnitudeResponse(parametricEQ, i, d, d2), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerDspChannel$lambda$0$3(MainActivity mainActivity, ParametricEQ parametricEQ, List list, MethodChannel.Result result) {
        List<BiquadFilter> listActiveFilters = mainActivity.activeFilters(parametricEQ);
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MainActivity mainActivity2 = mainActivity;
            arrayList.add(Double.valueOf(mainActivity2.dBAt(listActiveFilters, parametricEQ.getPreamp(), ((Number) it.next()).doubleValue())));
            mainActivity = mainActivity2;
        }
        mainActivity.mainHandler.post(new tu0(22, result, arrayList));
    }

    private final void registerInnertubexChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/innertubex").setMethodCallHandler(new lf2(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void registerInnertubexChannel$lambda$0(final MainActivity mainActivity, MethodCall methodCall, final MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        String str = methodCall.method;
        if (str != null) {
            Object[] objArr = 0;
            switch (str.hashCode()) {
                case -2027365822:
                    if (str.equals("ytArtist")) {
                        String str2 = (String) methodCall.argument("browseId");
                        new Thread(new gf2(mainActivity, str2 != null ? str2 : "", result, 1)).start();
                        return;
                    }
                    break;
                case -1873140751:
                    if (str.equals("onRefused")) {
                        String str3 = (String) methodCall.argument(WebViewActivity.URL_EXTRA);
                        result.success(ZenInnertubeResolver.INSTANCE.onRefused(str3 != null ? str3 : ""));
                        return;
                    }
                    break;
                case -1617102846:
                    if (str.equals("getVisitorData")) {
                        new Thread(new tu0(19, mainActivity, result)).start();
                        return;
                    }
                    break;
                case -1524604765:
                    if (str.equals("ytSearch")) {
                        String str4 = (String) methodCall.argument("query");
                        String str5 = str4 == null ? "" : str4;
                        String str6 = (String) methodCall.argument("filter");
                        if (str6 == null) {
                            str6 = "songs";
                        }
                        new Thread(new RunnableC1395eo(mainActivity, str5, str6, result, 10)).start();
                        return;
                    }
                    break;
                case -1305289599:
                    if (str.equals("extract")) {
                        String str7 = (String) methodCall.argument("videoId");
                        String str8 = str7 != null ? str7 : "";
                        Integer num = (Integer) methodCall.argument("maxKbps");
                        final int iIntValue = num != null ? num.intValue() : 160;
                        Boolean bool = (Boolean) methodCall.argument("requireM4a");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        Iterable iterable = (List) methodCall.argument("skipClients");
                        if (iterable == null) {
                            iterable = mr0.f10746a;
                        }
                        final Set setM4391g1 = h10.m4391g1(iterable);
                        final boolean z = zBooleanValue;
                        final String str9 = str8;
                        new Thread(new Runnable() { // from class: ff2
                            @Override // java.lang.Runnable
                            public final void run() {
                                MainActivity.registerInnertubexChannel$lambda$0$0(str9, iIntValue, setM4391g1, z, mainActivity, result);
                            }
                        }).start();
                        return;
                    }
                    break;
                case -998561027:
                    if (str.equals("onSessionChanged")) {
                        ZenInnertubeResolver.INSTANCE.onSessionChanged();
                        result.success(null);
                        return;
                    }
                    break;
                case -91623789:
                    if (str.equals("channelThumb")) {
                        String str10 = (String) methodCall.argument("videoId");
                        new Thread(new gf2(str10 != null ? str10 : "", mainActivity, result, 6)).start();
                        return;
                    }
                    break;
                case 26249986:
                    if (str.equals("ytPlaylistMore")) {
                        String str11 = (String) methodCall.argument("continuation");
                        new Thread(new gf2(mainActivity, str11 != null ? str11 : "", result, 3)).start();
                        return;
                    }
                    break;
                case 143131795:
                    if (str.equals("relatedSongs")) {
                        String str12 = (String) methodCall.argument("videoId");
                        new Thread(new gf2(str12 != null ? str12 : "", mainActivity, result, 5)).start();
                        return;
                    }
                    break;
                case 429500941:
                    if (str.equals("ytPlaylist")) {
                        String str13 = (String) methodCall.argument("playlistId");
                        new Thread(new gf2(mainActivity, str13 != null ? str13 : "", result, 2)).start();
                        return;
                    }
                    break;
                case 1410565447:
                    if (str.equals("videoDetails")) {
                        String str14 = (String) methodCall.argument("videoId");
                        new Thread(new gf2(mainActivity, str14 != null ? str14 : "", result, 4)).start();
                        return;
                    }
                    break;
                case 1728972440:
                    if (str.equals("ytSearchMore")) {
                        String str15 = (String) methodCall.argument("continuation");
                        new Thread(new gf2(mainActivity, str15 != null ? str15 : "", result, (int) (objArr == true ? 1 : 0))).start();
                        return;
                    }
                    break;
                case 1978412899:
                    if (str.equals("headersFor")) {
                        String str16 = (String) methodCall.argument(WebViewActivity.URL_EXTRA);
                        result.success(ZenInnertubeResolver.INSTANCE.headersFor(str16 != null ? str16 : ""));
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$0(String str, int i, Set set, boolean z, MainActivity mainActivity, MethodChannel.Result result) {
        try {
            mainActivity.mainHandler.post(new tu0(20, ZenInnertubeResolver.INSTANCE.extractBlocking(str, i, set, z), result));
        } catch (Throwable th) {
            mainActivity.mainHandler.post(new tu0(21, result, th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$0$0(ZenInnertubeResolver.Extracted extracted, MethodChannel.Result result) {
        if (extracted == null) {
            result.success(null);
        } else {
            result.success(jh2.m6506L(new c93("videoId", extracted.getVideoId()), new c93(WebViewActivity.URL_EXTRA, extracted.getUrl()), new c93("kbps", Integer.valueOf(extracted.getKbps())), new c93("mimeType", extracted.getMimeType()), new c93("loudnessDb", extracted.getLoudnessDb()), new c93("clientName", extracted.getClientName()), new c93("profileId", extracted.getProfileId()), new c93("headers", extracted.getHeaders()), new c93("contentLength", Long.valueOf(extracted.getContentLength()))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$0$1(MethodChannel.Result result, Throwable th) {
        result.error("EXTRACT_FAILED", th.getMessage(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$1(MainActivity mainActivity, String str, String str2, MethodChannel.Result result) {
        Map mapM6506L;
        try {
            mapM6506L = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$2$res$1(str, str2, null));
        } catch (Throwable unused) {
            mapM6506L = jh2.m6506L(new c93("items", mr0.f10746a), new c93("continuation", null));
        }
        mainActivity.mainHandler.post(new hf2(result, mapM6506L, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$2(MainActivity mainActivity, String str, MethodChannel.Result result) {
        Map mapM6506L;
        try {
            mapM6506L = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$3$res$1(str, null));
        } catch (Throwable unused) {
            mapM6506L = jh2.m6506L(new c93("items", mr0.f10746a), new c93("continuation", null));
        }
        mainActivity.mainHandler.post(new hf2(result, mapM6506L, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$3(MainActivity mainActivity, String str, MethodChannel.Result result) {
        Map map = null;
        try {
            map = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$4$res$1(str, null));
        } catch (Throwable unused) {
        }
        mainActivity.mainHandler.post(new hf2(result, map, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$4(MainActivity mainActivity, String str, MethodChannel.Result result) {
        Map map = null;
        try {
            map = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$5$res$1(str, null));
        } catch (Throwable unused) {
        }
        mainActivity.mainHandler.post(new hf2(result, map, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$5(MainActivity mainActivity, String str, MethodChannel.Result result) {
        Map mapM6506L;
        try {
            mapM6506L = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$6$res$1(str, null));
        } catch (Throwable unused) {
            mapM6506L = jh2.m6506L(new c93("songs", mr0.f10746a), new c93("continuation", null));
        }
        mainActivity.mainHandler.post(new hf2(result, mapM6506L, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$6(MainActivity mainActivity, String str, MethodChannel.Result result) {
        Map map = null;
        try {
            map = (Map) ym4.m11671D(jr0.f8629a, new MainActivity$registerInnertubexChannel$1$7$res$1(str, null));
        } catch (Throwable unused) {
        }
        mainActivity.mainHandler.post(new hf2(result, map, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$7(MainActivity mainActivity, MethodChannel.Result result) {
        mainActivity.mainHandler.post(new if2(result, ZenInnertubeResolver.INSTANCE.visitorDataBlocking(), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$8(String str, MainActivity mainActivity, MethodChannel.Result result) {
        List<Map<String, Object>> listRelatedSongsBlocking;
        try {
            listRelatedSongsBlocking = ZenInnertubeResolver.INSTANCE.relatedSongsBlocking(str);
        } catch (Throwable unused) {
            listRelatedSongsBlocking = mr0.f10746a;
        }
        mainActivity.mainHandler.post(new jf2(result, listRelatedSongsBlocking, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInnertubexChannel$lambda$0$9(String str, MainActivity mainActivity, MethodChannel.Result result) {
        String strChannelThumbBlocking;
        try {
            strChannelThumbBlocking = ZenInnertubeResolver.INSTANCE.channelThumbBlocking(str);
        } catch (Throwable unused) {
            strChannelThumbBlocking = null;
        }
        mainActivity.mainHandler.post(new if2(result, strChannelThumbBlocking, 1));
    }

    private final void registerLosslessChannel(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/lossless").setMethodCallHandler(new qg1(27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void registerLosslessChannel$lambda$0(MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1912049520:
                    if (str.equals("setEqualizer")) {
                        Boolean bool = (Boolean) methodCall.argument("enabled");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        List list = (List) methodCall.argument("gains");
                        if (list == null) {
                            list = mr0.f10746a;
                        }
                        float[] fArr = new float[15];
                        for (int i = 0; i < 15; i++) {
                            Object objM4364F0 = h10.m4364F0(i, list);
                            Number number = objM4364F0 instanceof Number ? (Number) objM4364F0 : null;
                            fArr[i] = number != null ? number.floatValue() : 0.0f;
                        }
                        NativeAudioEngineKt.broadcastNativeEqualizer(zBooleanValue, fArr);
                        result.success(null);
                        return;
                    }
                    break;
                case -806898375:
                    if (str.equals("setVocalRemoval")) {
                        Number number2 = (Number) methodCall.argument("amount");
                        VocalRemovalState.INSTANCE.setAmount(w95.m10940e((number2 != null ? number2 : 0).floatValue(), 0.0f, 1.0f));
                        result.success(null);
                        return;
                    }
                    break;
                case -733902135:
                    if (str.equals("available")) {
                        result.success(Boolean.valueOf(NativeAudioEngine.Companion.getLibraryLoaded()));
                        return;
                    }
                    break;
                case 881750805:
                    if (str.equals("setRoomAmount")) {
                        Number number3 = (Number) methodCall.argument("amount");
                        SpatialAudioState.INSTANCE.setRoom(w95.m10940e((number3 != null ? number3 : 0).floatValue(), 0.0f, 1.0f));
                        result.success(null);
                        return;
                    }
                    break;
                case 1369120436:
                    if (str.equals("setSpatialAudio")) {
                        Number number4 = (Number) methodCall.argument("mode");
                        int iIntValue = number4 != null ? number4.intValue() : 0;
                        SpatialAudioState.INSTANCE.setMode(i10.m4763p0(6, 8, 16, 18, 100).contains(Integer.valueOf(iIntValue)) ? iIntValue : 0);
                        result.success(null);
                        return;
                    }
                    break;
                case 1671224009:
                    if (str.equals("bandCenters")) {
                        result.success(i10.m4763p0(Double.valueOf(25.0d), Double.valueOf(40.0d), Double.valueOf(63.0d), Double.valueOf(100.0d), Double.valueOf(160.0d), Double.valueOf(250.0d), Double.valueOf(400.0d), Double.valueOf(630.0d), Double.valueOf(1000.0d), Double.valueOf(1600.0d), Double.valueOf(2500.0d), Double.valueOf(4000.0d), Double.valueOf(6300.0d), Double.valueOf(10000.0d), Double.valueOf(16000.0d)));
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    private final void registerVolumeEvents(FlutterEngine flutterEngine) {
        new EventChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/volume_events").setStreamHandler(new EventChannel.StreamHandler() { // from class: com.zen.music.zenmusic.MainActivity.registerVolumeEvents.1
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                BroadcastReceiver broadcastReceiver = MainActivity.this.volumeReceiver;
                if (broadcastReceiver != null) {
                    try {
                        MainActivity.this.getApplicationContext().unregisterReceiver(broadcastReceiver);
                    } catch (Exception unused) {
                    }
                }
                MainActivity.this.volumeReceiver = null;
                MainActivity.this.volumeEvents = null;
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                MainActivity.this.volumeEvents = eventSink;
                BroadcastReceiver broadcastReceiver = MainActivity.this.volumeReceiver;
                if (broadcastReceiver != null) {
                    try {
                        MainActivity.this.getApplicationContext().unregisterReceiver(broadcastReceiver);
                    } catch (Exception unused) {
                    }
                }
                MainActivity.this.pushVolume();
                final MainActivity mainActivity = MainActivity.this;
                BroadcastReceiver broadcastReceiver2 = new BroadcastReceiver() { // from class: com.zen.music.zenmusic.MainActivity$registerVolumeEvents$1$onListen$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        if ((intent != null ? intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) : -1) == 3) {
                            mainActivity.pushVolume();
                        }
                    }
                };
                MainActivity.this.volumeReceiver = broadcastReceiver2;
                try {
                    ym4.m11668A(MainActivity.this.getApplicationContext(), broadcastReceiver2, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
                } catch (Throwable th) {
                    Log.w("ZenAudio", "volume receiver failed", th);
                    MainActivity.this.volumeReceiver = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleAudioDevicePushes() {
        pushAudioDeviceName();
        final int i = 1;
        this.mainHandler.postDelayed(new Runnable(this) { // from class: ef2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MainActivity f4301b;

            {
                this.f4301b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                MainActivity mainActivity = this.f4301b;
                switch (i2) {
                    case 0:
                        mainActivity.pushAudioDeviceName();
                        break;
                    default:
                        mainActivity.pushAudioDeviceName();
                        break;
                }
            }
        }, this.AUDIO_DEVICE_TOKEN, 500L);
        final int i2 = 0;
        this.mainHandler.postDelayed(new Runnable(this) { // from class: ef2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MainActivity f4301b;

            {
                this.f4301b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                MainActivity mainActivity = this.f4301b;
                switch (i3) {
                    case 0:
                        mainActivity.pushAudioDeviceName();
                        break;
                    default:
                        mainActivity.pushAudioDeviceName();
                        break;
                }
            }
        }, this.AUDIO_DEVICE_TOKEN, 1200L);
    }

    @Override // io.flutter.embedding.android.FlutterActivity, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        flutterEngine.getClass();
        super.configureFlutterEngine(flutterEngine);
        registerAudioDeviceEvents(flutterEngine);
        registerVolumeEvents(flutterEngine);
        registerAudioChannel(flutterEngine);
        registerInnertubexChannel(flutterEngine);
        registerDspChannel(flutterEngine);
        DiagnosticsLogCapture.INSTANCE.register(flutterEngine);
        registerLosslessChannel(flutterEngine);
        registerAppConfigChannel(flutterEngine);
        ZenLiquidGlassEngine.INSTANCE.register(flutterEngine, this);
        flutterEngine.getPlatformViewsController().getRegistry().registerViewFactory(ZenLiquidGlassEngine.VIEW_TYPE, new ZenLiquidGlassViewFactory());
        Material3Tokens.INSTANCE.register(flutterEngine, this);
        if ((getApplicationInfo().flags & 2) != 0) {
            oe4 oe4Var = qe4.f14116a;
            ne4 ne4Var = new ne4();
            oe4Var.getClass();
            if (ne4Var == oe4Var) {
                C0522cg.m1952l("Cannot plant Timber into itself.");
                return;
            }
            ArrayList arrayList = qe4.f14117b;
            synchronized (arrayList) {
                arrayList.add(ne4Var);
                Object[] array = arrayList.toArray(new pe4[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                qe4.f14118c = (pe4[]) array;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            vx5.m10773n(getWindow(), false);
            getWindow().getAttributes().layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 4001) {
            MethodChannel.Result result = this.bluetoothPermissionResult;
            if (result != null) {
                result.success(Boolean.valueOf(!(iArr.length == 0) && iArr[0] == 0));
            }
            this.bluetoothPermissionResult = null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, io.flutter.plugin.platform.PlatformPlugin.PlatformPluginDelegate
    public boolean popSystemNavigator() {
        moveTaskToBack(true);
        return true;
    }
}
