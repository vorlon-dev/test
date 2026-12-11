package com.google.android.play.core.integrity;

import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0590c extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a */
    private long f2607a;

    /* JADX INFO: renamed from: b */
    private byte f2608b;

    /* JADX INFO: renamed from: a */
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder m2180a(int i) {
        this.f2608b = (byte) (this.f2608b | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest build() {
        C0592d c0592d = null;
        if (this.f2608b == 3) {
            return new C0593e(this.f2607a, 0, c0592d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f2608b & 1) == 0) {
            sb.append(" cloudProjectNumber");
        }
        if ((this.f2608b & 2) == 0) {
            sb.append(" webViewRequestMode");
        }
        C0522cg.m1953m("Missing required properties:".concat(sb.toString()));
        return null;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder setCloudProjectNumber(long j) {
        this.f2607a = j;
        this.f2608b = (byte) (this.f2608b | 1);
        return this;
    }
}
