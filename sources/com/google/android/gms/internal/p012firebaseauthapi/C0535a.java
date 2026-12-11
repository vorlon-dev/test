package com.google.android.gms.internal.p012firebaseauthapi;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import androidx.media3.common.C0104C;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p000.InterfaceC2596o9;
import p000.ae1;
import p000.ba0;
import p000.by0;
import p000.cy4;
import p000.eo3;
import p000.jk4;
import p000.lh0;
import p000.n32;
import p000.nc4;
import p000.s06;
import p000.sw0;
import p000.va5;
import p000.vc5;
import p000.wa3;
import p000.ym4;
import p000.zc2;

/* JADX INFO: renamed from: com.google.android.gms.internal.firebase-auth-api.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0535a {

    /* JADX INFO: renamed from: d */
    public static final Pattern f2443d = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)");

    /* JADX INFO: renamed from: e */
    public static final zc2 f2444e = new zc2("FirebaseAuth", "SmsRetrieverHelper");

    /* JADX INFO: renamed from: a */
    public final Context f2445a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f2446b;

    /* JADX INFO: renamed from: c */
    public final HashMap f2447c = new HashMap();

    public C0535a(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f2445a = context;
        this.f2446b = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public static String m2042a(String str, String str2) {
        zc2 zc2Var = f2444e;
        String strM1375n = ba0.m1375n(str, ServerSentEventKt.SPACE, str2);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(strM1375n.getBytes(StandardCharsets.UTF_8));
            String strSubstring = Base64.encodeToString(Arrays.copyOf(messageDigest.digest(), 9), 3).substring(0, 11);
            zc2Var.m11949a("Package: " + str + " -- Hash: " + strSubstring, new Object[0]);
            return strSubstring;
        } catch (NoSuchAlgorithmException e) {
            zc2Var.m11951c(n32.m7632h("NoSuchAlgorithm: ", e.getMessage()), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2043d(C0535a c0535a, String str) {
        vc5 vc5Var = (vc5) c0535a.f2447c.get(str);
        if (vc5Var != null) {
            ArrayList arrayList = vc5Var.f17584b;
            if (lh0.m7219T(vc5Var.f17586d) || lh0.m7219T(vc5Var.f17587e) || arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((va5) it.next()).mo7403k(wa3.m10965l(vc5Var.f17586d, vc5Var.f17587e));
            }
            vc5Var.f17590h = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2044b(String str, va5 va5Var, long j, boolean z) {
        vc5 vc5Var = new vc5(j, z);
        HashMap map = this.f2447c;
        map.put(str, vc5Var);
        m2047f(va5Var, str);
        vc5 vc5Var2 = (vc5) map.get(str);
        long j2 = vc5Var2.f17583a;
        zc2 zc2Var = f2444e;
        if (j2 <= 0) {
            zc2Var.m11954f("Timeout of 0 specified; SmsRetriever will not start.", new Object[0]);
            return;
        }
        eo3 eo3Var = new eo3(17);
        eo3Var.f4498b = this;
        eo3Var.f4499c = str;
        vc5Var2.f17588f = this.f2446b.schedule(eo3Var, j2, TimeUnit.SECONDS);
        if (!vc5Var2.f17585c) {
            zc2Var.m11954f("SMS auto-retrieval unavailable; SmsRetriever will not start.", new Object[0]);
            return;
        }
        zzagp zzagpVar = new zzagp(this, str);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        ym4.m11668A(this.f2445a.getApplicationContext(), zzagpVar, intentFilter);
        by0 by0Var = new by0(this.f2445a, null, by0.f1855o, InterfaceC2596o9.f11668g, ae1.f230c);
        nc4 nc4VarM7717b = nc4.m7717b();
        nc4VarM7717b.f11100d = new s06(by0Var);
        nc4VarM7717b.f11097a = new sw0[]{ym4.f19843c};
        nc4VarM7717b.f11099c = 1567;
        by0Var.m1432b(1, nc4VarM7717b.m7718a()).addOnFailureListener(new jk4(7));
    }

    /* JADX INFO: renamed from: c */
    public final String m2045c() {
        zc2 zc2Var = f2444e;
        Context context = this.f2445a;
        try {
            String packageName = context.getPackageName();
            String strM2042a = m2042a(packageName, (Build.VERSION.SDK_INT < 28 ? cy4.m2831a(context).m11532b(64, packageName).signatures : cy4.m2831a(context).m11532b(C0104C.BUFFER_FLAG_FIRST_SAMPLE, packageName).signingInfo.getApkContentsSigners())[0].toCharsString());
            if (strM2042a != null) {
                return strM2042a;
            }
            zc2Var.m11951c("Hash generation failed.", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            zc2Var.m11951c("Unable to find package to obtain hash.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2046e(String str) {
        HashMap map = this.f2447c;
        vc5 vc5Var = (vc5) map.get(str);
        if (vc5Var == null) {
            return;
        }
        ScheduledFuture scheduledFuture = vc5Var.f17588f;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            vc5Var.f17588f.cancel(false);
        }
        vc5Var.f17584b.clear();
        map.remove(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m2047f(va5 va5Var, String str) {
        vc5 vc5Var = (vc5) this.f2447c.get(str);
        if (vc5Var == null) {
            return;
        }
        vc5Var.f17584b.add(va5Var);
        if (vc5Var.f17589g) {
            va5Var.zzb(vc5Var.f17586d);
        }
        if (vc5Var.f17590h) {
            va5Var.mo7403k(wa3.m10965l(vc5Var.f17586d, vc5Var.f17587e));
        }
        if (vc5Var.f17591i) {
            va5Var.mo12283zza(vc5Var.f17586d);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2048g(String str) {
        vc5 vc5Var = (vc5) this.f2447c.get(str);
        if (vc5Var == null || vc5Var.f17590h || lh0.m7219T(vc5Var.f17586d)) {
            return;
        }
        f2444e.m11954f("Timed out waiting for SMS.", new Object[0]);
        Iterator it = vc5Var.f17584b.iterator();
        while (it.hasNext()) {
            ((va5) it.next()).mo12283zza(vc5Var.f17586d);
        }
        vc5Var.f17591i = true;
    }
}
