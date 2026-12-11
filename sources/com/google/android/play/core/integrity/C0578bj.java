package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0578bj extends AbstractC0615y {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC0579bk f2582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0578bj(BinderC0579bk binderC0579bk, String str, long j) {
        super(str, j);
        this.f2582a = binderC0579bk;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0615y
    /* JADX INFO: renamed from: b */
    public final Task mo2142b(Activity activity, Bundle bundle) {
        bundle.putLong("cloud.prj", this.f2582a.f2585e);
        return this.f2582a.f2583c.m2176c(activity, bundle);
    }
}
