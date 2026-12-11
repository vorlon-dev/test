package p000;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class rm0 extends t61 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: A */
    public boolean f14876A;

    /* JADX INFO: renamed from: B */
    public boolean f14877B;

    /* JADX INFO: renamed from: C */
    public boolean f14878C;

    /* JADX INFO: renamed from: a */
    public final om0 f14879a;

    /* JADX INFO: renamed from: b */
    public final pm0 f14880b;

    /* JADX INFO: renamed from: c */
    public int f14881c;

    /* JADX INFO: renamed from: d */
    public int f14882d;

    /* JADX INFO: renamed from: e */
    public boolean f14883e;

    /* JADX INFO: renamed from: f */
    public boolean f14884f;

    /* JADX INFO: renamed from: v */
    public int f14885v;

    /* JADX INFO: renamed from: w */
    public boolean f14886w;

    /* JADX INFO: renamed from: x */
    public final gr3 f14887x;

    /* JADX INFO: renamed from: y */
    public Dialog f14888y;

    /* JADX INFO: renamed from: z */
    public boolean f14889z;

    public rm0() {
        new RunnableC0022af(this, 5);
        this.f14879a = new om0(this);
        this.f14880b = new pm0(this);
        this.f14881c = 0;
        this.f14882d = 0;
        this.f14883e = true;
        this.f14884f = true;
        this.f14885v = -1;
        this.f14887x = new gr3(this, 10);
        this.f14878C = false;
    }

    @Override // p000.t61
    public final a71 createFragmentContainer() {
        return new qm0(this, super.createFragmentContainer());
    }

    /* JADX INFO: renamed from: i */
    public Dialog mo1892i() {
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new f50(requireContext(), this.f14882d);
    }

    @Override // p000.t61
    public final void onAttach(Context context) {
        Object obj;
        super.onAttach(context);
        i92 viewLifecycleOwnerLiveData = getViewLifecycleOwnerLiveData();
        viewLifecycleOwnerLiveData.getClass();
        i92.m4861a("observeForever");
        gr3 gr3Var = this.f14887x;
        f92 f92Var = new f92(viewLifecycleOwnerLiveData, gr3Var);
        rs3 rs3Var = viewLifecycleOwnerLiveData.f7061b;
        os3 os3VarMo9008a = rs3Var.mo9008a(gr3Var);
        if (os3VarMo9008a != null) {
            obj = os3VarMo9008a.f12891b;
        } else {
            os3 os3Var = new os3(gr3Var, f92Var);
            rs3Var.f14991d++;
            os3 os3Var2 = rs3Var.f14989b;
            if (os3Var2 == null) {
                rs3Var.f14988a = os3Var;
                rs3Var.f14989b = os3Var;
            } else {
                os3Var2.f12892c = os3Var;
                os3Var.f12893d = os3Var2;
                rs3Var.f14989b = os3Var;
            }
            obj = null;
        }
        h92 h92Var = (h92) obj;
        if (h92Var instanceof g92) {
            C0522cg.m1952l("Cannot add the same observer with different lifecycles");
            return;
        }
        if (h92Var == null) {
            f92Var.m4447a(true);
        }
        if (this.f14877B) {
            return;
        }
        this.f14876A = false;
    }

    @Override // p000.t61
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new Handler();
        this.f14884f = this.mContainerId == 0;
        if (bundle != null) {
            this.f14881c = bundle.getInt("android:style", 0);
            this.f14882d = bundle.getInt("android:theme", 0);
            this.f14883e = bundle.getBoolean("android:cancelable", true);
            this.f14884f = bundle.getBoolean("android:showsDialog", this.f14884f);
            this.f14885v = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p000.t61
    public final void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f14888y;
        if (dialog != null) {
            this.f14889z = true;
            dialog.setOnDismissListener(null);
            this.f14888y.dismiss();
            if (!this.f14876A) {
                onDismiss(this.f14888y);
            }
            this.f14888y = null;
            this.f14878C = false;
        }
    }

    @Override // p000.t61
    public final void onDetach() {
        super.onDetach();
        if (!this.f14877B && !this.f14876A) {
            this.f14876A = true;
        }
        getViewLifecycleOwnerLiveData().mo4867g(this.f14887x);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f14889z) {
            return;
        }
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f14876A) {
            return;
        }
        this.f14876A = true;
        this.f14877B = false;
        Dialog dialog = this.f14888y;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f14888y.dismiss();
        }
        this.f14889z = true;
        if (this.f14885v >= 0) {
            q71 parentFragmentManager = getParentFragmentManager();
            int i = this.f14885v;
            parentFragmentManager.getClass();
            if (i < 0) {
                C0522cg.m1952l(n32.m7629e(i, "Bad id: "));
                return;
            } else {
                parentFragmentManager.m9152x(new o71(parentFragmentManager, i), true);
                this.f14885v = -1;
                return;
            }
        }
        q71 parentFragmentManager2 = getParentFragmentManager();
        parentFragmentManager2.getClass();
        C2799sm c2799sm = new C2799sm(parentFragmentManager2);
        c2799sm.f15570o = true;
        q71 q71Var = this.mFragmentManager;
        if (q71Var == null || q71Var == c2799sm.f15571p) {
            c2799sm.m9869b(new c81(this, 3));
            c2799sm.m9871d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // p000.t61
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        boolean z = this.f14884f;
        if (z && !this.f14886w) {
            if (z && !this.f14878C) {
                try {
                    this.f14886w = true;
                    Dialog dialogMo1892i = mo1892i();
                    this.f14888y = dialogMo1892i;
                    if (this.f14884f) {
                        int i = this.f14881c;
                        if (i == 1 || i == 2) {
                            dialogMo1892i.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogMo1892i.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogMo1892i.requestWindowFeature(1);
                        }
                        Context context = getContext();
                        if (context instanceof Activity) {
                            this.f14888y.setOwnerActivity((Activity) context);
                        }
                        this.f14888y.setCancelable(this.f14883e);
                        this.f14888y.setOnCancelListener(this.f14879a);
                        this.f14888y.setOnDismissListener(this.f14880b);
                        this.f14878C = true;
                    } else {
                        this.f14888y = null;
                    }
                    this.f14886w = false;
                } catch (Throwable th) {
                    this.f14886w = false;
                    throw th;
                }
            }
            if (q71.m9101J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f14888y;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (q71.m9101J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f14884f) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterOnGetLayoutInflater;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // p000.t61
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.f14888y;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f14881c;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f14882d;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f14883e;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f14884f;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f14885v;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // p000.t61
    public final void onStart() {
        super.onStart();
        Dialog dialog = this.f14888y;
        if (dialog != null) {
            this.f14889z = false;
            dialog.show();
            View decorView = this.f14888y.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(C1261R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(C1261R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(C1261R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // p000.t61
    public final void onStop() {
        super.onStop();
        Dialog dialog = this.f14888y;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // p000.t61
    public final void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f14888y == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f14888y.onRestoreInstanceState(bundle2);
    }

    @Override // p000.t61
    public final void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.f14888y == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f14888y.onRestoreInstanceState(bundle2);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
