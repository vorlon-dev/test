package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l82 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p82 f9726b;

    public /* synthetic */ l82(p82 p82Var, int i) {
        this.f9725a = i;
        this.f9726b = p82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9725a;
        p82 p82Var = this.f9726b;
        switch (i) {
            case 0:
                vo0 vo0Var = p82Var.f13240c;
                if (vo0Var != null) {
                    vo0Var.setListSelectionHidden(true);
                    vo0Var.requestLayout();
                }
                break;
            default:
                vo0 vo0Var2 = p82Var.f13240c;
                if (vo0Var2 != null && vo0Var2.isAttachedToWindow() && p82Var.f13240c.getCount() > p82Var.f13240c.getChildCount() && p82Var.f13240c.getChildCount() <= p82Var.f13224B) {
                    p82Var.f13237O.setInputMethodMode(2);
                    p82Var.show();
                    break;
                }
                break;
        }
    }
}
