package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.zen.music.zenmusic.C1261R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class vo0 extends ListView {

    /* JADX INFO: renamed from: A */
    public RunnableC0022af f17777A;

    /* JADX INFO: renamed from: a */
    public final Rect f17778a;

    /* JADX INFO: renamed from: b */
    public int f17779b;

    /* JADX INFO: renamed from: c */
    public int f17780c;

    /* JADX INFO: renamed from: d */
    public int f17781d;

    /* JADX INFO: renamed from: e */
    public int f17782e;

    /* JADX INFO: renamed from: f */
    public int f17783f;

    /* JADX INFO: renamed from: v */
    public to0 f17784v;

    /* JADX INFO: renamed from: w */
    public boolean f17785w;

    /* JADX INFO: renamed from: x */
    public final boolean f17786x;

    /* JADX INFO: renamed from: y */
    public boolean f17787y;

    /* JADX INFO: renamed from: z */
    public q82 f17788z;

    public vo0(Context context, boolean z) {
        super(context, null, C1261R.attr.dropDownListViewStyle);
        this.f17778a = new Rect();
        this.f17779b = 0;
        this.f17780c = 0;
        this.f17781d = 0;
        this.f17782e = 0;
        this.f17786x = z;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m10697a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    /* JADX INFO: renamed from: b */
    public final boolean m10698b(MotionEvent motionEvent, int i) {
        boolean z;
        boolean zM9892a;
        View childAt;
        View childAt2;
        q82 q82Var;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z || z2) {
                this.f17787y = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f17783f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            q82Var = this.f17788z;
            if (z) {
                if (q82Var == null) {
                    this.f17788z = new q82(this);
                }
                q82 q82Var2 = this.f17788z;
                boolean z3 = q82Var2.f13972E;
                q82Var2.f13972E = true;
                q82Var2.onTouch(this, motionEvent);
            } else if (q82Var != null) {
                if (q82Var.f13972E) {
                    q82Var.m9164d();
                }
                q82Var.f13972E = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
            z2 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.f17787y = true;
                qo0.m9308a(this, f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.f17783f;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f17783f = iPointToPosition;
                qo0.m9308a(childAt3, f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f17778a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f17779b;
                rect.top -= this.f17780c;
                rect.right += this.f17781d;
                rect.bottom += this.f17782e;
                if (Build.VERSION.SDK_INT >= 33) {
                    zM9892a = so0.m9892a(this);
                } else {
                    Field field = uo0.f17101a;
                    if (field != null) {
                        try {
                            zM9892a = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            zM9892a = false;
                        }
                    } else {
                        zM9892a = false;
                    }
                }
                if (childAt3.isEnabled() != zM9892a) {
                    boolean z5 = !zM9892a;
                    if (Build.VERSION.SDK_INT >= 33) {
                        so0.m9893b(this, z5);
                    } else {
                        Field field2 = uo0.f17101a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z5));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f, f2);
                }
                to0 to0Var = this.f17784v;
                if (to0Var != null) {
                    to0Var.f16306b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z2 = false;
                z = true;
            }
        }
        if (z) {
            this.f17787y = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f17783f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f17787y = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f17783f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        q82Var = this.f17788z;
        if (z) {
            if (q82Var == null) {
                this.f17788z = new q82(this);
            }
            q82 q82Var3 = this.f17788z;
            boolean z6 = q82Var3.f13972E;
            q82Var3.f13972E = true;
            q82Var3.onTouch(this, motionEvent);
        } else if (q82Var != null) {
            if (q82Var.f13972E) {
                q82Var.m9164d();
            }
            q82Var.f13972E = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f17778a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f17777A != null) {
            return;
        }
        super.drawableStateChanged();
        to0 to0Var = this.f17784v;
        if (to0Var != null) {
            to0Var.f16306b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f17787y && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f17786x || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f17786x || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f17786x || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f17786x && this.f17785w) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f17777A = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f17777A == null) {
            RunnableC0022af runnableC0022af = new RunnableC0022af(this, 6);
            this.f17777A = runnableC0022af;
            post(runnableC0022af);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i < 30 || !ro0.f14920d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        ro0.f14917a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        ro0.f14918b.invoke(this, Integer.valueOf(iPointToPosition));
                        ro0.f14919c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f17787y && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f17783f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0022af runnableC0022af = this.f17777A;
        if (runnableC0022af != null) {
            vo0 vo0Var = (vo0) runnableC0022af.f242b;
            vo0Var.f17777A = null;
            vo0Var.removeCallbacks(runnableC0022af);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f17785w = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        to0 to0Var = null;
        if (drawable != null) {
            to0 to0Var2 = new to0();
            Drawable drawable2 = to0Var2.f16305a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            to0Var2.f16305a = drawable;
            drawable.setCallback(to0Var2);
            to0Var2.f16306b = true;
            to0Var = to0Var2;
        }
        this.f17784v = to0Var;
        super.setSelector(to0Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f17779b = rect.left;
        this.f17780c = rect.top;
        this.f17781d = rect.right;
        this.f17782e = rect.bottom;
    }
}
