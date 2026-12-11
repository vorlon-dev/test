package p000;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.zen.music.zenmusic.C1261R;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y71 {

    /* JADX INFO: renamed from: a */
    public final wx4 f19459a;

    /* JADX INFO: renamed from: b */
    public final by3 f19460b;

    /* JADX INFO: renamed from: c */
    public final t61 f19461c;

    /* JADX INFO: renamed from: d */
    public boolean f19462d = false;

    /* JADX INFO: renamed from: e */
    public int f19463e = -1;

    public y71(wx4 wx4Var, by3 by3Var, ClassLoader classLoader, k71 k71Var, Bundle bundle) {
        this.f19459a = wx4Var;
        this.f19460b = by3Var;
        x71 x71Var = (x71) bundle.getParcelable("state");
        t61 t61VarInstantiate = t61.instantiate(k71Var.f8990a.f13949v.f3494b, x71Var.f18765a, null);
        t61VarInstantiate.mWho = x71Var.f18766b;
        t61VarInstantiate.mFromLayout = x71Var.f18767c;
        t61VarInstantiate.mRestored = true;
        t61VarInstantiate.mFragmentId = x71Var.f18768d;
        t61VarInstantiate.mContainerId = x71Var.f18769e;
        t61VarInstantiate.mTag = x71Var.f18770f;
        t61VarInstantiate.mRetainInstance = x71Var.f18771v;
        t61VarInstantiate.mRemoving = x71Var.f18772w;
        t61VarInstantiate.mDetached = x71Var.f18773x;
        t61VarInstantiate.mHidden = x71Var.f18774y;
        t61VarInstantiate.mMaxState = v62.values()[x71Var.f18775z];
        t61VarInstantiate.mTargetWho = x71Var.f18762A;
        t61VarInstantiate.mTargetRequestCode = x71Var.f18763B;
        t61VarInstantiate.mUserVisibleHint = x71Var.f18764C;
        this.f19461c = t61VarInstantiate;
        t61VarInstantiate.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        t61VarInstantiate.setArguments(bundle2);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + t61VarInstantiate);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11508a() {
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + t61Var);
        }
        Bundle bundle = t61Var.mSavedFragmentState;
        t61Var.performActivityCreated(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f19459a.m11117e(t61Var, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m11509b() {
        t61 t61Var;
        View view;
        View view2;
        t61 t61Var2 = this.f19461c;
        View view3 = t61Var2.mContainer;
        while (true) {
            t61Var = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(C1261R.id.fragment_container_view_tag);
            t61 t61Var3 = tag instanceof t61 ? (t61) tag : null;
            if (t61Var3 != null) {
                t61Var = t61Var3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        t61 parentFragment = t61Var2.getParentFragment();
        if (t61Var != null && !t61Var.equals(parentFragment)) {
            int i = t61Var2.mContainerId;
            a81 a81Var = b81.f1376a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(t61Var2);
            sb.append(" within the view of parent fragment ");
            sb.append(t61Var);
            sb.append(" via container with ID ");
            b81.m1344b(new w71(t61Var2, n32.m7630f(i, " without using parent's childFragmentManager", sb)));
            b81.m1343a(t61Var2).getClass();
        }
        ArrayList arrayList = (ArrayList) this.f19460b.f1863a;
        ViewGroup viewGroup = t61Var2.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(t61Var2);
            for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                t61 t61Var4 = (t61) arrayList.get(i2);
                if (t61Var4.mContainer == viewGroup && (view2 = t61Var4.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                t61 t61Var5 = (t61) arrayList.get(iIndexOf);
                if (t61Var5.mContainer == viewGroup && (view = t61Var5.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        t61Var2.mContainer.addView(t61Var2.mView, iIndexOfChild);
    }

    /* JADX INFO: renamed from: c */
    public final void m11510c() {
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "moveto ATTACHED: " + t61Var);
        }
        t61 t61Var2 = t61Var.mTarget;
        y71 y71Var = null;
        by3 by3Var = this.f19460b;
        if (t61Var2 != null) {
            y71 y71Var2 = (y71) ((HashMap) by3Var.f1864b).get(t61Var2.mWho);
            if (y71Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(t61Var);
                t61 t61Var3 = t61Var.mTarget;
                sb.append(" declared target fragment ");
                sb.append(t61Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            t61Var.mTargetWho = t61Var.mTarget.mWho;
            t61Var.mTarget = null;
            y71Var = y71Var2;
        } else {
            String str = t61Var.mTargetWho;
            if (str != null && (y71Var = (y71) ((HashMap) by3Var.f1864b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(t61Var);
                sb2.append(" declared target fragment ");
                C0522cg.m1953m(vc4.m10665r(sb2, t61Var.mTargetWho, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (y71Var != null) {
            y71Var.m11518k();
        }
        q71 q71Var = t61Var.mFragmentManager;
        t61Var.mHost = q71Var.f13949v;
        t61Var.mParentFragment = q71Var.f13951x;
        wx4 wx4Var = this.f19459a;
        wx4Var.m11123n(t61Var, false);
        t61Var.performAttach();
        wx4Var.m11118f(t61Var, false);
    }

    /* JADX INFO: renamed from: d */
    public final int m11511d() {
        t61 t61Var = this.f19461c;
        if (t61Var.mFragmentManager == null) {
            return t61Var.mState;
        }
        int iMin = this.f19463e;
        int iOrdinal = t61Var.mMaxState.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (t61Var.mFromLayout) {
            boolean z = t61Var.mInLayout;
            int i2 = this.f19463e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = t61Var.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, t61Var.mState) : Math.min(iMin, 1);
            }
        }
        if (!t61Var.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = t61Var.mContainer;
        if (viewGroup != null) {
            v44 v44VarM10562i = v44.m10562i(viewGroup, t61Var.getParentFragmentManager());
            t44 t44VarM10567f = v44VarM10562i.m10567f(t61Var);
            int i3 = t44VarM10567f != null ? t44VarM10567f.f15852b : 0;
            t44 t44VarM10568g = v44VarM10562i.m10568g(t61Var);
            i = t44VarM10568g != null ? t44VarM10568g.f15852b : 0;
            int i4 = i3 == 0 ? -1 : u44.f16762a[ba0.m1357C(i3)];
            if (i4 != -1 && i4 != 1) {
                i = i3;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (t61Var.mRemoving) {
            iMin = t61Var.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (t61Var.mDeferStart && t61Var.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (t61Var.mTransitioning && t61Var.mContainer != null) {
            iMin = Math.max(iMin, 3);
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + t61Var);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public final void m11512e() {
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "moveto CREATED: " + t61Var);
        }
        Bundle bundle = t61Var.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (t61Var.mIsCreated) {
            t61Var.mState = 1;
            t61Var.restoreChildFragmentState();
        } else {
            wx4 wx4Var = this.f19459a;
            wx4Var.m11124o(t61Var, false);
            t61Var.performCreate(bundle2);
            wx4Var.m11119i(t61Var, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11513f() {
        String resourceName;
        t61 t61Var = this.f19461c;
        if (t61Var.mFromLayout) {
            return;
        }
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + t61Var);
        }
        Bundle bundle = t61Var.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = t61Var.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = t61Var.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = t61Var.mContainerId;
            if (i != 0) {
                if (i == -1) {
                    C0522cg.m1952l(ba0.m1373l("Cannot create fragment ", t61Var, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) t61Var.mFragmentManager.f13950w.mo189b(i);
                if (viewGroup == null) {
                    if (!t61Var.mRestored) {
                        try {
                            resourceName = t61Var.getResources().getResourceName(t61Var.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(t61Var.mContainerId) + " (" + resourceName + ") for fragment " + t61Var);
                    }
                } else if (!(viewGroup instanceof b71)) {
                    a81 a81Var = b81.f1376a;
                    b81.m1344b(new w71(t61Var, "Attempting to add fragment " + t61Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    b81.m1343a(t61Var).getClass();
                }
            }
        }
        t61Var.mContainer = viewGroup;
        t61Var.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (t61Var.mView != null) {
            if (q71.m9101J(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + t61Var);
            }
            t61Var.mView.setSaveFromParentEnabled(false);
            t61Var.mView.setTag(C1261R.id.fragment_container_view_tag, t61Var);
            if (viewGroup != null) {
                m11509b();
            }
            if (t61Var.mHidden) {
                t61Var.mView.setVisibility(8);
            }
            boolean zIsAttachedToWindow = t61Var.mView.isAttachedToWindow();
            View view = t61Var.mView;
            if (zIsAttachedToWindow) {
                WeakHashMap weakHashMap = cs4.f3237a;
                view.requestApplyInsets();
            } else {
                view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3061yv(view, 1));
            }
            t61Var.performViewCreated();
            this.f19459a.m11129t(t61Var, t61Var.mView, false);
            int visibility = t61Var.mView.getVisibility();
            t61Var.setPostOnViewCreatedAlpha(t61Var.mView.getAlpha());
            if (t61Var.mContainer != null && visibility == 0) {
                View viewFindFocus = t61Var.mView.findFocus();
                if (viewFindFocus != null) {
                    t61Var.setFocusedView(viewFindFocus);
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + t61Var);
                    }
                }
                t61Var.mView.setAlpha(0.0f);
            }
        }
        t61Var.mState = 2;
    }

    /* JADX INFO: renamed from: g */
    public final void m11514g() {
        t61 t61VarM1691f;
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "movefrom CREATED: " + t61Var);
        }
        boolean zIsChangingConfigurations = true;
        boolean z = t61Var.mRemoving && !t61Var.isInBackStack();
        by3 by3Var = this.f19460b;
        if (z && !t61Var.mBeingSaved) {
            by3Var.m1702s(null, t61Var.mWho);
        }
        if (!z) {
            u71 u71Var = (u71) by3Var.f1866d;
            if (!((u71Var.f16802b.containsKey(t61Var.mWho) && u71Var.f16805e) ? u71Var.f16806f : true)) {
                String str = t61Var.mTargetWho;
                if (str != null && (t61VarM1691f = by3Var.m1691f(str)) != null && t61VarM1691f.mRetainInstance) {
                    t61Var.mTarget = t61VarM1691f;
                }
                t61Var.mState = 0;
                return;
            }
        }
        d71 d71Var = t61Var.mHost;
        if (d71Var instanceof ts4) {
            zIsChangingConfigurations = ((u71) by3Var.f1866d).f16806f;
        } else {
            y61 y61Var = d71Var.f3494b;
            if (y61Var != null) {
                zIsChangingConfigurations = true ^ y61Var.isChangingConfigurations();
            }
        }
        if ((z && !t61Var.mBeingSaved) || zIsChangingConfigurations) {
            ((u71) by3Var.f1866d).m10325f(t61Var, false);
        }
        t61Var.performDestroy();
        this.f19459a.m11120j(t61Var, false);
        for (y71 y71Var : by3Var.m1693h()) {
            if (y71Var != null) {
                t61 t61Var2 = y71Var.f19461c;
                if (t61Var.mWho.equals(t61Var2.mTargetWho)) {
                    t61Var2.mTarget = t61Var;
                    t61Var2.mTargetWho = null;
                }
            }
        }
        String str2 = t61Var.mTargetWho;
        if (str2 != null) {
            t61Var.mTarget = by3Var.m1691f(str2);
        }
        by3Var.m1699p(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m11515h() {
        View view;
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + t61Var);
        }
        ViewGroup viewGroup = t61Var.mContainer;
        if (viewGroup != null && (view = t61Var.mView) != null) {
            viewGroup.removeView(view);
        }
        t61Var.performDestroyView();
        this.f19459a.m11130u(t61Var, false);
        t61Var.mContainer = null;
        t61Var.mView = null;
        t61Var.mViewLifecycleOwner = null;
        t61Var.mViewLifecycleOwnerLiveData.mo4868h(null);
        t61Var.mInLayout = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m11516i() throws Exception {
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + t61Var);
        }
        t61Var.performDetach();
        this.f19459a.m11121k(t61Var, false);
        t61Var.mState = -1;
        t61Var.mHost = null;
        t61Var.mParentFragment = null;
        t61Var.mFragmentManager = null;
        if (!t61Var.mRemoving || t61Var.isInBackStack()) {
            u71 u71Var = (u71) this.f19460b.f1866d;
            if (!((u71Var.f16802b.containsKey(t61Var.mWho) && u71Var.f16805e) ? u71Var.f16806f : true)) {
                return;
            }
        }
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + t61Var);
        }
        t61Var.initState();
    }

    /* JADX INFO: renamed from: j */
    public final void m11517j() {
        t61 t61Var = this.f19461c;
        if (t61Var.mFromLayout && t61Var.mInLayout && !t61Var.mPerformedCreateView) {
            if (q71.m9101J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + t61Var);
            }
            Bundle bundle = t61Var.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            t61Var.performCreateView(t61Var.performGetLayoutInflater(bundle2), null, bundle2);
            View view = t61Var.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                t61Var.mView.setTag(C1261R.id.fragment_container_view_tag, t61Var);
                if (t61Var.mHidden) {
                    t61Var.mView.setVisibility(8);
                }
                t61Var.performViewCreated();
                this.f19459a.m11129t(t61Var, t61Var.mView, false);
                t61Var.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11518k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.f19462d;
        t61 t61Var = this.f19461c;
        if (z) {
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + t61Var);
                return;
            }
            return;
        }
        try {
            this.f19462d = true;
            boolean z2 = false;
            while (true) {
                int iM11511d = m11511d();
                int i = t61Var.mState;
                by3 by3Var = this.f19460b;
                if (iM11511d == i) {
                    if (!z2 && i == -1 && t61Var.mRemoving && !t61Var.isInBackStack() && !t61Var.mBeingSaved) {
                        if (q71.m9101J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + t61Var);
                        }
                        ((u71) by3Var.f1866d).m10325f(t61Var, true);
                        by3Var.m1699p(this);
                        if (q71.m9101J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + t61Var);
                        }
                        t61Var.initState();
                    }
                    if (t61Var.mHiddenChanged) {
                        if (t61Var.mView != null && (viewGroup = t61Var.mContainer) != null) {
                            v44 v44VarM10562i = v44.m10562i(viewGroup, t61Var.getParentFragmentManager());
                            if (t61Var.mHidden) {
                                if (q71.m9101J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + t61Var);
                                }
                                v44VarM10562i.m10565d(3, 1, this);
                            } else {
                                if (q71.m9101J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + t61Var);
                                }
                                v44VarM10562i.m10565d(2, 1, this);
                            }
                        }
                        q71 q71Var = t61Var.mFragmentManager;
                        if (q71Var != null && t61Var.mAdded && q71.m9102K(t61Var)) {
                            q71Var.f13918F = true;
                        }
                        t61Var.mHiddenChanged = false;
                        t61Var.onHiddenChanged(t61Var.mHidden);
                        t61Var.mChildFragmentManager.m9143o();
                    }
                    return;
                }
                wx4 wx4Var = this.f19459a;
                if (iM11511d <= i) {
                    switch (i - 1) {
                        case -1:
                            m11516i();
                            break;
                        case 0:
                            if (t61Var.mBeingSaved) {
                                if (((Bundle) ((HashMap) by3Var.f1865c).get(t61Var.mWho)) == null) {
                                    by3Var.m1702s(m11521n(), t61Var.mWho);
                                }
                            }
                            m11514g();
                            break;
                        case 1:
                            m11515h();
                            t61Var.mState = 1;
                            break;
                        case 2:
                            t61Var.mInLayout = false;
                            t61Var.mState = 2;
                            break;
                        case 3:
                            if (q71.m9101J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + t61Var);
                            }
                            if (t61Var.mBeingSaved) {
                                by3Var.m1702s(m11521n(), t61Var.mWho);
                            } else if (t61Var.mView != null && t61Var.mSavedViewState == null) {
                                m11522o();
                            }
                            if (t61Var.mView != null && (viewGroup2 = t61Var.mContainer) != null) {
                                v44 v44VarM10562i2 = v44.m10562i(viewGroup2, t61Var.getParentFragmentManager());
                                if (q71.m9101J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + t61Var);
                                }
                                v44VarM10562i2.m10565d(1, 3, this);
                            }
                            t61Var.mState = 3;
                            break;
                        case 4:
                            if (q71.m9101J(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + t61Var);
                            }
                            t61Var.performStop();
                            wx4Var.m11128s(t61Var, false);
                            break;
                        case 5:
                            t61Var.mState = 5;
                            break;
                        case 6:
                            if (q71.m9101J(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + t61Var);
                            }
                            t61Var.performPause();
                            wx4Var.m11122l(t61Var, false);
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m11510c();
                            break;
                        case 1:
                            m11512e();
                            break;
                        case 2:
                            m11517j();
                            m11513f();
                            break;
                        case 3:
                            m11508a();
                            break;
                        case 4:
                            if (t61Var.mView != null && (viewGroup3 = t61Var.mContainer) != null) {
                                v44 v44VarM10562i3 = v44.m10562i(viewGroup3, t61Var.getParentFragmentManager());
                                int visibility = t61Var.mView.getVisibility();
                                ba0.f1401b.getClass();
                                int iM6496i = jg1.m6496i(visibility);
                                if (q71.m9101J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + t61Var);
                                }
                                v44VarM10562i3.m10565d(iM6496i, 2, this);
                            }
                            t61Var.mState = 4;
                            break;
                        case 5:
                            if (q71.m9101J(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + t61Var);
                            }
                            t61Var.performStart();
                            wx4Var.m11127r(t61Var, false);
                            break;
                        case 6:
                            t61Var.mState = 6;
                            break;
                        case 7:
                            m11520m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.f19462d = false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m11519l(ClassLoader classLoader) {
        t61 t61Var = this.f19461c;
        Bundle bundle = t61Var.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (t61Var.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            t61Var.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            t61Var.mSavedViewState = t61Var.mSavedFragmentState.getSparseParcelableArray("viewState");
            t61Var.mSavedViewRegistryState = t61Var.mSavedFragmentState.getBundle("viewRegistryState");
            x71 x71Var = (x71) t61Var.mSavedFragmentState.getParcelable("state");
            if (x71Var != null) {
                t61Var.mTargetWho = x71Var.f18762A;
                t61Var.mTargetRequestCode = x71Var.f18763B;
                Boolean bool = t61Var.mSavedUserVisibleHint;
                if (bool != null) {
                    t61Var.mUserVisibleHint = bool.booleanValue();
                    t61Var.mSavedUserVisibleHint = null;
                } else {
                    t61Var.mUserVisibleHint = x71Var.f18764C;
                }
            }
            if (t61Var.mUserVisibleHint) {
                return;
            }
            t61Var.mDeferStart = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + t61Var, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX INFO: renamed from: m */
    public final void m11520m() {
        boolean zRequestFocus;
        String str;
        boolean zM9101J = q71.m9101J(3);
        t61 t61Var = this.f19461c;
        if (zM9101J) {
            Log.d("FragmentManager", "moveto RESUMED: " + t61Var);
        }
        View focusedView = t61Var.getFocusedView();
        if (focusedView != null) {
            if (focusedView == t61Var.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (q71.m9101J(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(focusedView);
                    sb.append(ServerSentEventKt.SPACE);
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(t61Var);
                    sb.append(" resulting in focused view ");
                    sb.append(t61Var.mView.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == t61Var.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (q71.m9101J(2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(ServerSentEventKt.SPACE);
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(t61Var);
                    sb2.append(" resulting in focused view ");
                    sb2.append(t61Var.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            }
        }
        t61Var.setFocusedView(null);
        t61Var.performResume();
        this.f19459a.m11125p(t61Var, false);
        this.f19460b.m1702s(null, t61Var.mWho);
        t61Var.mSavedFragmentState = null;
        t61Var.mSavedViewState = null;
        t61Var.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: n */
    public final Bundle m11521n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        t61 t61Var = this.f19461c;
        if (t61Var.mState == -1 && (bundle = t61Var.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new x71(t61Var));
        if (t61Var.mState > -1) {
            Bundle bundle3 = new Bundle();
            t61Var.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f19459a.m11126q(t61Var, bundle3, false);
            Bundle bundle4 = new Bundle();
            t61Var.mSavedStateRegistryController.m7560b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM9121U = t61Var.mChildFragmentManager.m9121U();
            if (!bundleM9121U.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM9121U);
            }
            if (t61Var.mView != null) {
                m11522o();
            }
            SparseArray<Parcelable> sparseArray = t61Var.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = t61Var.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = t61Var.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: o */
    public final void m11522o() {
        t61 t61Var = this.f19461c;
        if (t61Var.mView == null) {
            return;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + t61Var + " with view " + t61Var.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        t61Var.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            t61Var.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        t61Var.mViewLifecycleOwner.f13966e.m7560b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        t61Var.mSavedViewRegistryState = bundle;
    }

    public y71(wx4 wx4Var, by3 by3Var, t61 t61Var) {
        this.f19459a = wx4Var;
        this.f19460b = by3Var;
        this.f19461c = t61Var;
    }

    public y71(wx4 wx4Var, by3 by3Var, t61 t61Var, Bundle bundle) {
        this.f19459a = wx4Var;
        this.f19460b = by3Var;
        this.f19461c = t61Var;
        t61Var.mSavedViewState = null;
        t61Var.mSavedViewRegistryState = null;
        t61Var.mBackStackNesting = 0;
        t61Var.mInLayout = false;
        t61Var.mAdded = false;
        t61 t61Var2 = t61Var.mTarget;
        t61Var.mTargetWho = t61Var2 != null ? t61Var2.mWho : null;
        t61Var.mTarget = null;
        t61Var.mSavedFragmentState = bundle;
        t61Var.mArguments = bundle.getBundle("arguments");
    }
}
