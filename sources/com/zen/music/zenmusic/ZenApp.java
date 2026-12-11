package com.zen.music.zenmusic;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.zen.music.zenmusic.innertube.ZenInnertubeResolver;
import p000.RunnableC2358ja;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ZenApp extends Application {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(Context context) {
        try {
            boolean z = (context.getApplicationInfo().flags & 2) != 0;
            ZenInnertubeResolver zenInnertubeResolver = ZenInnertubeResolver.INSTANCE;
            zenInnertubeResolver.setDebugLogs(z);
            zenInnertubeResolver.init(context);
        } catch (Throwable th) {
            Log.w("ZenApp", "resolver warm-up failed", th);
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        new Thread(new RunnableC2358ja(getApplicationContext(), 3), "zen-init").start();
    }
}
