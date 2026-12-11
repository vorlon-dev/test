package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rh2 extends ArrayAdapter {

    /* JADX INFO: renamed from: a */
    public ColorStateList f14752a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f14753b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sh2 f14754c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh2(sh2 sh2Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.f14754c = sh2Var;
        m9512a();
    }

    /* JADX INFO: renamed from: a */
    public final void m9512a() {
        ColorStateList colorStateList;
        sh2 sh2Var = this.f14754c;
        ColorStateList colorStateList2 = sh2Var.f15459y;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f14753b = colorStateList;
        if (sh2Var.f15458x != 0 && sh2Var.f15459y != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{n10.m7609b(sh2Var.f15459y.getColorForState(iArr3, 0), sh2Var.f15458x), n10.m7609b(sh2Var.f15459y.getColorForState(iArr2, 0), sh2Var.f15458x), sh2Var.f15458x});
        }
        this.f14752a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            sh2 sh2Var = this.f14754c;
            Drawable rippleDrawable = null;
            if (sh2Var.getText().toString().contentEquals(textView.getText()) && sh2Var.f15458x != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(sh2Var.f15458x);
                if (this.f14753b != null) {
                    colorDrawable.setTintList(this.f14752a);
                    rippleDrawable = new RippleDrawable(this.f14753b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = cs4.f3237a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
