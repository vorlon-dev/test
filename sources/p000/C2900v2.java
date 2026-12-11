package p000;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.firebase.firestore.FirebaseFirestoreSettings;

/* JADX INFO: renamed from: v2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2900v2 {

    /* JADX INFO: renamed from: d */
    public static final C2900v2 f17421d;

    /* JADX INFO: renamed from: e */
    public static final C2900v2 f17422e;

    /* JADX INFO: renamed from: f */
    public static final C2900v2 f17423f;

    /* JADX INFO: renamed from: g */
    public static final C2900v2 f17424g;

    /* JADX INFO: renamed from: a */
    public final Object f17425a;

    /* JADX INFO: renamed from: b */
    public final int f17426b;

    /* JADX INFO: renamed from: c */
    public final Class f17427c;

    static {
        new C2900v2(1);
        new C2900v2(2);
        new C2900v2(4);
        new C2900v2(8);
        new C2900v2(16);
        new C2900v2(32);
        new C2900v2(64);
        new C2900v2(128);
        new C2900v2(256, AbstractC0504c3.class);
        new C2900v2(512, AbstractC0504c3.class);
        new C2900v2(1024, AbstractC1298d3.class);
        new C2900v2(2048, AbstractC1298d3.class);
        f17421d = new C2900v2(4096);
        f17422e = new C2900v2(8192);
        new C2900v2(16384);
        new C2900v2(32768);
        new C2900v2(65536);
        new C2900v2(131072, AbstractC1506h3.class);
        new C2900v2(FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
        new C2900v2(524288);
        new C2900v2(1048576);
        new C2900v2(2097152, AbstractC1555i3.class);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AbstractC1413f3.class);
        f17423f = new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f17424g = new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo.AccessibilityAction accessibilityActionM127a = null;
        new C2900v2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new C2900v2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new C2900v2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new C2900v2(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new C2900v2(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AbstractC1464g3.class);
        new C2900v2(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, AbstractC1342e3.class);
        new C2900v2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new C2900v2(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new C2900v2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new C2900v2(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new C2900v2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new C2900v2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new C2900v2(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new C2900v2(i >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new C2900v2(i >= 34 ? AbstractC3025y2.m11458a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        int i2 = AbstractC1285ct.f3254a;
        if (i >= 36 && AbstractC0492bt.m1636a() >= 3600001) {
            accessibilityActionM127a = AbstractC0005a3.m127a();
        }
        new C2900v2(accessibilityActionM127a, R.id.ALT, null, null, null);
    }

    public C2900v2(Object obj, int i, String str, t93 t93Var, Class cls) {
        this.f17426b = i;
        if (obj == null) {
            this.f17425a = new AccessibilityNodeInfo.AccessibilityAction(i, str);
        } else {
            this.f17425a = obj;
        }
        this.f17427c = cls;
    }

    /* JADX INFO: renamed from: a */
    public final int m10554a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f17425a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2900v2)) {
            return false;
        }
        Object obj2 = ((C2900v2) obj).f17425a;
        Object obj3 = this.f17425a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f17425a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM1317b = C0457b3.m1317b(this.f17426b);
        if (strM1317b.equals("ACTION_UNKNOWN")) {
            Object obj = this.f17425a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM1317b = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM1317b);
        return sb.toString();
    }

    public C2900v2(int i, Class cls) {
        this(null, i, null, null, cls);
    }

    public C2900v2(int i) {
        this(null, i, null, null, null);
    }
}
