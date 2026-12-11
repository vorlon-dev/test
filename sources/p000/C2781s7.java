package p000;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: s7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2781s7 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2948w7 f15217a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2824t7 f15218b;

    public C2781s7(C2824t7 c2824t7, C2948w7 c2948w7) {
        this.f15218b = c2824t7;
        this.f15217a = c2948w7;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C2824t7 c2824t7 = this.f15218b;
        DialogInterface.OnClickListener onClickListener = c2824t7.f15925n;
        C2948w7 c2948w7 = this.f15217a;
        onClickListener.onClick(c2948w7.f18101b, i);
        if (c2824t7.f15926o) {
            return;
        }
        c2948w7.f18101b.dismiss();
    }
}
