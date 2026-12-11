package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gv5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6206a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s36 f6207b;

    public /* synthetic */ gv5(s36 s36Var, int i) {
        this.f6206a = i;
        this.f6207b = s36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6206a) {
            case 0:
                s36 s36Var = this.f6207b;
                synchronized (s36Var) {
                    if (s36Var.f15172a == 1) {
                        s36Var.m9735b("Timed out while binding");
                    }
                    break;
                }
                return;
            case 1:
                break;
            default:
                this.f6207b.m9735b("Service disconnected");
                return;
        }
        while (true) {
            s36 s36Var2 = this.f6207b;
            synchronized (s36Var2) {
                try {
                    if (s36Var2.f15172a != 2) {
                        return;
                    }
                    ArrayDeque arrayDeque = s36Var2.f15175d;
                    if (arrayDeque.isEmpty()) {
                        s36Var2.m9737d();
                        return;
                    }
                    v56 v56Var = (v56) arrayDeque.poll();
                    SparseArray sparseArray = s36Var2.f15176e;
                    int i = v56Var.f17477a;
                    sparseArray.put(i, v56Var);
                    ((ScheduledExecutorService) s36Var2.f15177f.f16850d).schedule(new xx5(3, s36Var2, v56Var), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(v56Var)));
                    }
                    u96 u96Var = s36Var2.f15177f;
                    Messenger messenger = s36Var2.f15173b;
                    int i2 = v56Var.f17479c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    messageObtain.arg1 = i;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", v56Var.m10584a());
                    bundle.putString("pkg", ((Context) u96Var.f16849c).getPackageName());
                    bundle.putBundle("data", v56Var.f17480d);
                    messageObtain.setData(bundle);
                    try {
                        se3 se3Var = s36Var2.f15174c;
                        Messenger messenger2 = (Messenger) se3Var.f15404b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            on5 on5Var = (on5) se3Var.f15405c;
                            if (on5Var == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            on5Var.f12806a.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        s36Var2.m9735b(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
