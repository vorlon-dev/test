package com.ryanheise.just_audio;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class MainMethodCallHandler implements MethodChannel.MethodCallHandler {
    private final Context applicationContext;
    private final BinaryMessenger messenger;
    private final Map<String, AudioPlayer> players = new HashMap();

    public MainMethodCallHandler(Context context, BinaryMessenger binaryMessenger) {
        this.applicationContext = context;
        this.messenger = binaryMessenger;
    }

    public void dispose() {
        Iterator it = new ArrayList(this.players.values()).iterator();
        while (it.hasNext()) {
            ((AudioPlayer) it.next()).dispose();
        }
        this.players.clear();
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "init":
                String str2 = (String) methodCall.argument(TtmlNode.ATTR_ID);
                if (!this.players.containsKey(str2)) {
                    this.players.put(str2, new AudioPlayer(this.applicationContext, this.messenger, str2, (Map) methodCall.argument("audioLoadConfiguration"), (List) methodCall.argument("androidAudioEffects"), (Map) methodCall.argument("androidAudioOffloadPreferences"), (Boolean) methodCall.argument("androidOffloadSchedulingEnabled"), ((Boolean) methodCall.argument("useLazyPreparation")).booleanValue()));
                    result.success(null);
                    break;
                } else {
                    result.error(n32.m7633i("Platform player ", str2, " already exists"), null, null);
                    break;
                }
                break;
            case "disposePlayer":
                String str3 = (String) methodCall.argument(TtmlNode.ATTR_ID);
                AudioPlayer audioPlayer = this.players.get(str3);
                if (audioPlayer != null) {
                    audioPlayer.dispose();
                    this.players.remove(str3);
                }
                result.success(new HashMap());
                break;
            case "disposeAllPlayers":
                dispose();
                result.success(new HashMap());
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
