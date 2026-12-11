package p000;

import android.content.Context;
import android.view.View;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: m5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2509m5 extends yj2 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f10347l = 0;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2643p5 f10348m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2509m5(C2643p5 c2643p5, Context context, e84 e84Var, View view) {
        super(context, e84Var, view, false, C1261R.attr.actionOverflowMenuStyle, 0);
        this.f10348m = c2643p5;
        if ((e84Var.f4149B.f14822x & 32) != 32) {
            View view2 = c2643p5.f13160x;
            this.f19792e = view2 == null ? (View) c2643p5.f13159w : view2;
        }
        gr3 gr3Var = c2643p5.f13151L;
        this.f19795h = gr3Var;
        wj2 wj2Var = this.f19796i;
        if (wj2Var != null) {
            wj2Var.mo1268e(gr3Var);
        }
    }

    @Override // p000.yj2
    /* JADX INFO: renamed from: c */
    public final void mo7385c() {
        int i = this.f10347l;
        C2643p5 c2643p5 = this.f10348m;
        switch (i) {
            case 0:
                c2643p5.f13148I = null;
                super.mo7385c();
                break;
            default:
                kj2 kj2Var = c2643p5.f13154c;
                if (kj2Var != null) {
                    kj2Var.m6831c(true);
                }
                c2643p5.f13147H = null;
                super.mo7385c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2509m5(C2643p5 c2643p5, Context context, kj2 kj2Var, View view) {
        super(context, kj2Var, view, true, C1261R.attr.actionOverflowMenuStyle, 0);
        this.f10348m = c2643p5;
        this.f19793f = 8388613;
        gr3 gr3Var = c2643p5.f13151L;
        this.f19795h = gr3Var;
        wj2 wj2Var = this.f19796i;
        if (wj2Var != null) {
            wj2Var.mo1268e(gr3Var);
        }
    }
}
