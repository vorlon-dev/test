package p000;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.zen.music.zenmusic.C1261R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: u2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2858u2 {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f16676c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f16677a;

    /* JADX INFO: renamed from: b */
    public final C2819t2 f16678b;

    public C2858u2(View.AccessibilityDelegate accessibilityDelegate) {
        this.f16677a = accessibilityDelegate;
        this.f16678b = new C2819t2(this);
    }

    /* JADX INFO: renamed from: a */
    public void mo10241a(View view, AccessibilityEvent accessibilityEvent) {
        this.f16677a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public void mo10242b(View view, C0457b3 c0457b3) {
        this.f16677a.onInitializeAccessibilityNodeInfo(view, c0457b3.f1274a);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo10243c(View view, int i, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(C1261R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i2 = 0; i2 < list.size() && ((C2900v2) list.get(i2)).m10554a() != i; i2++) {
        }
        boolean zPerformAccessibilityAction = this.f16677a.performAccessibilityAction(view, i, bundle);
        if (zPerformAccessibilityAction || i != C1261R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(C1261R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i4 = 0; clickableSpanArr != null && i4 < clickableSpanArr.length; i4++) {
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }

    public C2858u2() {
        this(f16676c);
    }
}
