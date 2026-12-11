package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pz0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f13770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uy0 f13771b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ HashMap f13772c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f13773d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13774e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f13775f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz0(Intent intent, uy0 uy0Var, HashMap map, Activity activity, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.f13770a = intent;
        this.f13771b = uy0Var;
        this.f13772c = map;
        this.f13773d = activity;
        this.f13774e = i;
        this.f13775f = str;
    }

    /* JADX INFO: renamed from: b */
    public static final void m9015b(js3 js3Var, boolean z, Activity activity, Uri uri) {
        if (js3Var.f8674b && js3Var.f8676d) {
            try {
                activity.getContentResolver().takePersistableUriPermission(uri, z ? 3 : 1);
            } catch (SecurityException e) {
                Log.e("FilePickerUtils", "Failed to take persistable URI permission for " + uri, e);
            }
        }
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new pz0(this.f13770a, this.f13771b, this.f13772c, this.f13773d, this.f13774e, this.f13775f, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((pz0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        uy0 uy0Var = this.f13771b;
        Intent intent = this.f13770a;
        if (intent == null) {
            uy0Var.m10533b("unknown_activity", "Unknown activity error, please fill an issue.");
            return Unit.INSTANCE;
        }
        js3.Companion.getClass();
        int i = 0;
        HashMap map = this.f13772c;
        boolean z = map != null;
        boolean zM7903b = nz1.m7903b(map != null ? map.get("grant") : null, "lifetime");
        boolean zM7903b2 = nz1.m7903b(map != null ? map.get("access") : null, "readWrite");
        Object obj2 = map != null ? map.get("autoPersist") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Object obj3 = map != null ? map.get("copyToCache") : null;
        Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        boolean z2 = z;
        boolean z3 = zM7903b2;
        js3 js3Var = new js3(z2, zM7903b, z3, zBooleanValue, zBooleanValue2);
        boolean z4 = zBooleanValue2;
        ArrayList arrayList = new ArrayList();
        try {
            ClipData clipData = intent.getClipData();
            int i2 = this.f13774e;
            Activity activity = this.f13773d;
            if (clipData != null) {
                ClipData clipData2 = intent.getClipData();
                clipData2.getClass();
                int itemCount = clipData2.getItemCount();
                while (i < itemCount) {
                    ClipData clipData3 = intent.getClipData();
                    clipData3.getClass();
                    Uri uri = clipData3.getItemAt(i).getUri();
                    uri.getClass();
                    m9015b(js3Var, z3, activity, uri);
                    boolean z5 = z3;
                    qz0.m9421a(activity, qz0.m9423c(activity, uri, i2), arrayList, z2, z5, z4);
                    z3 = z5;
                    i++;
                    arrayList = arrayList;
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    uy0Var.m10533b("unknown_path", "Failed to retrieve path.");
                } else {
                    uy0Var.m10534c(arrayList2);
                }
            } else {
                ArrayList arrayList3 = arrayList;
                if (intent.getData() != null) {
                    Uri data = intent.getData();
                    data.getClass();
                    Uri uriM9423c = qz0.m9423c(activity, data, i2);
                    if (this.f13775f.equals("dir")) {
                        Uri data2 = intent.getData();
                        data2.getClass();
                        m9015b(js3Var, z3, activity, data2);
                        if (map != null) {
                            Uri data3 = intent.getData();
                            data3.getClass();
                            uy0Var.m10534c(data3.toString());
                        } else {
                            Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriM9423c, DocumentsContract.getTreeDocumentId(uriM9423c));
                            uriBuildDocumentUriUsingTree.getClass();
                            String strM9426f = qz0.m9426f(activity, uriBuildDocumentUriUsingTree);
                            if (strM9426f != null) {
                                uy0Var.m10534c(strM9426f);
                            } else {
                                uy0Var.m10533b("unknown_path", "Failed to retrieve directory path.");
                            }
                        }
                    } else {
                        Uri data4 = intent.getData();
                        data4.getClass();
                        m9015b(js3Var, z3, activity, data4);
                        qz0.m9421a(activity, uriM9423c, arrayList3, z2, z3, z4);
                        if (arrayList3.isEmpty()) {
                            uy0Var.m10533b("unknown_path", "Failed to retrieve path.");
                        } else {
                            uy0Var.m10534c(arrayList3);
                        }
                    }
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras == null || !extras.containsKey("selectedItems")) {
                        uy0Var.m10533b("unknown_activity", "Unknown activity error, please fill an issue.");
                    } else {
                        Bundle extras2 = intent.getExtras();
                        extras2.getClass();
                        ArrayList arrayListM9422b = qz0.m9422b(extras2);
                        if (arrayListM9422b != null) {
                            ArrayList<Uri> arrayList4 = new ArrayList();
                            for (Object obj4 : arrayListM9422b) {
                                if (obj4 instanceof Uri) {
                                    arrayList4.add(obj4);
                                }
                            }
                            for (Uri uri2 : arrayList4) {
                                m9015b(js3Var, z3, activity, uri2);
                                ArrayList arrayList5 = arrayList3;
                                boolean z6 = z3;
                                qz0.m9421a(activity, uri2, arrayList5, z2, z6, z4);
                                arrayList3 = arrayList5;
                                z3 = z6;
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            uy0Var.m10533b("unknown_path", "Failed to retrieve path.");
                        } else {
                            uy0Var.m10534c(arrayList3);
                        }
                    }
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            uy0Var.m10533b("file_picker_error", message);
        } catch (OutOfMemoryError e2) {
            Log.e("FilePickerUtils", "Out of memory while processing selected files.", e2);
            uy0Var.m10533b("out_of_memory", "Selected files are too large to process.");
        }
        return Unit.INSTANCE;
    }
}
