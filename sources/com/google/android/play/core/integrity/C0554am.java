package com.google.android.play.core.integrity;

import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.am */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0554am extends IntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a */
    private String f2536a;

    /* JADX INFO: renamed from: b */
    private Long f2537b;

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String str = this.f2536a;
        C0555an c0555an = null;
        if (str != null) {
            return new C0556ao(str, this.f2537b, c0555an, c0555an);
        }
        C0522cg.m1953m("Missing required properties: nonce");
        return null;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long j) {
        this.f2537b = Long.valueOf(j);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String str) {
        if (str != null) {
            this.f2536a = str;
            return this;
        }
        C0522cg.m1954n("Null nonce");
        return null;
    }
}
