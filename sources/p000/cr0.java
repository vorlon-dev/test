package p000;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cr0 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final TextView f3214k;

    /* JADX INFO: renamed from: l */
    public final yq0 f3215l;

    /* JADX INFO: renamed from: m */
    public boolean f3216m = true;

    public cr0(TextView textView) {
        this.f3214k = textView;
        this.f3215l = new yq0(textView);
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: N */
    public final void mo2763N(boolean z) {
        if (z) {
            m2765i0();
        }
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: Q */
    public final void mo2764Q(boolean z) {
        this.f3216m = z;
        m2765i0();
        TextView textView = this.f3214k;
        textView.setFilters(mo2766v(textView.getFilters()));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m2765i0() {
        TextView textView = this.f3214k;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.f3216m) {
            if (!(transformationMethod instanceof gr0) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new gr0(transformationMethod);
            }
        } else if (transformationMethod instanceof gr0) {
            transformationMethod = ((gr0) transformationMethod).f6090a;
        }
        textView.setTransformationMethod(transformationMethod);
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: v */
    public final InputFilter[] mo2766v(InputFilter[] inputFilterArr) {
        if (!this.f3216m) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof yq0) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            yq0 yq0Var = this.f3215l;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = yq0Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == yq0Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
