package p000;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u96 implements i76, InterfaceC2870ue {

    /* JADX INFO: renamed from: f */
    public static u96 f16846f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16847a;

    /* JADX INFO: renamed from: b */
    public int f16848b;

    /* JADX INFO: renamed from: c */
    public final Object f16849c;

    /* JADX INFO: renamed from: d */
    public final Object f16850d;

    /* JADX INFO: renamed from: e */
    public Object f16851e;

    public u96(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        byte b = 3;
        this.f16847a = 3;
        x65 x65Var = new x65(this);
        this.f16849c = x65Var;
        if (!vc4.m10650c(2)) {
            nl5.m7797e("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.f16850d = str;
        this.f16851e = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str.hashCode()) {
            case -1823053428:
                b = !str.equals("HMACSHA1") ? (byte) -1 : (byte) 0;
                break;
            case 392315023:
                b = !str.equals("HMACSHA224") ? (byte) -1 : (byte) 1;
                break;
            case 392315118:
                b = !str.equals("HMACSHA256") ? (byte) -1 : (byte) 2;
                break;
            case 392316170:
                if (!str.equals("HMACSHA384")) {
                    b = -1;
                }
                break;
            case 392317873:
                b = !str.equals("HMACSHA512") ? (byte) -1 : (byte) 4;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                this.f16848b = 20;
                break;
            case 1:
                this.f16848b = 28;
                break;
            case 2:
                this.f16848b = 32;
                break;
            case 3:
                this.f16848b = 48;
                break;
            case 4:
                this.f16848b = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        x65Var.get();
    }

    /* JADX INFO: renamed from: e */
    public static synchronized u96 m10342e(Context context) {
        try {
            if (f16846f == null) {
                f16846f = new u96(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new pr2("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16846f;
    }

    /* JADX INFO: renamed from: a */
    public void m10343a(boolean z, e73 e73Var, C2714qs c2714qs, boolean z2) {
        jd1.m6448t(c2714qs, "source");
        int iMin = Math.min(e73Var.f4135c, ((e73) e73Var.f4139g.f16851e).f4135c);
        C2714qs c2714qs2 = e73Var.f4133a;
        boolean z3 = c2714qs2.f14365b > 0;
        int i = (int) c2714qs.f14365b;
        if (z3 || iMin < i) {
            if (!z3 && iMin > 0) {
                e73Var.m3326b(iMin, c2714qs, false);
            }
            c2714qs2.mo3071v((int) c2714qs.f14365b, c2714qs);
            e73Var.f4138f = z | e73Var.f4138f;
        } else {
            e73Var.m3326b(i, c2714qs, z);
        }
        if (z2) {
            try {
                ((tt0) this.f16850d).flush();
            } catch (IOException e) {
                qg1.m9205m(e);
            }
        }
    }

    @Override // p000.i76
    /* JADX INFO: renamed from: b */
    public byte[] mo4837b(int i, byte[] bArr) throws InvalidAlgorithmParameterException {
        x65 x65Var = (x65) this.f16849c;
        if (i > this.f16848b) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) x65Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) x65Var.get()).doFinal(), i);
    }

    /* JADX INFO: renamed from: c */
    public void m10344c(e73 e73Var, int i) {
        if (e73Var == null) {
            ((e73) this.f16851e).m3325a(i);
            m10345d();
            return;
        }
        e73Var.m3325a(i);
        xc2 xc2Var = new xc2();
        e73Var.m3327c(Math.min(e73Var.f4135c, ((e73) e73Var.f4139g.f16851e).f4135c), xc2Var);
        if (xc2Var.f18893b > 0) {
            try {
                ((tt0) this.f16850d).flush();
            } catch (IOException e) {
                qg1.m9205m(e);
            }
        }
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        u46 u46Var = (u46) this.f16849c;
        o85 o85Var = (o85) this.f16850d;
        int i = this.f16848b;
        ArrayList arrayList = (ArrayList) this.f16851e;
        ListenableFuture listenableFutureM10626d = va1.m10626d(o85Var);
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) va1.m10624b((Future) arrayList.get(i2))).booleanValue()) {
                if (((List) u46Var.f16767b).get(i2) != null) {
                    xh2.m11303i();
                    return null;
                }
                qz5 qz5Var = new qz5(1);
                int i3 = ad6.f221a;
                listenableFutureM10626d = va1.m10629g(listenableFutureM10626d, new u46(4, fb6.m3591a(), qz5Var), vm0.f17763a);
            }
        }
        return listenableFutureM10626d;
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public void m10345d() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f16849c
            k23 r0 = (p000.k23) r0
            e73[] r1 = r0.m6664j()
            java.util.List r2 = java.util.Arrays.asList(r1)
            java.util.Collections.shuffle(r2)
            java.lang.Object r2 = r13.f16851e
            e73 r2 = (p000.e73) r2
            int r2 = r2.f4135c
            int r3 = r1.length
        L16:
            r4 = 0
            if (r3 <= 0) goto L6a
            if (r2 <= 0) goto L6a
            float r5 = (float) r2
            float r6 = (float) r3
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            r6 = r4
            r7 = r6
        L26:
            if (r7 >= r3) goto L68
            if (r2 <= 0) goto L68
            r8 = r1[r7]
            int r9 = r8.f4135c
            qs r10 = r8.f4133a
            long r11 = r10.f14365b
            int r11 = (int) r11
            int r9 = java.lang.Math.min(r9, r11)
            int r9 = java.lang.Math.max(r4, r9)
            int r11 = r8.f4136d
            int r9 = r9 - r11
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.min(r2, r9)
            if (r9 <= 0) goto L4e
            int r11 = r8.f4136d
            int r11 = r11 + r9
            r8.f4136d = r11
            int r2 = r2 - r9
        L4e:
            int r9 = r8.f4135c
            long r10 = r10.f14365b
            int r10 = (int) r10
            int r9 = java.lang.Math.min(r9, r10)
            int r9 = java.lang.Math.max(r4, r9)
            int r10 = r8.f4136d
            int r9 = r9 - r10
            if (r9 <= 0) goto L65
            int r9 = r6 + 1
            r1[r6] = r8
            r6 = r9
        L65:
            int r7 = r7 + 1
            goto L26
        L68:
            r3 = r6
            goto L16
        L6a:
            xc2 r1 = new xc2
            r1.<init>()
            e73[] r0 = r0.m6664j()
            int r2 = r0.length
            r3 = r4
        L75:
            if (r3 >= r2) goto L83
            r5 = r0[r3]
            int r6 = r5.f4136d
            r5.m3327c(r6, r1)
            r5.f4136d = r4
            int r3 = r3 + 1
            goto L75
        L83:
            int r0 = r1.f18893b
            if (r0 <= 0) goto L93
            java.lang.Object r13 = r13.f16850d     // Catch: java.io.IOException -> L8f
            tt0 r13 = (p000.tt0) r13     // Catch: java.io.IOException -> L8f
            r13.flush()     // Catch: java.io.IOException -> L8f
            return
        L8f:
            r13 = move-exception
            p000.qg1.m9205m(r13)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.u96.m10345d():void");
    }

    /* JADX INFO: renamed from: f */
    public synchronized Task m10346f(v56 v56Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(v56Var.toString()));
            }
            if (!((s36) this.f16851e).m9734a(v56Var)) {
                s36 s36Var = new s36(this);
                this.f16851e = s36Var;
                s36Var.m9734a(v56Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return v56Var.f17478b.getTask();
    }

    public String toString() {
        switch (this.f16847a) {
            case 1:
                StringBuilder sb = new StringBuilder("{");
                for (int i = 0; i < this.f16848b; i++) {
                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append(((int[]) this.f16850d)[i]);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public u96(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f16847a = 0;
        this.f16851e = new s36(this);
        this.f16848b = 1;
        this.f16850d = scheduledExecutorService;
        this.f16849c = context.getApplicationContext();
    }

    public /* synthetic */ u96(u46 u46Var, o85 o85Var, int i, ArrayList arrayList) {
        this.f16847a = 4;
        this.f16849c = u46Var;
        this.f16850d = o85Var;
        this.f16848b = i;
        this.f16851e = arrayList;
    }

    public u96(int i) {
        this.f16847a = 1;
        this.f16851e = new int[i];
        this.f16850d = new int[i];
        this.f16849c = new cf2[i];
    }

    public u96(k23 k23Var, tt0 tt0Var) {
        this.f16847a = 2;
        this.f16849c = k23Var;
        this.f16850d = tt0Var;
        this.f16848b = 65535;
        this.f16851e = new e73(this, 0, 65535, null);
    }
}
