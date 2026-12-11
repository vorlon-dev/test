package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;
import p000.k25;
import p000.q15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0581bm extends k25 {

    /* JADX INFO: renamed from: f */
    final /* synthetic */ C0582bn f2588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0581bm(C0582bn c0582bn, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f2588f = c0582bn;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: a */
    public final void mo2140a(Exception exc) {
        if (!(exc instanceof q15)) {
            super.mo2140a(exc);
        } else if (C0582bn.m2175k(this.f2588f)) {
            super.mo2140a(new StandardIntegrityException(-2, exc));
        } else {
            super.mo2140a(new StandardIntegrityException(-9, exc));
        }
    }
}
