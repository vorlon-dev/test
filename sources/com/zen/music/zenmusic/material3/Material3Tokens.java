package com.zen.music.zenmusic.material3;

import android.content.Context;
import android.content.res.Resources;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.android.KeyboardMap;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.i10;
import p000.nz1;
import p000.qh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Material3Tokens {
    public static final String CHANNEL = "zen/material3_tokens";
    public static final Material3Tokens INSTANCE = new Material3Tokens();
    private static final List<String> DARK_KEYS = i10.m4763p0("m3_dark_primary", "m3_dark_secondary", "m3_dark_tertiary", "m3_dark_background", "m3_dark_surface", "m3_dark_on_surface", "m3_dark_error", "m3_dark_primary_container", "m3_dark_on_primary_container", "m3_dark_secondary_container", "m3_dark_on_secondary_container", "m3_dark_surface_container_high", "m3_dark_surface_container_highest", "m3_dark_on_surface_variant", "m3_dark_tertiary_container", "m3_dark_on_tertiary_container", "m3_dark_surface_container_lowest", "m3_dark_surface_container_low", "m3_dark_surface_container", "m3_dark_outline", "m3_dark_outline_variant");
    private static final List<String> LIGHT_KEYS = i10.m4763p0("m3_light_primary", "m3_light_on_primary", "m3_light_primary_container", "m3_light_on_primary_container", "m3_light_secondary", "m3_light_secondary_container", "m3_light_on_secondary_container", "m3_light_tertiary", "m3_light_background", "m3_light_surface", "m3_light_on_surface", "m3_light_surface_variant", "m3_light_on_surface_variant", "m3_light_outline", "m3_light_error", "m3_light_tertiary_container", "m3_light_on_tertiary_container", "m3_light_surface_container_lowest", "m3_light_surface_container_low", "m3_light_surface_container", "m3_light_surface_container_high", "m3_light_surface_container_highest", "m3_light_outline_variant");

    private Material3Tokens() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0(Context context, MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        if (nz1.m7903b(methodCall.method, "getTokens")) {
            result.success(INSTANCE.tokens(context));
        } else {
            result.notImplemented();
        }
    }

    private static final void tokens$put(Resources resources, String str, HashMap<String, Long> map, String str2) {
        int identifier = resources.getIdentifier(str2, TtmlNode.ATTR_TTS_COLOR, str);
        if (identifier != 0) {
            map.put(str2, Long.valueOf(((long) resources.getColor(identifier)) & KeyboardMap.kValueMask));
        }
    }

    public final void register(FlutterEngine flutterEngine, Context context) {
        flutterEngine.getClass();
        context.getClass();
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL).setMethodCallHandler(new qh2(context));
    }

    public final Map<String, Long> tokens(Context context) {
        context.getClass();
        HashMap map = new HashMap();
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        Iterator<T> it = DARK_KEYS.iterator();
        while (it.hasNext()) {
            tokens$put(resources, packageName, map, (String) it.next());
        }
        Iterator<T> it2 = LIGHT_KEYS.iterator();
        while (it2.hasNext()) {
            tokens$put(resources, packageName, map, (String) it2.next());
        }
        return map;
    }
}
