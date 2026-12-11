package p000;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bs4 {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f1720d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public WeakHashMap f1721a;

    /* JADX INFO: renamed from: b */
    public SparseArray f1722b;

    /* JADX INFO: renamed from: c */
    public WeakReference f1723c;

    /* JADX INFO: renamed from: a */
    public final View m1635a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f1721a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewM1635a = m1635a(viewGroup.getChildAt(childCount));
                    if (viewM1635a != null) {
                        return viewM1635a;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(C1261R.id.tag_unhandled_key_listeners);
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                arrayList.get(size).getClass();
                xh2.m11303i();
            }
        }
        return null;
    }
}
