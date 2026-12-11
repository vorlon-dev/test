package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f71 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final q71 f4865a;

    public f71(q71 q71Var) {
        this.f4865a = q71Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        y71 y71VarM9135g;
        boolean zEquals = b71.class.getName().equals(str);
        q71 q71Var = this.f4865a;
        if (zEquals) {
            return new b71(context, attributeSet, q71Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, Constants.CLASS);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ck3.f2321a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = t61.class.isAssignableFrom(k71.m6693a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    t61 t61VarM9106B = resourceId != -1 ? q71Var.m9106B(resourceId) : null;
                    if (t61VarM9106B == null && string != null) {
                        t61VarM9106B = q71Var.m9107C(string);
                    }
                    if (t61VarM9106B == null && id != -1) {
                        t61VarM9106B = q71Var.m9106B(id);
                    }
                    if (t61VarM9106B == null) {
                        k71 k71VarM9110G = q71Var.m9110G();
                        context.getClassLoader();
                        t61VarM9106B = t61.instantiate(k71VarM9110G.f8990a.f13949v.f3494b, attributeValue, null);
                        t61VarM9106B.mFromLayout = true;
                        t61VarM9106B.mFragmentId = resourceId != 0 ? resourceId : id;
                        t61VarM9106B.mContainerId = id;
                        t61VarM9106B.mTag = string;
                        t61VarM9106B.mInLayout = true;
                        t61VarM9106B.mFragmentManager = q71Var;
                        d71 d71Var = q71Var.f13949v;
                        t61VarM9106B.mHost = d71Var;
                        t61VarM9106B.onInflate((Context) d71Var.f3494b, attributeSet, t61VarM9106B.mSavedFragmentState);
                        y71VarM9135g = q71Var.m9127a(t61VarM9106B);
                        if (q71.m9101J(2)) {
                            Log.v("FragmentManager", "Fragment " + t61VarM9106B + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (t61VarM9106B.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        t61VarM9106B.mInLayout = true;
                        t61VarM9106B.mFragmentManager = q71Var;
                        d71 d71Var2 = q71Var.f13949v;
                        t61VarM9106B.mHost = d71Var2;
                        t61VarM9106B.onInflate((Context) d71Var2.f3494b, attributeSet, t61VarM9106B.mSavedFragmentState);
                        y71VarM9135g = q71Var.m9135g(t61VarM9106B);
                        if (q71.m9101J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + t61VarM9106B + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    a81 a81Var = b81.f1376a;
                    b81.m1344b(new w71(t61VarM9106B, "Attempting to use <fragment> tag to add fragment " + t61VarM9106B + " to container " + viewGroup));
                    b81.m1343a(t61VarM9106B).getClass();
                    t61VarM9106B.mContainer = viewGroup;
                    y71VarM9135g.m11518k();
                    y71VarM9135g.m11517j();
                    View view2 = t61VarM9106B.mView;
                    if (view2 == null) {
                        C0522cg.m1953m(n32.m7633i("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (t61VarM9106B.mView.getTag() == null) {
                        t61VarM9106B.mView.setTag(string);
                    }
                    t61VarM9106B.mView.addOnAttachStateChangeListener(new e71(this, y71VarM9135g));
                    return t61VarM9106B.mView;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
