package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import p000.uw1;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements uw1 {
    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: rg3
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                (Build.VERSION.SDK_INT >= 28 ? p80.m8768d(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC2358ja(applicationContext, 1), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new xp0(24);
    }
}
