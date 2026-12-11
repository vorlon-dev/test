package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import p000.e25;
import p000.f25;
import p000.g25;
import p000.j25;
import p000.n25;
import p000.p15;
import p000.r15;
import p000.tx3;
import p000.z15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.aj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0551aj {

    /* JADX INFO: renamed from: a */
    final p15 f2526a;

    /* JADX INFO: renamed from: b */
    private final j25 f2527b;

    /* JADX INFO: renamed from: c */
    private final String f2528c;

    /* JADX INFO: renamed from: d */
    private final C0561at f2529d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0599k f2530e;

    public C0551aj(Context context, j25 j25Var, C0561at c0561at, InterfaceC0599k interfaceC0599k) {
        this.f2528c = context.getPackageName();
        this.f2527b = j25Var;
        this.f2529d = c0561at;
        this.f2530e = interfaceC0599k;
        j25 j25Var2 = r15.f14522a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled && r15.m9441a(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                this.f2526a = new p15(context, j25Var, "IntegrityService", C0552ak.f2531a, new n25() { // from class: com.google.android.play.core.integrity.ae
                    @Override // p000.n25
                    /* JADX INFO: renamed from: a */
                    public final Object mo2139a(IBinder iBinder) {
                        int i = f25.f4747r;
                        if (iBinder == null) {
                            return null;
                        }
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                        return iInterfaceQueryLocalInterface instanceof g25 ? (g25) iInterfaceQueryLocalInterface : new e25(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService", 0);
                    }
                });
                return;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Object[] objArr = new Object[0];
        j25Var.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", j25.m6231c(j25Var.f8130a, "Phonesky is not installed.", objArr));
        }
        this.f2526a = null;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m2144a(C0551aj c0551aj, byte[] bArr, Long l, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c0551aj.f2528c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z15(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(tx3.m10177b(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final Task m2149b(Activity activity, Bundle bundle) {
        if (this.f2526a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i = bundle.getInt("dialog.intent.type");
        this.f2527b.m6233b("requestAndShowDialog(%s, %s)", this.f2528c, Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2526a.m8719c(new C0548ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: c */
    public final Task m2150c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f2526a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            this.f2527b.m6233b("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f2526a.m8719c(new C0547af(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, e));
        }
    }
}
