package p000;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.zen.music.zenmusic.C1261R;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t61 implements ComponentCallbacks, View.OnCreateContextMenuListener, f72, ts4, xf1, pt3 {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    q61 mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    os4 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    q71 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    d71 mHost;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    i72 mLifecycleRegistry;
    t61 mParentFragment;
    boolean mPerformedCreateView;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    mt3 mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    t61 mTarget;
    int mTargetRequestCode;
    boolean mTransitioning;
    View mView;
    q81 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    q71 mChildFragmentManager = new r71();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new l61(this, 0);
    v62 mMaxState = v62.f17493e;
    wq2 mViewLifecycleOwnerLiveData = new wq2();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<r61> mOnPreAttachedListeners = new ArrayList<>();
    private final r61 mSavedStateAttachListener = new m61(this);

    public t61() {
        m9948g();
    }

    @Deprecated
    public static t61 instantiate(Context context, String str, Bundle bundle) {
        int i = 2;
        try {
            t61 t61Var = (t61) k71.m6694b(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return t61Var;
            }
            bundle.setClassLoader(t61Var.getClass().getClassLoader());
            t61Var.setArguments(bundle);
            return t61Var;
        } catch (IllegalAccessException e) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e, i);
        } catch (InstantiationException e2) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2, i);
        } catch (NoSuchMethodException e3) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3, i);
        } catch (InvocationTargetException e4) {
            throw new j40(n32.m7633i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public Activity m9944c() {
        return getActivity();
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        q71 q71Var;
        q61 q61Var = this.mAnimationInfo;
        if (q61Var != null) {
            q61Var.f13896s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (q71Var = this.mFragmentManager) == null) {
            return;
        }
        v44 v44VarM10562i = v44.m10562i(viewGroup, q71Var);
        v44VarM10562i.m10570j();
        if (z) {
            this.mHost.f3495c.post(new RunnableC0022af(v44VarM10562i, 7));
        } else {
            v44VarM10562i.m10566e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public a71 createFragmentContainer() {
        return new n61(this);
    }

    /* JADX INFO: renamed from: d */
    public final q61 m9945d() {
        if (this.mAnimationInfo == null) {
            q61 q61Var = new q61();
            q61Var.f13886i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            q61Var.f13887j = obj;
            q61Var.f13888k = null;
            q61Var.f13889l = obj;
            q61Var.f13890m = null;
            q61Var.f13891n = obj;
            q61Var.f13894q = 1.0f;
            q61Var.f13895r = null;
            this.mAnimationInfo = q61Var;
        }
        return this.mAnimationInfo;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        t61 t61VarM9947f = m9947f(false);
        if (t61VarM9947f != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(t61VarM9947f);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            r92.m9480a(this).m10337b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ServerSentEventKt.COLON);
        this.mChildFragmentManager.m9150v(ba0.m1374m(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: e */
    public final int m9946e() {
        v62 v62Var = this.mMaxState;
        return (v62Var == v62.f17490b || this.mParentFragment == null) ? v62Var.ordinal() : Math.min(v62Var.ordinal(), this.mParentFragment.m9946e());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public final t61 m9947f(boolean z) {
        String str;
        if (z) {
            a81 a81Var = b81.f1376a;
            b81.m1344b(new gc1(this, "Attempting to get target fragment from fragment " + this));
            b81.m1343a(this).getClass();
        }
        t61 t61Var = this.mTarget;
        if (t61Var != null) {
            return t61Var;
        }
        q71 q71Var = this.mFragmentManager;
        if (q71Var == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return q71Var.f13930c.m1691f(str);
    }

    public t61 findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f13930c.m1692g(str);
    }

    /* JADX INFO: renamed from: g */
    public final void m9948g() {
        this.mLifecycleRegistry = new i72(this);
        mt3.Companion.getClass();
        this.mSavedStateRegistryController = lt3.m7303a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        r61 r61Var = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            r61Var.mo7390a();
        } else {
            this.mOnPreAttachedListeners.add(r61Var);
        }
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final y61 getActivity() {
        d71 d71Var = this.mHost;
        if (d71Var == null) {
            return null;
        }
        return d71Var.f3493a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null || (bool = q61Var.f13893p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null || (bool = q61Var.f13892o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        q61Var.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final q71 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public Context getContext() {
        d71 d71Var = this.mHost;
        if (d71Var == null) {
            return null;
        }
        return d71Var.f3494b;
    }

    @Override // p000.xf1
    public qd0 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && q71.m9101J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        vq2 vq2Var = new vq2(0);
        LinkedHashMap linkedHashMap = vq2Var.f14082a;
        if (application != null) {
            linkedHashMap.put(ls4.f10159d, application);
        }
        linkedHashMap.put(gk5.f5978d, this);
        linkedHashMap.put(gk5.f5979e, this);
        if (getArguments() != null) {
            linkedHashMap.put(gk5.f5980f, getArguments());
        }
        return vq2Var;
    }

    public os4 getDefaultViewModelProviderFactory() {
        Application application = null;
        if (this.mFragmentManager == null) {
            C0522cg.m1953m("Can't access ViewModels from detached fragment");
            return null;
        }
        if (this.mDefaultFactory == null) {
            for (Context applicationContext = requireContext().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
            }
            if (application == null && q71.m9101J(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new qt3(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 0;
        }
        return q61Var.f13879b;
    }

    public Object getEnterTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        return q61Var.f13886i;
    }

    public i14 getEnterTransitionCallback() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        q61Var.getClass();
        return null;
    }

    public int getExitAnim() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 0;
        }
        return q61Var.f13880c;
    }

    public Object getExitTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        return q61Var.f13888k;
    }

    public i14 getExitTransitionCallback() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        q61Var.getClass();
        return null;
    }

    public View getFocusedView() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        return q61Var.f13895r;
    }

    @Deprecated
    public final q71 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        d71 d71Var = this.mHost;
        if (d71Var == null) {
            return null;
        }
        return ((x61) d71Var).f18739e;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        d71 d71Var = this.mHost;
        if (d71Var == null) {
            C0522cg.m1953m("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        y61 y61Var = ((x61) d71Var).f18739e;
        LayoutInflater layoutInflaterCloneInContext = y61Var.getLayoutInflater().cloneInContext(y61Var);
        layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.f13933f);
        return layoutInflaterCloneInContext;
    }

    @Override // p000.f72
    public w62 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public r92 getLoaderManager() {
        return r92.m9480a(this);
    }

    public int getNextTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 0;
        }
        return q61Var.f13883f;
    }

    public final t61 getParentFragment() {
        return this.mParentFragment;
    }

    public final q71 getParentFragmentManager() {
        q71 q71Var = this.mFragmentManager;
        if (q71Var != null) {
            return q71Var;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public boolean getPopDirection() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return false;
        }
        return q61Var.f13878a;
    }

    public int getPopEnterAnim() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 0;
        }
        return q61Var.f13881d;
    }

    public int getPopExitAnim() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 0;
        }
        return q61Var.f13882e;
    }

    public float getPostOnViewCreatedAlpha() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return 1.0f;
        }
        return q61Var.f13894q;
    }

    public Object getReenterTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        Object obj = q61Var.f13889l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        a81 a81Var = b81.f1376a;
        b81.m1344b(new xb1(this, "Attempting to get retain instance for fragment " + this));
        b81.m1343a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        Object obj = q61Var.f13887j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p000.pt3
    public final kt3 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f10795b;
    }

    public Object getSharedElementEnterTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        return q61Var.f13890m;
    }

    public Object getSharedElementReturnTransition() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return null;
        }
        Object obj = q61Var.f13891n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        q61 q61Var = this.mAnimationInfo;
        return (q61Var == null || (arrayList = q61Var.f13884g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        q61 q61Var = this.mAnimationInfo;
        return (q61Var == null || (arrayList = q61Var.f13885h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final t61 getTargetFragment() {
        return m9947f(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        a81 a81Var = b81.f1376a;
        b81.m1344b(new gc1(this, "Attempting to get target request code from fragment " + this));
        b81.m1343a(this).getClass();
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public f72 getViewLifecycleOwner() {
        q81 q81Var = this.mViewLifecycleOwner;
        if (q81Var != null) {
            return q81Var;
        }
        C0522cg.m1953m(ba0.m1373l("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
        return null;
    }

    public i92 getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // p000.ts4
    public ss4 getViewModelStore() {
        if (this.mFragmentManager == null) {
            C0522cg.m1953m("Can't access ViewModels from detached fragment");
            return null;
        }
        if (m9946e() == 1) {
            C0522cg.m1953m("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.mFragmentManager.f13926N.f16804d;
        ss4 ss4Var = (ss4) map.get(this.mWho);
        if (ss4Var != null) {
            return ss4Var;
        }
        ss4 ss4Var2 = new ss4();
        map.put(this.mWho, ss4Var2);
        return ss4Var2;
    }

    /* JADX INFO: renamed from: h */
    public final C2593o6 m9949h(AbstractC0510c6 abstractC0510c6, ka1 ka1Var, InterfaceC0460b6 interfaceC0460b6) {
        if (this.mState > 1) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
            return null;
        }
        p61 p61Var = new p61(this, ka1Var, new AtomicReference(), abstractC0510c6, interfaceC0460b6);
        if (this.mState >= 0) {
            p61Var.mo7390a();
        } else {
            this.mOnPreAttachedListeners.add(p61Var);
        }
        return new C2593o6();
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        m9948g();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new r71();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        q71 q71Var = this.mFragmentManager;
        if (q71Var != null) {
            t61 t61Var = this.mParentFragment;
            q71Var.getClass();
            if (t61Var == null ? false : t61Var.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            t61 t61Var = this.mParentFragment;
            if (!(t61Var == null ? true : t61Var.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        q61 q61Var = this.mAnimationInfo;
        if (q61Var == null) {
            return false;
        }
        return q61Var.f13896s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        q71 q71Var = this.mFragmentManager;
        if (q71Var == null) {
            return false;
        }
        return q71Var.f13919G || q71Var.f13920H;
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m9115O();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        d71 d71Var = this.mHost;
        y61 y61Var = d71Var == null ? null : d71Var.f3493a;
        if (y61Var != null) {
            this.mCalled = false;
            onAttach((Activity) y61Var);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        q71 q71Var = this.mChildFragmentManager;
        if (q71Var.f13948u >= 1) {
            return;
        }
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(1);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        d71 d71Var = this.mHost;
        y61 y61Var = d71Var == null ? null : d71Var.f3493a;
        if (y61Var != null) {
            this.mCalled = false;
            onInflate((Activity) y61Var, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m9115O();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(4);
    }

    public void performAttach() {
        Iterator<r61> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo7390a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m9128b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f3494b);
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f13942o.iterator();
        while (it2.hasNext()) {
            ((v71) it2.next()).mo7107a(this);
        }
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m9138j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m9115O();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo4828a(new o61(this, 0));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.m4832e(u62.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return this.mChildFragmentManager.m9139k(menu, menuInflater) | z;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m9115O();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new q81(this, getViewModelStore(), new k61(this, 0));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        q81 q81Var = this.mViewLifecycleOwner;
        if (viewOnCreateView == null) {
            if (q81Var.f13965d == null) {
                this.mViewLifecycleOwner = null;
                return;
            } else {
                C0522cg.m1953m("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        q81Var.m9160b();
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        View view = this.mView;
        q81 q81Var2 = this.mViewLifecycleOwner;
        view.getClass();
        view.setTag(C1261R.id.view_tree_lifecycle_owner, q81Var2);
        View view2 = this.mView;
        q81 q81Var3 = this.mViewLifecycleOwner;
        view2.getClass();
        view2.setTag(C1261R.id.view_tree_view_model_store_owner, q81Var3);
        View view3 = this.mView;
        q81 q81Var4 = this.mViewLifecycleOwner;
        view3.getClass();
        view3.setTag(C1261R.id.view_tree_saved_state_registry_owner, q81Var4);
        this.mViewLifecycleOwnerLiveData.mo4868h(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m9140l();
        this.mLifecycleRegistry.m4832e(u62.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m9149u(1);
        if (this.mView != null) {
            q81 q81Var = this.mViewLifecycleOwner;
            q81Var.m9160b();
            if (q81Var.f13965d.f7024d.compareTo(v62.f17491c) >= 0) {
                this.mViewLifecycleOwner.m9159a(u62.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        n44 n44Var = r92.m9480a(this).f16839b.f15957b;
        int i = n44Var.f10970c;
        for (int i2 = 0; i2 < i; i2++) {
            ((s92) n44Var.f10969b[i2]).m9777j();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onDetach()"));
        }
        q71 q71Var = this.mChildFragmentManager;
        if (q71Var.f13921I) {
            return;
        }
        q71Var.m9140l();
        this.mChildFragmentManager = new r71();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m9144p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m9145q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m9149u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9159a(u62.ON_PAUSE);
        }
        this.mLifecycleRegistry.m4832e(u62.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return this.mChildFragmentManager.m9148t(menu) | z;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zM9103M = q71.m9103M(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM9103M) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM9103M);
            onPrimaryNavigationFragmentChanged(zM9103M);
            q71 q71Var = this.mChildFragmentManager;
            q71Var.m9131c0();
            q71Var.m9146r(q71Var.f13952y);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m9115O();
        this.mChildFragmentManager.m9154z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onResume()"));
        }
        i72 i72Var = this.mLifecycleRegistry;
        u62 u62Var = u62.ON_RESUME;
        i72Var.m4832e(u62Var);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f13965d.m4832e(u62Var);
        }
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m9115O();
        this.mChildFragmentManager.m9154z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onStart()"));
        }
        i72 i72Var = this.mLifecycleRegistry;
        u62 u62Var = u62.ON_START;
        i72Var.m4832e(u62Var);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f13965d.m4832e(u62Var);
        }
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(5);
    }

    public void performStop() {
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13920H = true;
        q71Var.f13926N.f16807g = true;
        q71Var.m9149u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9159a(u62.ON_STOP);
        }
        this.mLifecycleRegistry.m4832e(u62.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m9149u(2);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        m9945d().f13896s = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        q71 q71Var = this.mFragmentManager;
        if (q71Var != null) {
            this.mPostponedHandler = q71Var.f13949v.f3495c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> AbstractC1558i6 registerForActivityResult(AbstractC0510c6 abstractC0510c6, AbstractC2691q6 abstractC2691q6, InterfaceC0460b6 interfaceC0460b6) {
        return m9949h(abstractC0510c6, new kl5(abstractC2691q6, 12), interfaceC0460b6);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost == null) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to Activity"));
            return;
        }
        q71 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13916D == null) {
            parentFragmentManager.f13949v.getClass();
            strArr.getClass();
        } else {
            parentFragmentManager.f13917E.addLast(new m71(this.mWho, i));
            parentFragmentManager.f13916D.m8754a(strArr);
        }
    }

    public final y61 requireActivity() {
        y61 activity = getActivity();
        if (activity != null) {
            return activity;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to an activity."));
        return null;
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " does not have any arguments."));
        return null;
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to a context."));
        return null;
    }

    @Deprecated
    public final q71 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to a host."));
        return null;
    }

    public final t61 requireParentFragment() {
        t61 parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " is not attached to any Fragment or host"));
            return null;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this);
        Context context = getContext();
        sb.append(" is not a child Fragment, it is directly attached to ");
        sb.append(context);
        throw new IllegalStateException(sb.toString());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m9120T(bundle);
        q71 q71Var = this.mChildFragmentManager;
        q71Var.f13919G = false;
        q71Var.f13920H = false;
        q71Var.f13926N.f16807g = false;
        q71Var.m9149u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new v94(ba0.m1373l("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.m9159a(u62.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        m9945d().f13893p = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        m9945d().f13892o = Boolean.valueOf(z);
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m9945d().f13879b = i;
        m9945d().f13880c = i2;
        m9945d().f13881d = i3;
        m9945d().f13882e = i4;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
        } else {
            C0522cg.m1953m("Fragment already added and state has been saved");
        }
    }

    public void setEnterSharedElementCallback(i14 i14Var) {
        m9945d().getClass();
    }

    public void setEnterTransition(Object obj) {
        m9945d().f13886i = obj;
    }

    public void setExitSharedElementCallback(i14 i14Var) {
        m9945d().getClass();
    }

    public void setExitTransition(Object obj) {
        m9945d().f13888k = obj;
    }

    public void setFocusedView(View view) {
        m9945d().f13895r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((x61) this.mHost).f18739e.invalidateMenu();
        }
    }

    public void setInitialSavedState(s61 s61Var) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            C0522cg.m1953m("Fragment already added");
            return;
        }
        if (s61Var == null || (bundle = s61Var.f15211a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((x61) this.mHost).f18739e.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        m9945d();
        this.mAnimationInfo.f13883f = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo == null) {
            return;
        }
        m9945d().f13878a = z;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        m9945d().f13894q = f;
    }

    public void setReenterTransition(Object obj) {
        m9945d().f13889l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z) {
        a81 a81Var = b81.f1376a;
        b81.m1344b(new xb1(this, "Attempting to set retain instance for fragment " + this));
        b81.m1343a(this).getClass();
        this.mRetainInstance = z;
        q71 q71Var = this.mFragmentManager;
        if (q71Var == null) {
            this.mRetainInstanceChangedWhileDetached = true;
            return;
        }
        u71 u71Var = q71Var.f13926N;
        if (z) {
            u71Var.m10324e(this);
        } else {
            u71Var.m10328i(this);
        }
    }

    public void setReturnTransition(Object obj) {
        m9945d().f13887j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        m9945d().f13890m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m9945d();
        q61 q61Var = this.mAnimationInfo;
        q61Var.f13884g = arrayList;
        q61Var.f13885h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        m9945d().f13891n = obj;
    }

    @Deprecated
    public void setTargetFragment(t61 t61Var, int i) {
        if (t61Var != null) {
            a81 a81Var = b81.f1376a;
            b81.m1344b(new gc1(this, "Attempting to set target fragment " + t61Var + " with request code " + i + " for fragment " + this));
            b81.m1343a(this).getClass();
        }
        q71 q71Var = this.mFragmentManager;
        q71 q71Var2 = t61Var != null ? t61Var.mFragmentManager : null;
        if (q71Var != null && q71Var2 != null && q71Var != q71Var2) {
            C0522cg.m1952l(ba0.m1373l("Fragment ", t61Var, " must share the same FragmentManager to be set as a target fragment"));
            return;
        }
        for (t61 t61VarM9947f = t61Var; t61VarM9947f != null; t61VarM9947f = t61VarM9947f.m9947f(false)) {
            if (t61VarM9947f.equals(this)) {
                gu0.m4316g("Setting ", t61Var, " as the target of ", this, " would create a target cycle");
                return;
            }
        }
        if (t61Var == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || t61Var.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = t61Var;
        } else {
            this.mTargetWho = t61Var.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z) {
        a81 a81Var = b81.f1376a;
        b81.m1344b(new w71(this, "Attempting to set user visible hint to " + z + " for fragment " + this));
        b81.m1343a(this).getClass();
        boolean z2 = false;
        if (!this.mUserVisibleHint && z && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            q71 q71Var = this.mFragmentManager;
            y71 y71VarM9135g = q71Var.m9135g(this);
            t61 t61Var = y71VarM9135g.f19461c;
            if (t61Var.mDeferStart) {
                if (q71Var.f13929b) {
                    q71Var.f13922J = true;
                } else {
                    t61Var.mDeferStart = false;
                    y71VarM9135g.m11518k();
                }
            }
        }
        this.mUserVisibleHint = z;
        if (this.mState < 5 && !z) {
            z2 = true;
        }
        this.mDeferStart = z2;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        d71 d71Var = this.mHost;
        if (d71Var != null) {
            return ym4.m11672E(((x61) d71Var).f18739e, str);
        }
        return false;
    }

    public void startActivity(Intent intent, Bundle bundle) {
        d71 d71Var = this.mHost;
        if (d71Var == null) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to Activity"));
        } else {
            intent.getClass();
            d71Var.f3494b.startActivity(intent, bundle);
        }
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost == null) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to Activity"));
            return;
        }
        q71 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13914B != null) {
            parentFragmentManager.f13917E.addLast(new m71(this.mWho, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f13914B.m8754a(intent);
            return;
        }
        d71 d71Var = parentFragmentManager.f13949v;
        d71Var.getClass();
        intent.getClass();
        if (i == -1) {
            d71Var.f3494b.startActivity(intent, bundle);
        } else {
            C0522cg.m1953m("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            C0522cg.m1953m(ba0.m1373l("Fragment ", this, " not attached to Activity"));
            return;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        q71 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f13915C == null) {
            d71 d71Var = parentFragmentManager.f13949v;
            d71Var.getClass();
            intentSender.getClass();
            if (i != -1) {
                C0522cg.m1953m("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
            y61 y61Var = d71Var.f3493a;
            if (y61Var != null) {
                y61Var.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                C0522cg.m1953m("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        intentSender.getClass();
        iy1 iy1Var = new iy1(intentSender, intent, i2, i3);
        parentFragmentManager.f13917E.addLast(new m71(this.mWho, i));
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f13915C.m8754a(iy1Var);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !m9945d().f13896s) {
            return;
        }
        if (this.mHost == null) {
            m9945d().f13896s = false;
        } else if (Looper.myLooper() != this.mHost.f3495c.getLooper()) {
            this.mHost.f3495c.postAtFrontOfQueue(new l61(this, 1));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final <I, O> AbstractC1558i6 registerForActivityResult(AbstractC0510c6 abstractC0510c6, InterfaceC0460b6 interfaceC0460b6) {
        return m9949h(abstractC0510c6, new kd1(this, 1), interfaceC0460b6);
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void onAttachFragment(t61 t61Var) {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void postponeEnterTransition() {
        m9945d().f13896s = true;
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    @Deprecated
    public static t61 instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }
}
