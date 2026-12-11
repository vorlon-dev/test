package p000;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.widget.TextView;

/* JADX INFO: renamed from: mb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2515mb {
    /* JADX INFO: renamed from: a */
    public static boolean m7435a(DragEvent dragEvent, TextView textView, Activity activity) {
        w70 v70Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                v70Var = new v70(clipData, 3);
            } else {
                x70 x70Var = new x70();
                x70Var.f18757b = clipData;
                x70Var.f18758c = 3;
                v70Var = x70Var;
            }
            cs4.m2774g(textView, v70Var.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }
}
