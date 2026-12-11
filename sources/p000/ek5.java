package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ek5 extends pm2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC3053yn f4456b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek5(AbstractC3053yn abstractC3053yn, Looper looper) {
        super(looper, 4);
        this.f4456b = abstractC3053yn;
    }

    @Override // p000.pm2, android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        f65 f65Var;
        AbstractC3053yn abstractC3053yn = this.f4456b;
        int i = abstractC3053yn.f19852C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (f65Var = (f65) message.obj) != null) {
                synchronized (f65Var) {
                    f65Var.f4852a = null;
                }
                AbstractC3053yn abstractC3053yn2 = f65Var.f4854c;
                synchronized (abstractC3053yn2.f19869q) {
                    abstractC3053yn2.f19869q.remove(f65Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !abstractC3053yn.m11719s()) {
            f65 f65Var2 = (f65) message.obj;
            if (f65Var2 != null) {
                synchronized (f65Var2) {
                    f65Var2.f4852a = null;
                }
                AbstractC3053yn abstractC3053yn3 = f65Var2.f4854c;
                synchronized (abstractC3053yn3.f19869q) {
                    abstractC3053yn3.f19869q.remove(f65Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            abstractC3053yn.f19878z = new n60(message.arg2, null, null);
            if (!abstractC3053yn.f19850A && !TextUtils.isEmpty(abstractC3053yn.mo3294n()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC3053yn.mo3294n());
                    if (!abstractC3053yn.f19850A) {
                        abstractC3053yn.m11721w(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            n60 n60Var = abstractC3053yn.f19878z;
            if (n60Var == null) {
                n60Var = new n60(8, null, null);
            }
            abstractC3053yn.f19867o.mo7648a(n60Var);
            abstractC3053yn.f19856d = n60Var.f10988b;
            abstractC3053yn.f19857e = System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            n60 n60Var2 = abstractC3053yn.f19878z;
            if (n60Var2 == null) {
                n60Var2 = new n60(8, null, null);
            }
            abstractC3053yn.f19867o.mo7648a(n60Var2);
            abstractC3053yn.f19856d = n60Var2.f10988b;
            abstractC3053yn.f19857e = System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            PendingIntent pendingIntent = obj instanceof PendingIntent ? (PendingIntent) obj : null;
            int i5 = message.arg2;
            abstractC3053yn.f19867o.mo7648a(new n60(i5, pendingIntent, null));
            abstractC3053yn.f19856d = i5;
            abstractC3053yn.f19857e = System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            abstractC3053yn.m11721w(5, null);
            InterfaceC2879un interfaceC2879un = abstractC3053yn.f19872t;
            if (interfaceC2879un != null) {
                interfaceC2879un.mo6872c(message.arg2);
            }
            abstractC3053yn.f19853a = message.arg2;
            abstractC3053yn.f19854b = System.currentTimeMillis();
            abstractC3053yn.m11720v(5, 1, null);
            return;
        }
        if (i4 == 2 && !abstractC3053yn.m11718r()) {
            f65 f65Var3 = (f65) message.obj;
            if (f65Var3 != null) {
                synchronized (f65Var3) {
                    f65Var3.f4852a = null;
                }
                AbstractC3053yn abstractC3053yn4 = f65Var3.f4854c;
                synchronized (abstractC3053yn4.f19869q) {
                    abstractC3053yn4.f19869q.remove(f65Var3);
                }
                return;
            }
            return;
        }
        int i6 = message.what;
        if (i6 != 2 && i6 != 1 && i6 != 7) {
            Log.wtf("GmsClient", vc4.m10663p(i6, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i6).length() + 34)), new Exception());
            return;
        }
        f65 f65Var4 = (f65) message.obj;
        synchronized (f65Var4) {
            try {
                bool = f65Var4.f4852a;
                if (f65Var4.f4853b) {
                    String string = f65Var4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC3053yn abstractC3053yn5 = f65Var4.f4857f;
            int i7 = f65Var4.f4855d;
            if (i7 != 0) {
                abstractC3053yn5.m11721w(1, null);
                Bundle bundle = f65Var4.f4856e;
                f65Var4.mo3561b(new n60(i7, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!f65Var4.mo3560a()) {
                abstractC3053yn5.m11721w(1, null);
                f65Var4.mo3561b(new n60(8, null, null));
            }
        }
        synchronized (f65Var4) {
            f65Var4.f4853b = true;
        }
        synchronized (f65Var4) {
            f65Var4.f4852a = null;
        }
        AbstractC3053yn abstractC3053yn6 = f65Var4.f4854c;
        synchronized (abstractC3053yn6.f19869q) {
            abstractC3053yn6.f19869q.remove(f65Var4);
        }
    }
}
