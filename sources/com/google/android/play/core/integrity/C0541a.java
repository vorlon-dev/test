package com.google.android.play.core.integrity;

import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0541a extends AbstractC0557ap {

    /* JADX INFO: renamed from: a */
    private String f2506a;

    /* JADX INFO: renamed from: b */
    private AbstractC0615y f2507b;

    @Override // com.google.android.play.core.integrity.AbstractC0557ap
    /* JADX INFO: renamed from: a */
    public final AbstractC0557ap mo2134a(AbstractC0615y abstractC0615y) {
        this.f2507b = abstractC0615y;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0557ap
    /* JADX INFO: renamed from: b */
    public final AbstractC0557ap mo2135b(String str) {
        this.f2506a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC0557ap
    /* JADX INFO: renamed from: c */
    public final C0558aq mo2136c() {
        AbstractC0615y abstractC0615y;
        String str = this.f2506a;
        if (str != null && (abstractC0615y = this.f2507b) != null) {
            return new C0558aq(str, abstractC0615y);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f2506a == null) {
            sb.append(" token");
        }
        if (this.f2507b == null) {
            sb.append(" integrityDialogWrapper");
        }
        C0522cg.m1953m("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
