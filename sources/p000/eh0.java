package p000;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eh0 {

    /* JADX INFO: renamed from: a */
    public final String f4399a;

    /* JADX INFO: renamed from: b */
    public final int f4400b;

    /* JADX INFO: renamed from: c */
    public HandlerThread f4401c;

    /* JADX INFO: renamed from: d */
    public Handler f4402d;

    /* JADX INFO: renamed from: e */
    public RunnableC2780s6 f4403e;

    /* JADX INFO: renamed from: f */
    public dh0 f4404f;

    public eh0(String str, int i) {
        this.f4399a = str;
        this.f4400b = i;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3405a(RunnableC2780s6 runnableC2780s6) {
        HandlerThread handlerThread = new HandlerThread(this.f4399a, this.f4400b);
        this.f4401c = handlerThread;
        handlerThread.start();
        this.f4402d = new Handler(this.f4401c.getLooper());
        this.f4403e = runnableC2780s6;
    }
}
