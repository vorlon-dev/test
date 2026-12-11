package p000;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a35 extends pm2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f66c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a35(Object obj, Looper looper, int i) {
        super(looper, 1);
        this.f65b = i;
        this.f66c = obj;
    }

    @Override // p000.pm2, android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f65b) {
            case 0:
                c35 c35Var = (c35) this.f66c;
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        c35Var.m1821h();
                        return;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                    sb.append("Unknown message id: ");
                    sb.append(i);
                    Log.w("GoogleApiClientImpl", sb.toString());
                    return;
                }
                ReentrantLock reentrantLock = c35Var.f2018b;
                reentrantLock.lock();
                try {
                    if (c35Var.m1820f()) {
                        c35Var.m1824k();
                        break;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        throw ((RuntimeException) message.obj);
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                    sb2.append("Unknown message id: ");
                    sb2.append(i2);
                    Log.w("GACStateManager", sb2.toString());
                    return;
                }
                g35 g35Var = (g35) message.obj;
                h35 h35Var = (h35) this.f66c;
                g35Var.getClass();
                h35Var.f6322a.lock();
                try {
                    if (h35Var.f6332v == g35Var.f5580a) {
                        g35Var.mo4011a();
                        break;
                    }
                    return;
                } finally {
                    h35Var.f6322a.unlock();
                }
        }
    }
}
