package p000;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wq0 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final TextView f18504a;

    /* JADX INFO: renamed from: b */
    public final sn5 f18505b;

    public wq0(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        sn5 sn5Var = new sn5(14);
        super(inputConnection, false);
        this.f18504a = textView;
        this.f18505b = sn5Var;
        if (qq0.f14319k != null) {
            qq0 qq0VarM9316a = qq0.m9316a();
            if (qq0VarM9316a.m9317b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C1560i8 c1560i8 = qq0VarM9316a.f14324e;
            c1560i8.getClass();
            Bundle bundle = editorInfo.extras;
            jl2 jl2Var = (jl2) ((lb4) c1560i8.f7037c).f9770b;
            int iM9836a = jl2Var.m9836a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM9836a != 0 ? ((ByteBuffer) jl2Var.f15436d).getInt(iM9836a + jl2Var.f15433a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f18504a.getEditableText();
        this.f18505b.getClass();
        return sn5.m9886n(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f18504a.getEditableText();
        this.f18505b.getClass();
        return sn5.m9886n(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
