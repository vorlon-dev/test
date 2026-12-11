package p000;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ew */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1404ew extends Property {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4620a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1404ew(int i, Class cls, String str) {
        super(cls, str);
        this.f4620a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f4620a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(bt4.f1727a.mo3448T((View) obj));
            default:
                WeakHashMap weakHashMap = cs4.f3237a;
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f4620a) {
            case 0:
                C1547hw c1547hw = (C1547hw) obj;
                PointF pointF = (PointF) obj2;
                c1547hw.getClass();
                c1547hw.f6818a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c1547hw.f6819b = iRound;
                int i = c1547hw.f6823f + 1;
                c1547hw.f6823f = i;
                if (i == c1547hw.f6824g) {
                    bt4.m1639a(c1547hw.f6822e, c1547hw.f6818a, iRound, c1547hw.f6820c, c1547hw.f6821d);
                    c1547hw.f6823f = 0;
                    c1547hw.f6824g = 0;
                }
                break;
            case 1:
                C1547hw c1547hw2 = (C1547hw) obj;
                PointF pointF2 = (PointF) obj2;
                c1547hw2.getClass();
                c1547hw2.f6820c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c1547hw2.f6821d = iRound2;
                int i2 = c1547hw2.f6824g + 1;
                c1547hw2.f6824g = i2;
                if (c1547hw2.f6823f == i2) {
                    bt4.m1639a(c1547hw2.f6822e, c1547hw2.f6818a, c1547hw2.f6819b, c1547hw2.f6820c, iRound2);
                    c1547hw2.f6823f = 0;
                    c1547hw2.f6824g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                bt4.m1639a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                bt4.m1639a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                bt4.m1639a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                float fFloatValue = ((Float) obj2).floatValue();
                bt4.f1727a.mo3449U((View) obj, fFloatValue);
                break;
            default:
                WeakHashMap weakHashMap = cs4.f3237a;
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
