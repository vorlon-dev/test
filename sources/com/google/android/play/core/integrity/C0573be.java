package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.j25;
import p000.k25;
import p000.r15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.be */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0573be extends k25 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Context f2565a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0582bn f2566b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0573be(C0582bn c0582bn, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f2566b = c0582bn;
        this.f2565a = context;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        int i;
        Context context = this.f2565a;
        TaskCompletionSource taskCompletionSource = this.f2566b.f2592d;
        j25 j25Var = r15.f14522a;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            i = (applicationInfo != null && applicationInfo.enabled && r15.m9441a(packageInfo.signatures)) ? packageInfo.versionCode : 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        taskCompletionSource.trySetResult(Integer.valueOf(i));
    }
}
