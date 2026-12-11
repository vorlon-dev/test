package p000;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: s2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2775s2 extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f15135a;

    /* JADX INFO: renamed from: b */
    public final C0457b3 f15136b;

    /* JADX INFO: renamed from: c */
    public final int f15137c;

    public C2775s2(int i, C0457b3 c0457b3, int i2) {
        this.f15135a = i;
        this.f15136b = c0457b3;
        this.f15137c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f15135a);
        this.f15136b.f1274a.performAction(this.f15137c, bundle);
    }
}
