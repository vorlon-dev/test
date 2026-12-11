package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import p000.a25;
import p000.b25;
import p000.c25;
import p000.j25;
import p000.n25;
import p000.p15;
import p000.tx3;
import p000.z15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0582bn {

    /* JADX INFO: renamed from: a */
    final p15 f2589a;

    /* JADX INFO: renamed from: b */
    private final j25 f2590b;

    /* JADX INFO: renamed from: c */
    private final String f2591c;

    /* JADX INFO: renamed from: d */
    private final TaskCompletionSource f2592d;

    /* JADX INFO: renamed from: e */
    private final C0561at f2593e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0599k f2594f;

    public C0582bn(Context context, j25 j25Var, C0561at c0561at, InterfaceC0599k interfaceC0599k) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2592d = taskCompletionSource;
        this.f2591c = context.getPackageName();
        this.f2590b = j25Var;
        this.f2593e = c0561at;
        this.f2594f = interfaceC0599k;
        p15 p15Var = new p15(context, j25Var, "ExpressIntegrityService", C0583bo.f2595a, new n25() { // from class: com.google.android.play.core.integrity.bd
            @Override // p000.n25
            /* JADX INFO: renamed from: a */
            public final Object mo2139a(IBinder iBinder) {
                int i = b25.f1268r;
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                return iInterfaceQueryLocalInterface instanceof c25 ? (c25) iInterfaceQueryLocalInterface : new a25(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService", 0);
            }
        });
        this.f2589a = p15Var;
        p15Var.m8718a().post(new C0573be(this, taskCompletionSource, context));
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m2168a(C0582bn c0582bn, String str, long j, long j2, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c0582bn.f2591c);
        bundle.putLong("cloud.prj", j);
        bundle.putString("nonce", str);
        bundle.putLong("warm.up.sid", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z15(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(tx3.m10177b(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m2169b(C0582bn c0582bn, long j, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c0582bn.f2591c);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z15(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(tx3.m10177b(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ boolean m2175k(C0582bn c0582bn) {
        return c0582bn.f2592d.getTask().isSuccessful() && ((Integer) c0582bn.f2592d.getTask().getResult()).intValue() == 0;
    }

    /* JADX INFO: renamed from: c */
    public final Task m2176c(Activity activity, Bundle bundle) {
        int i = bundle.getInt("dialog.intent.type");
        this.f2590b.m6233b("requestAndShowDialog(%s)", Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2589a.m8719c(new C0576bh(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: d */
    public final Task m2177d(String str, long j, long j2, int i) {
        this.f2590b.m6233b("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2589a.m8719c(new C0575bg(this, taskCompletionSource, 0, str, j, j2, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: e */
    public final Task m2178e(long j, int i) {
        this.f2590b.m6233b("warmUpIntegrityToken(%s)", Long.valueOf(j));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2589a.m8719c(new C0574bf(this, taskCompletionSource, 0, j, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
