package com.zen.music.zenmusic.liquid;

import android.content.Context;
import android.view.View;
import io.flutter.plugin.platform.PlatformView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ZenLiquidGlassPlatformView implements PlatformView {
    private final Context context;
    private final View view;

    public ZenLiquidGlassPlatformView(Context context, Map<String, ? extends Object> map) {
        context.getClass();
        this.context = context;
        Object obj = map != null ? map.get("kind") : null;
        String str = obj instanceof String ? (String) obj : null;
        this.view = (str == null ? "surface" : str).equals("backdrop") ? new LiquidGlassBackdropView(context) : new LiquidGlassSurfaceView(context, map);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.view;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
    }
}
