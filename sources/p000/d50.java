package p000;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d50 extends c50 implements ts4, xf1, pt3, d33, InterfaceC2731r6, e33, k33, h33, i33, mj2 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final u40 Companion = new u40();
    private ss4 _viewModelStore;
    private final AbstractC2691q6 activityResultRegistry;
    private int contentLayoutId;
    private final o80 contextAwareHelper = new o80();
    private final w52 defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final w52 fullyDrawnReporter$delegate;
    private final pj2 menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final w52 onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<n70> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<n70> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<n70> onNewIntentListeners;
    private final CopyOnWriteArrayList<n70> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<n70> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final x40 reportFullyDrawnExecutor;
    private final mt3 savedStateRegistryController;

    public d50() {
        int i = 0;
        this.menuHostHelper = new pj2(new q40(this, i));
        mt3.Companion.getClass();
        mt3 mt3VarM7303a = lt3.m7303a(this);
        this.savedStateRegistryController = mt3VarM7303a;
        this.reportFullyDrawnExecutor = new y40(this);
        this.fullyDrawnReporter$delegate = new bb4(new b50(this, 2));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new a50(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            C0522cg.m1953m("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().mo4828a(new r40(this, i));
        int i2 = 1;
        getLifecycle().mo4828a(new r40(this, i2));
        getLifecycle().mo4828a(new o61(this, i2));
        mt3VarM7303a.f10794a.m8650a();
        gk5.m4210i(this);
        getSavedStateRegistry().m6923c(ACTIVITY_RESULT_TAG, new u61(this, i2));
        addOnContextAvailableListener(new w61(this, i2));
        this.defaultViewModelProviderFactory$delegate = new bb4(new b50(this, i));
        this.onBackPressedDispatcher$delegate = new bb4(new b50(this, 3));
    }

    public static final void access$ensureViewModelStore(d50 d50Var) {
        if (d50Var._viewModelStore == null) {
            w40 w40Var = (w40) d50Var.getLastNonConfigurationInstance();
            if (w40Var != null) {
                d50Var._viewModelStore = w40Var.f18055b;
            }
            if (d50Var._viewModelStore == null) {
                d50Var._viewModelStore = new ss4();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2902e(d50 d50Var, Context context) {
        context.getClass();
        Bundle bundleM6921a = d50Var.getSavedStateRegistry().m6921a(ACTIVITY_RESULT_TAG);
        if (bundleM6921a != null) {
            AbstractC2691q6 abstractC2691q6 = d50Var.activityResultRegistry;
            LinkedHashMap linkedHashMap = abstractC2691q6.f13866b;
            LinkedHashMap linkedHashMap2 = abstractC2691q6.f13865a;
            Bundle bundle = abstractC2691q6.f13871g;
            ArrayList<Integer> integerArrayList = bundleM6921a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleM6921a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleM6921a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                abstractC2691q6.f13868d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleM6921a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (bundle.containsKey(str)) {
                        continue;
                    } else {
                        if ((linkedHashMap2 instanceof h42) && !(linkedHashMap2 instanceof k42)) {
                            im4.m5002u(linkedHashMap2, "kotlin.collections.MutableMap");
                            throw null;
                        }
                        linkedHashMap2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                abstractC2691q6.f13866b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m2903f(d50 d50Var, f72 f72Var, u62 u62Var) {
        if (u62Var == u62.ON_DESTROY) {
            d50Var.contextAwareHelper.f11659b = null;
            if (!d50Var.isChangingConfigurations()) {
                d50Var.getViewModelStore().m9907a();
            }
            y40 y40Var = (y40) d50Var.reportFullyDrawnExecutor;
            d50 d50Var2 = y40Var.f19373d;
            d50Var2.getWindow().getDecorView().removeCallbacks(y40Var);
            d50Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(y40Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Bundle m2904g(d50 d50Var) {
        Bundle bundle = new Bundle();
        AbstractC2691q6 abstractC2691q6 = d50Var.activityResultRegistry;
        abstractC2691q6.getClass();
        LinkedHashMap linkedHashMap = abstractC2691q6.f13866b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(abstractC2691q6.f13868d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(abstractC2691q6.f13871g));
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        x40 x40Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((y40) x40Var).m11486a(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(fk2 fk2Var, f72 f72Var) {
        fk2Var.getClass();
        f72Var.getClass();
        pj2 pj2Var = this.menuHostHelper;
        pj2Var.f13492b.add(fk2Var);
        pj2Var.f13491a.run();
        w62 lifecycle = f72Var.getLifecycle();
        HashMap map = pj2Var.f13493c;
        oj2 oj2Var = (oj2) map.remove(fk2Var);
        if (oj2Var != null) {
            oj2Var.f11870a.mo4829b(oj2Var.f11871b);
            oj2Var.f11871b = null;
        }
        map.put(fk2Var, new oj2(lifecycle, new s40(1, pj2Var, fk2Var)));
    }

    @Override // p000.e33
    public final void addOnConfigurationChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onConfigurationChangedListeners.add(n70Var);
    }

    public final void addOnContextAvailableListener(f33 f33Var) {
        f33Var.getClass();
        o80 o80Var = this.contextAwareHelper;
        o80Var.getClass();
        d50 d50Var = o80Var.f11659b;
        if (d50Var != null) {
            f33Var.mo268a(d50Var);
        }
        o80Var.f11658a.add(f33Var);
    }

    @Override // p000.h33
    public final void addOnMultiWindowModeChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onMultiWindowModeChangedListeners.add(n70Var);
    }

    public final void addOnNewIntentListener(n70 n70Var) {
        n70Var.getClass();
        this.onNewIntentListeners.add(n70Var);
    }

    @Override // p000.i33
    public final void addOnPictureInPictureModeChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onPictureInPictureModeChangedListeners.add(n70Var);
    }

    @Override // p000.k33
    public final void addOnTrimMemoryListener(n70 n70Var) {
        n70Var.getClass();
        this.onTrimMemoryListeners.add(n70Var);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    @Override // p000.InterfaceC2731r6
    public final AbstractC2691q6 getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // p000.xf1
    public qd0 getDefaultViewModelCreationExtras() {
        vq2 vq2Var = new vq2(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = vq2Var.f14082a;
        if (application != null) {
            qb4 qb4Var = ls4.f10159d;
            Application application2 = getApplication();
            application2.getClass();
            linkedHashMap.put(qb4Var, application2);
        }
        linkedHashMap.put(gk5.f5978d, this);
        linkedHashMap.put(gk5.f5979e, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(gk5.f5980f, extras);
        }
        return vq2Var;
    }

    public os4 getDefaultViewModelProviderFactory() {
        return (os4) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public k91 getFullyDrawnReporter() {
        return (k91) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        w40 w40Var = (w40) getLastNonConfigurationInstance();
        if (w40Var != null) {
            return w40Var.f18054a;
        }
        return null;
    }

    @Override // p000.c50, p000.f72
    public w62 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // p000.d33
    public final c33 getOnBackPressedDispatcher() {
        return (c33) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // p000.pt3
    public final kt3 getSavedStateRegistry() {
        return this.savedStateRegistryController.f10795b;
    }

    @Override // p000.ts4
    public ss4 getViewModelStore() {
        if (getApplication() == null) {
            C0522cg.m1953m("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this._viewModelStore == null) {
            w40 w40Var = (w40) getLastNonConfigurationInstance();
            if (w40Var != null) {
                this._viewModelStore = w40Var.f18055b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new ss4();
            }
        }
        ss4 ss4Var = this._viewModelStore;
        ss4Var.getClass();
        return ss4Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(C1261R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(C1261R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(C1261R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(C1261R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(C1261R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.activityResultRegistry.m9050a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().m1811c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<n70> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // p000.c50, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.m7559a(bundle);
        o80 o80Var = this.contextAwareHelper;
        o80Var.getClass();
        o80Var.f11659b = this;
        Iterator it = o80Var.f11658a.iterator();
        while (it.hasNext()) {
            ((f33) it.next()).mo268a(this);
        }
        super.onCreate(bundle);
        zn3.Companion.getClass();
        xn3.m11355b(this);
        int i = this.contentLayoutId;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        pj2 pj2Var = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = pj2Var.f13492b.iterator();
        while (it.hasNext()) {
            ((j71) ((fk2) it.next())).f8242a.m9139k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.menuHostHelper.m8908a(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<n70> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new pn2(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<n70> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.f13492b.iterator();
        while (it.hasNext()) {
            ((j71) ((fk2) it.next())).f8242a.m9145q(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<n70> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new nb3(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.menuHostHelper.f13492b.iterator();
        while (it.hasNext()) {
            ((j71) ((fk2) it.next())).f8242a.m9148t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.m9050a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        w40 w40Var;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ss4 ss4Var = this._viewModelStore;
        if (ss4Var == null && (w40Var = (w40) getLastNonConfigurationInstance()) != null) {
            ss4Var = w40Var.f18055b;
        }
        if (ss4Var == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        w40 w40Var2 = new w40();
        w40Var2.f18054a = objOnRetainCustomNonConfigurationInstance;
        w40Var2.f18055b = ss4Var;
        return w40Var2;
    }

    @Override // p000.c50, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof i72) {
            w62 lifecycle = getLifecycle();
            lifecycle.getClass();
            i72 i72Var = (i72) lifecycle;
            i72Var.m4831d("setCurrentState");
            i72Var.m4833f(v62.f17491c);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.m7560b(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<n70> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f11659b;
    }

    public final <I, O> AbstractC1558i6 registerForActivityResult(AbstractC0510c6 abstractC0510c6, AbstractC2691q6 abstractC2691q6, InterfaceC0460b6 interfaceC0460b6) {
        abstractC0510c6.getClass();
        abstractC2691q6.getClass();
        interfaceC0460b6.getClass();
        return abstractC2691q6.m9051c("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, abstractC0510c6, interfaceC0460b6);
    }

    @Override // p000.mj2
    public void removeMenuProvider(fk2 fk2Var) {
        fk2Var.getClass();
        this.menuHostHelper.m8909b(fk2Var);
    }

    @Override // p000.e33
    public final void removeOnConfigurationChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onConfigurationChangedListeners.remove(n70Var);
    }

    public final void removeOnContextAvailableListener(f33 f33Var) {
        f33Var.getClass();
        o80 o80Var = this.contextAwareHelper;
        o80Var.getClass();
        o80Var.f11658a.remove(f33Var);
    }

    @Override // p000.h33
    public final void removeOnMultiWindowModeChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onMultiWindowModeChangedListeners.remove(n70Var);
    }

    public final void removeOnNewIntentListener(n70 n70Var) {
        n70Var.getClass();
        this.onNewIntentListeners.remove(n70Var);
    }

    @Override // p000.i33
    public final void removeOnPictureInPictureModeChangedListener(n70 n70Var) {
        n70Var.getClass();
        this.onPictureInPictureModeChangedListeners.remove(n70Var);
    }

    @Override // p000.k33
    public final void removeOnTrimMemoryListener(n70 n70Var) {
        n70Var.getClass();
        this.onTrimMemoryListeners.remove(n70Var);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (gk5.m4217t()) {
                Trace.beginSection(gk5.m4194H("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().m6701a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        x40 x40Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((y40) x40Var).m11486a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        x40 x40Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((y40) x40Var).m11486a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        x40 x40Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((y40) x40Var).m11486a(decorView);
        super.setContentView(view, layoutParams);
    }

    public final <I, O> AbstractC1558i6 registerForActivityResult(AbstractC0510c6 abstractC0510c6, InterfaceC0460b6 interfaceC0460b6) {
        abstractC0510c6.getClass();
        interfaceC0460b6.getClass();
        return registerForActivityResult(abstractC0510c6, this.activityResultRegistry, interfaceC0460b6);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<n70> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new pn2(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<n70> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new nb3(z));
        }
    }

    @Override // p000.mj2
    public void addMenuProvider(fk2 fk2Var) {
        fk2Var.getClass();
        pj2 pj2Var = this.menuHostHelper;
        pj2Var.f13492b.add(fk2Var);
        pj2Var.f13491a.run();
    }

    public void addMenuProvider(final fk2 fk2Var, f72 f72Var, final v62 v62Var) {
        fk2Var.getClass();
        f72Var.getClass();
        v62Var.getClass();
        final pj2 pj2Var = this.menuHostHelper;
        pj2Var.getClass();
        w62 lifecycle = f72Var.getLifecycle();
        HashMap map = pj2Var.f13493c;
        oj2 oj2Var = (oj2) map.remove(fk2Var);
        if (oj2Var != null) {
            oj2Var.f11870a.mo4829b(oj2Var.f11871b);
            oj2Var.f11871b = null;
        }
        map.put(fk2Var, new oj2(lifecycle, new c72() { // from class: nj2
            @Override // p000.c72
            /* JADX INFO: renamed from: z */
            public final void mo128z(f72 f72Var2, u62 u62Var) {
                u62 u62Var2;
                pj2 pj2Var2 = pj2Var;
                pj2Var2.getClass();
                Runnable runnable = pj2Var2.f13491a;
                CopyOnWriteArrayList copyOnWriteArrayList = pj2Var2.f13492b;
                u62.Companion.getClass();
                v62 v62Var2 = v62Var;
                int iOrdinal = v62Var2.ordinal();
                u62 u62Var3 = null;
                if (iOrdinal == 2) {
                    u62Var2 = u62.ON_CREATE;
                } else if (iOrdinal != 3) {
                    u62Var2 = iOrdinal != 4 ? null : u62.ON_RESUME;
                } else {
                    u62Var2 = u62.ON_START;
                }
                fk2 fk2Var2 = fk2Var;
                if (u62Var == u62Var2) {
                    copyOnWriteArrayList.add(fk2Var2);
                    runnable.run();
                    return;
                }
                u62 u62Var4 = u62.ON_DESTROY;
                if (u62Var == u62Var4) {
                    pj2Var2.m8909b(fk2Var2);
                    return;
                }
                int iOrdinal2 = v62Var2.ordinal();
                if (iOrdinal2 == 2) {
                    u62Var3 = u62Var4;
                } else if (iOrdinal2 == 3) {
                    u62Var3 = u62.ON_STOP;
                } else if (iOrdinal2 == 4) {
                    u62Var3 = u62.ON_PAUSE;
                }
                if (u62Var == u62Var3) {
                    copyOnWriteArrayList.remove(fk2Var2);
                    runnable.run();
                }
            }
        }));
    }
}
