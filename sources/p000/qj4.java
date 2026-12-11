package p000;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RunnableC0831b;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qj4 {

    /* JADX INFO: renamed from: a */
    public final Context f14194a;

    /* JADX INFO: renamed from: b */
    public final x70 f14195b;

    /* JADX INFO: renamed from: c */
    public final jf4 f14196c;

    /* JADX INFO: renamed from: e */
    public final ScheduledThreadPoolExecutor f14198e;

    /* JADX INFO: renamed from: g */
    public final oj4 f14200g;

    /* JADX INFO: renamed from: d */
    public final C1478ge f14197d = new C1478ge(0);

    /* JADX INFO: renamed from: f */
    public boolean f14199f = false;

    public qj4(x70 x70Var, oj4 oj4Var, jf4 jf4Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f14195b = x70Var;
        this.f14200g = oj4Var;
        this.f14196c = jf4Var;
        this.f14194a = context;
        this.f14198e = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9226a(boolean z) {
        this.f14199f = z;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d9 A[Catch: IOException -> 0x008b, TryCatch #4 {IOException -> 0x008b, blocks: (B:15:0x002e, B:32:0x00d9, B:34:0x00e1, B:20:0x0040, B:22:0x0048, B:24:0x0078, B:27:0x008e, B:29:0x0096, B:31:0x00c6), top: B:89:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1 A[Catch: IOException -> 0x008b, TRY_LEAVE, TryCatch #4 {IOException -> 0x008b, blocks: (B:15:0x002e, B:32:0x00d9, B:34:0x00e1, B:20:0x0040, B:22:0x0048, B:24:0x0078, B:27:0x008e, B:29:0x0096, B:31:0x00c6), top: B:89:0x002e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00e1, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public final boolean m9227b() throws IOException {
        nj4 nj4VarM8150a;
        while (true) {
            synchronized (this) {
                try {
                    nj4VarM8150a = this.f14200g.m8150a();
                    if (nj4VarM8150a == null) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            jf4 jf4Var = this.f14196c;
            try {
                String str = nj4VarM8150a.f11200b;
                String str2 = nj4VarM8150a.f11199a;
                int iHashCode = str.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str.equals("U")) {
                        l11 l11Var = (l11) ((m11) jf4Var.f8403b);
                        String str3 = ((C2419kl) jf4.m6473c(l11Var.m7029e())).f9322a;
                        ((FirebaseMessaging) jf4Var.f8405d).m2563a(false);
                        jf4Var.m6482j(str2, str3, (String) jf4.m6473c(l11Var.m7028c()), "unsubscribe");
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + nj4VarM8150a + ".");
                    }
                } else if (str.equals("S")) {
                    l11 l11Var2 = (l11) ((m11) jf4Var.f8403b);
                    String str4 = ((C2419kl) jf4.m6473c(l11Var2.m7029e())).f9322a;
                    ((FirebaseMessaging) jf4Var.f8405d).m2563a(false);
                    jf4Var.m6482j(str2, str4, (String) jf4.m6473c(l11Var2.m7028c()), "subscribe");
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Unknown topic operation" + nj4VarM8150a + ".");
                }
                oj4 oj4Var = this.f14200g;
                synchronized (oj4Var) {
                    w92 w92Var = oj4Var.f11875a;
                    String str5 = nj4VarM8150a.f11201c;
                    synchronized (((ArrayDeque) w92Var.f18168e)) {
                        if (((ArrayDeque) w92Var.f18168e).remove(str5)) {
                            ((ScheduledThreadPoolExecutor) w92Var.f18169f).execute(new vl2(w92Var, 11));
                        }
                    }
                }
                synchronized (this.f14197d) {
                    try {
                        String str6 = nj4VarM8150a.f11201c;
                        if (this.f14197d.containsKey(str6)) {
                            ArrayDeque arrayDeque = (ArrayDeque) this.f14197d.get(str6);
                            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                            if (taskCompletionSource != null) {
                                taskCompletionSource.setResult(null);
                            }
                            if (arrayDeque.isEmpty()) {
                                this.f14197d.remove(str6);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IOException e) {
                if ("SERVICE_NOT_AVAILABLE".equals(e.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e.getMessage())) {
                    Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
                } else {
                    if (e.getMessage() != null) {
                        throw e;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                }
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m9228c(long j) {
        this.f14198e.schedule(new RunnableC0831b(this, this.f14194a, this.f14195b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        m9226a(true);
    }
}
