package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import p000.qa0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfw {
    private final WebView zza;
    private final qa0 zzb;

    public zzfw(WebView webView, qa0 qa0Var) {
        this.zza = webView;
        this.zzb = qa0Var;
    }

    public final void zzb(String str, String... strArr) {
        ym4.m11704s(this.zzb, null, new zzfv((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3);
    }
}
