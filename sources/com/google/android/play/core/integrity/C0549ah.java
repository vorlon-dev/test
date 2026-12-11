package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ah */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0549ah extends AbstractC0615y {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC0550ai f2522a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0549ah(BinderC0550ai binderC0550ai, String str, long j) {
        super(str, j);
        this.f2522a = binderC0550ai;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0615y
    /* JADX INFO: renamed from: b */
    public final Task mo2142b(Activity activity, Bundle bundle) {
        return this.f2522a.f2523a.m2149b(activity, bundle);
    }
}
