package p000;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: renamed from: sb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC2785sb implements InterfaceC3040yb, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public DialogInterfaceC3036y7 f15314a;

    /* JADX INFO: renamed from: b */
    public C2828tb f15315b;

    /* JADX INFO: renamed from: c */
    public CharSequence f15316c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3085zb f15317d;

    public DialogInterfaceOnClickListenerC2785sb(C3085zb c3085zb) {
        this.f15317d = c3085zb;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: a */
    public final boolean mo9788a() {
        DialogInterfaceC3036y7 dialogInterfaceC3036y7 = this.f15314a;
        if (dialogInterfaceC3036y7 != null) {
            return dialogInterfaceC3036y7.isShowing();
        }
        return false;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: b */
    public final int mo9789b() {
        return 0;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: c */
    public final void mo9790c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: d */
    public final CharSequence mo9791d() {
        return this.f15316c;
    }

    @Override // p000.InterfaceC3040yb
    public final void dismiss() {
        DialogInterfaceC3036y7 dialogInterfaceC3036y7 = this.f15314a;
        if (dialogInterfaceC3036y7 != null) {
            dialogInterfaceC3036y7.dismiss();
            this.f15314a = null;
        }
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: f */
    public final Drawable mo9792f() {
        return null;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: g */
    public final void mo9793g(CharSequence charSequence) {
        this.f15316c = charSequence;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: i */
    public final void mo9794i(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: j */
    public final void mo9795j(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: k */
    public final void mo9796k(int i, int i2) {
        if (this.f15315b == null) {
            return;
        }
        C3085zb c3085zb = this.f15317d;
        C2990x7 c2990x7 = new C2990x7(c3085zb.getPopupContext());
        C2824t7 c2824t7 = (C2824t7) c2990x7.f18755c;
        CharSequence charSequence = this.f15316c;
        if (charSequence != null) {
            c2824t7.f15915d = charSequence;
        }
        C2828tb c2828tb = this.f15315b;
        int selectedItemPosition = c3085zb.getSelectedItemPosition();
        c2824t7.f15924m = c2828tb;
        c2824t7.f15925n = this;
        c2824t7.f15927p = selectedItemPosition;
        c2824t7.f15926o = true;
        DialogInterfaceC3036y7 dialogInterfaceC3036y7M11175c = c2990x7.m11175c();
        this.f15314a = dialogInterfaceC3036y7M11175c;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC3036y7M11175c.f19458f.f18105f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f15314a.show();
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: l */
    public final int mo9797l() {
        return 0;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: m */
    public final void mo8794m(ListAdapter listAdapter) {
        this.f15315b = (C2828tb) listAdapter;
    }

    @Override // p000.InterfaceC3040yb
    /* JADX INFO: renamed from: o */
    public final void mo9798o(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C3085zb c3085zb = this.f15317d;
        c3085zb.setSelection(i);
        if (c3085zb.getOnItemClickListener() != null) {
            c3085zb.performItemClick(null, i, this.f15315b.getItemId(i));
        }
        dismiss();
    }
}
