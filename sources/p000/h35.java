package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h35 implements r35, ee1 {

    /* JADX INFO: renamed from: a */
    public final Lock f6322a;

    /* JADX INFO: renamed from: b */
    public final Condition f6323b;

    /* JADX INFO: renamed from: c */
    public final Context f6324c;

    /* JADX INFO: renamed from: d */
    public final de1 f6325d;

    /* JADX INFO: renamed from: e */
    public final a35 f6326e;

    /* JADX INFO: renamed from: f */
    public final Map f6327f;

    /* JADX INFO: renamed from: s */
    public final kz0 f6329s;

    /* JADX INFO: renamed from: t */
    public final Map f6330t;

    /* JADX INFO: renamed from: u */
    public final gk5 f6331u;

    /* JADX INFO: renamed from: v */
    public volatile f35 f6332v;

    /* JADX INFO: renamed from: x */
    public int f6334x;

    /* JADX INFO: renamed from: y */
    public final c35 f6335y;

    /* JADX INFO: renamed from: z */
    public final q35 f6336z;

    /* JADX INFO: renamed from: r */
    public final HashMap f6328r = new HashMap();

    /* JADX INFO: renamed from: w */
    public n60 f6333w = null;

    public h35(Context context, c35 c35Var, Lock lock, Looper looper, de1 de1Var, C1478ge c1478ge, kz0 kz0Var, C1478ge c1478ge2, gk5 gk5Var, ArrayList arrayList, q35 q35Var) {
        this.f6324c = context;
        this.f6322a = lock;
        this.f6325d = de1Var;
        this.f6327f = c1478ge;
        this.f6329s = kz0Var;
        this.f6330t = c1478ge2;
        this.f6331u = gk5Var;
        this.f6335y = c35Var;
        this.f6336z = q35Var;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((w45) arrayList.get(i)).f18062c = this;
        }
        this.f6326e = new a35(this, looper, 1);
        this.f6323b = lock.newCondition();
        this.f6332v = new kl5(this, 27);
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: a */
    public final void mo4408a() {
        this.f6332v.mo3519a();
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: b */
    public final o55 mo4409b(o55 o55Var) {
        o55Var.m2041h();
        return this.f6332v.mo3520b(o55Var);
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: c */
    public final void mo3371c(int i) {
        this.f6322a.lock();
        try {
            this.f6332v.mo3524p(i);
        } finally {
            this.f6322a.unlock();
        }
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: d */
    public final void mo4410d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        h65 h65Var;
        printWriter.append((CharSequence) str).append("mState=").println(this.f6332v);
        for (C2826t9 c2826t9 : this.f6330t.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) c2826t9.f15954c).println(ServerSentEventKt.COLON);
            od1 od1Var = (od1) this.f6327f.get(c2826t9.f15953b);
            lh0.m7228k(od1Var);
            String strConcat = str.concat("  ");
            od1 od1Var2 = od1Var;
            synchronized (od1Var2.f19864l) {
                i = od1Var2.f19871s;
                iInterface = od1Var2.f19868p;
            }
            synchronized (od1Var2.f19865m) {
                h65Var = od1Var2.f19866n;
            }
            printWriter.append((CharSequence) strConcat).append("mConnectState=");
            if (i == 1) {
                printWriter.print("DISCONNECTED");
            } else if (i == 2) {
                printWriter.print("REMOTE_CONNECTING");
            } else if (i == 3) {
                printWriter.print("LOCAL_CONNECTING");
            } else if (i == 4) {
                printWriter.print("CONNECTED");
            } else if (i != 5) {
                printWriter.print("UNKNOWN");
            } else {
                printWriter.print("DISCONNECTING");
            }
            printWriter.append(" mService=");
            if (iInterface == null) {
                printWriter.append("null");
            } else {
                printWriter.append((CharSequence) od1Var2.mo3294n()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
            }
            printWriter.append(" mServiceBroker=");
            if (h65Var == null) {
                printWriter.println("null");
            } else {
                printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(h65Var.f6394a)));
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
            if (od1Var2.f19855c > 0) {
                PrintWriter printWriterAppend = printWriter.append((CharSequence) strConcat).append("lastConnectedTime=");
                long j = od1Var2.f19855c;
                String str2 = simpleDateFormat.format(new Date(j));
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 1 + String.valueOf(str2).length());
                sb.append(j);
                sb.append(ServerSentEventKt.SPACE);
                sb.append(str2);
                printWriterAppend.println(sb.toString());
            }
            if (od1Var2.f19854b > r12) {
                printWriter.append((CharSequence) strConcat).append("lastSuspendedCause=");
                int i2 = od1Var2.f19853a;
                if (i2 == 1) {
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                } else if (i2 == 2) {
                    printWriter.append("CAUSE_NETWORK_LOST");
                } else if (i2 != 3) {
                    printWriter.append((CharSequence) String.valueOf(i2));
                } else {
                    printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
                }
                PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
                long j2 = od1Var2.f19854b;
                String str3 = simpleDateFormat.format(new Date(j2));
                StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 1 + String.valueOf(str3).length());
                sb2.append(j2);
                sb2.append(ServerSentEventKt.SPACE);
                sb2.append(str3);
                printWriterAppend2.println(sb2.toString());
            }
            if (od1Var2.f19857e > 0) {
                printWriter.append((CharSequence) strConcat).append("lastFailedStatus=").append((CharSequence) nz1.m7918r(od1Var2.f19856d));
                PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
                long j3 = od1Var2.f19857e;
                String str4 = simpleDateFormat.format(new Date(j3));
                StringBuilder sb3 = new StringBuilder(String.valueOf(j3).length() + 1 + String.valueOf(str4).length());
                sb3.append(j3);
                sb3.append(ServerSentEventKt.SPACE);
                sb3.append(str4);
                printWriterAppend3.println(sb3.toString());
            }
        }
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: e */
    public final boolean mo4411e(j55 j55Var) {
        return false;
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: f */
    public final void mo4412f() {
        if (this.f6332v.mo3522k()) {
            this.f6328r.clear();
        }
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: g */
    public final n60 mo4413g() {
        mo4408a();
        while (this.f6332v instanceof z25) {
            try {
                this.f6323b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new n60(15, null, null);
            }
        }
        if (this.f6332v instanceof t25) {
            return n60.f10986f;
        }
        n60 n60Var = this.f6333w;
        return n60Var != null ? n60Var : new n60(13, null, null);
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: i */
    public final boolean mo4415i() {
        return this.f6332v instanceof t25;
    }

    /* JADX INFO: renamed from: j */
    public final void m4416j(n60 n60Var) {
        this.f6322a.lock();
        try {
            this.f6333w = n60Var;
            this.f6332v = new kl5(this, 27);
            this.f6332v.mo3523l();
            this.f6323b.signalAll();
        } finally {
            this.f6322a.unlock();
        }
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: u */
    public final void mo3372u(Bundle bundle) {
        this.f6322a.lock();
        try {
            this.f6332v.mo3521d(bundle);
        } finally {
            this.f6322a.unlock();
        }
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: h */
    public final void mo4414h() {
    }
}
