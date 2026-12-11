package p000;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tj2 extends FrameLayout implements d10 {

    /* JADX INFO: renamed from: a */
    public final CollapsibleActionView f16144a;

    /* JADX WARN: Multi-variable type inference failed */
    public tj2(View view) {
        super(view.getContext());
        this.f16144a = (CollapsibleActionView) view;
        addView(view);
    }
}
