package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r45 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final gr3 f14570a;

    /* JADX INFO: renamed from: w */
    public final pm2 f14577w;

    /* JADX INFO: renamed from: b */
    public final ArrayList f14571b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f14572c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f14573d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public volatile boolean f14574e = false;

    /* JADX INFO: renamed from: f */
    public final AtomicInteger f14575f = new AtomicInteger(0);

    /* JADX INFO: renamed from: v */
    public boolean f14576v = false;

    /* JADX INFO: renamed from: x */
    public final Object f14578x = new Object();

    public r45(Looper looper, gr3 gr3Var) {
        this.f14570a = gr3Var;
        this.f14577w = new pm2(looper, this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.wtf("GmsClientEvents", vc4.m10663p(i, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i).length() + 34)), new Exception());
            return false;
        }
        ee1 ee1Var = (ee1) message.obj;
        synchronized (this.f14578x) {
            try {
                if (this.f14574e && ((c35) this.f14570a.f6099b).mo1816b() && this.f14571b.contains(ee1Var)) {
                    ee1Var.mo3372u(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
