package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class pm2 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13531a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm2(Looper looper, int i) {
        super(looper);
        this.f13531a = i;
        switch (i) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                break;
            case 3:
            default:
                Looper.getMainLooper();
                break;
            case 4:
                super(looper);
                Looper.getMainLooper();
                break;
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (this.f13531a) {
            case 0:
                om2 om2Var = (om2) message.obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                    RunnableC1386ef runnableC1386ef = om2Var.f12781a;
                    return;
                }
                RunnableC1386ef runnableC1386ef2 = om2Var.f12781a;
                Object obj = om2Var.f12782b[0];
                if (runnableC1386ef2.f4290d.get()) {
                    CountDownLatch countDownLatch = runnableC1386ef2.f4292f;
                    try {
                        j55 j55Var = runnableC1386ef2.f4293v;
                        if (j55Var.f8200h == runnableC1386ef2) {
                            SystemClock.uptimeMillis();
                            j55Var.f8200h = null;
                            j55Var.m6311b();
                        }
                        countDownLatch.countDown();
                    } catch (Throwable th) {
                        countDownLatch.countDown();
                        throw th;
                    }
                    break;
                } else {
                    try {
                        j55 j55Var2 = runnableC1386ef2.f4293v;
                        if (j55Var2.f8199g != runnableC1386ef2) {
                            if (j55Var2.f8200h == runnableC1386ef2) {
                                SystemClock.uptimeMillis();
                                j55Var2.f8200h = null;
                                j55Var2.m6311b();
                            }
                        } else if (!j55Var2.f8195c) {
                            SystemClock.uptimeMillis();
                            j55Var2.f8199g = null;
                            s92 s92Var = j55Var2.f8193a;
                            if (s92Var != null) {
                                if (Looper.myLooper() == Looper.getMainLooper()) {
                                    s92Var.mo4868h(obj);
                                } else {
                                    s92Var.m11054i(obj);
                                }
                            }
                        }
                        runnableC1386ef2.f4292f.countDown();
                    } catch (Throwable th2) {
                        runnableC1386ef2.f4292f.countDown();
                        throw th2;
                    }
                }
                runnableC1386ef2.f4289c = 3;
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm2(Looper looper, Handler.Callback callback, int i) {
        super(looper, callback);
        this.f13531a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm2(Looper looper, int i, boolean z) {
        super(looper);
        this.f13531a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm2(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f13531a = 1;
        Looper.getMainLooper();
    }
}
