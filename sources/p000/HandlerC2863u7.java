package p000;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: u7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC2863u7 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16799a = 0;

    /* JADX INFO: renamed from: b */
    public Object f16800b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2863u7(w92 w92Var, Looper looper) {
        super(looper);
        this.f16800b = w92Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        kx4[] kx4VarArr;
        switch (this.f16799a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f16800b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                w92 w92Var = (w92) this.f16800b;
                while (true) {
                    synchronized (((HashMap) w92Var.f18166c)) {
                        try {
                            size = ((ArrayList) w92Var.f18168e).size();
                            if (size <= 0) {
                                return;
                            }
                            kx4VarArr = new kx4[size];
                            ((ArrayList) w92Var.f18168e).toArray(kx4VarArr);
                            ((ArrayList) w92Var.f18168e).clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        kx4 kx4Var = kx4VarArr[i2];
                        int size2 = ((ArrayList) kx4Var.f9528b).size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            v92 v92Var = (v92) ((ArrayList) kx4Var.f9528b).get(i3);
                            if (!v92Var.f17544d) {
                                v92Var.f17542b.onReceive((Context) w92Var.f18165b, (Intent) kx4Var.f9527a);
                            }
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ HandlerC2863u7() {
    }
}
