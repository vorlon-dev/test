package com.google.android.play.core.integrity;

import android.os.Bundle;
import p000.C2865u9;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0598j implements InterfaceC0599k {
    @Override // com.google.android.play.core.integrity.InterfaceC0599k
    /* JADX INFO: renamed from: a */
    public final C2865u9 mo2181a(Bundle bundle) {
        int i = bundle.getInt("error");
        if (i == 0) {
            return null;
        }
        return new StandardIntegrityException(i, null);
    }
}
