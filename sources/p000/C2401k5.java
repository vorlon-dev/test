package p000;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: renamed from: k5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2401k5 extends b61 {

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ int f8948y = 0;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ View f8949z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2401k5(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f8949z = actionMenuItemView;
    }

    @Override // p000.b61
    /* JADX INFO: renamed from: b */
    public final h24 mo1334b() {
        C2509m5 c2509m5;
        int i = this.f8948y;
        View view = this.f8949z;
        switch (i) {
            case 0:
                AbstractC2448l5 abstractC2448l5 = ((ActionMenuItemView) view).f456B;
                if (abstractC2448l5 == null || (c2509m5 = ((C2550n5) abstractC2448l5).f10974a.f13148I) == null) {
                    return null;
                }
                return c2509m5.m11632a();
            default:
                C2509m5 c2509m6 = ((C2591o5) view).f11599d.f13147H;
                if (c2509m6 == null) {
                    return null;
                }
                return c2509m6.m11632a();
        }
    }

    @Override // p000.b61
    /* JADX INFO: renamed from: c */
    public final boolean mo1335c() {
        h24 h24VarMo1334b;
        int i = this.f8948y;
        View view = this.f8949z;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                jj2 jj2Var = actionMenuItemView.f465z;
                return jj2Var != null && jj2Var.mo439b(actionMenuItemView.f462w) && (h24VarMo1334b = mo1334b()) != null && h24VarMo1334b.mo1265a();
            default:
                ((C2591o5) view).f11599d.m8739l();
                return true;
        }
    }

    @Override // p000.b61
    /* JADX INFO: renamed from: d */
    public boolean mo1336d() {
        switch (this.f8948y) {
            case 1:
                C2643p5 c2643p5 = ((C2591o5) this.f8949z).f11599d;
                if (c2643p5.f13149J != null) {
                    return false;
                }
                c2643p5.m8737j();
                return true;
            default:
                return super.mo1336d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2401k5(C2591o5 c2591o5, C2591o5 c2591o6) {
        super(c2591o6);
        this.f8949z = c2591o5;
    }
}
