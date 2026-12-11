package p000;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: nc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2559nc extends C2516mc {
    @Override // p000.C2516mc, p000.AbstractC2600oc
    /* JADX INFO: renamed from: a */
    public void mo7450a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // p000.AbstractC2600oc
    /* JADX INFO: renamed from: b */
    public boolean mo7716b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
