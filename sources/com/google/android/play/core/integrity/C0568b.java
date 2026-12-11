package com.google.android.play.core.integrity;

import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0568b extends AbstractC0585bq {

    /* JADX INFO: renamed from: a */
    private String f2559a;

    /* JADX INFO: renamed from: b */
    private AbstractC0615y f2560b;

    @Override // com.google.android.play.core.integrity.AbstractC0585bq
    /* JADX INFO: renamed from: a */
    public final AbstractC0585bq mo2159a(AbstractC0615y abstractC0615y) {
        this.f2560b = abstractC0615y;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0585bq
    /* JADX INFO: renamed from: b */
    public final AbstractC0585bq mo2160b(String str) {
        if (str != null) {
            this.f2559a = str;
            return this;
        }
        C0522cg.m1954n("Null token");
        return null;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0585bq
    /* JADX INFO: renamed from: c */
    public final C0586br mo2161c() {
        AbstractC0615y abstractC0615y;
        String str = this.f2559a;
        if (str != null && (abstractC0615y = this.f2560b) != null) {
            return new C0586br(str, abstractC0615y);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f2559a == null) {
            sb.append(" token");
        }
        if (this.f2560b == null) {
            sb.append(" integrityDialogWrapper");
        }
        C0522cg.m1953m("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
