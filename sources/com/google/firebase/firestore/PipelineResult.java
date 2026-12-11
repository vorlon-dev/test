package com.google.firebase.firestore;

import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.SnapshotVersion;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.Iterator;
import java.util.Map;
import p000.gf4;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class PipelineResult {
    private final gf4 createTime;
    private final Map<String, Value> fields;
    private final DocumentReference ref;
    private final gf4 updateTime;
    private final UserDataWriter userDataWriter;

    public PipelineResult(Document document, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior, FirebaseFirestore firebaseFirestore) {
        document.getClass();
        serverTimestampBehavior.getClass();
        firebaseFirestore.getClass();
        UserDataWriter userDataWriter = new UserDataWriter(firebaseFirestore, serverTimestampBehavior);
        DocumentReference documentReference = new DocumentReference(document.getKey(), firebaseFirestore);
        Map<String, Value> fieldsMap = document.getData().getFieldsMap();
        fieldsMap.getClass();
        SnapshotVersion createTime = document.getCreateTime();
        this(userDataWriter, documentReference, fieldsMap, createTime != null ? createTime.getTimestamp() : null, document.getVersion().getTimestamp());
    }

    private final Value extractNestedValue(FieldPath fieldPath) {
        Iterator<String> it = fieldPath.getInternalPath().iterator();
        it.getClass();
        if (!it.hasNext()) {
            return Values.encodeValue(this.fields);
        }
        String next = it.next();
        if (!this.fields.containsKey(next)) {
            return null;
        }
        Value fieldsOrDefault = this.fields.get(next);
        while (it.hasNext()) {
            String next2 = it.next();
            if (fieldsOrDefault == null || !fieldsOrDefault.hasMapValue()) {
                return null;
            }
            fieldsOrDefault = fieldsOrDefault.getMapValue().getFieldsOrDefault(next2, null);
        }
        return fieldsOrDefault;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!PipelineResult.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        PipelineResult pipelineResult = (PipelineResult) obj;
        return nz1.m7903b(this.ref, pipelineResult.ref) && nz1.m7903b(this.fields, pipelineResult.fields);
    }

    public final Object get(String str) {
        str.getClass();
        FieldPath fieldPathFromDotSeparatedPath = FieldPath.fromDotSeparatedPath(str);
        fieldPathFromDotSeparatedPath.getClass();
        return get(fieldPathFromDotSeparatedPath);
    }

    public final gf4 getCreateTime() {
        return this.createTime;
    }

    public final Map<String, Object> getData() {
        Map<String, Object> mapConvertObject = this.userDataWriter.convertObject(this.fields);
        mapConvertObject.getClass();
        return mapConvertObject;
    }

    public final String getId() {
        DocumentReference documentReference = this.ref;
        if (documentReference != null) {
            return documentReference.getId();
        }
        return null;
    }

    public final DocumentReference getRef() {
        return this.ref;
    }

    public final gf4 getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        DocumentReference documentReference = this.ref;
        return this.fields.hashCode() + ((documentReference != null ? documentReference.hashCode() : 0) * 31);
    }

    public String toString() {
        return "PipelineResult{ref=" + this.ref + ", updateTime=" + this.updateTime + "}, data=" + getData();
    }

    public final Object get(FieldPath fieldPath) {
        fieldPath.getClass();
        return this.userDataWriter.convertValue(extractNestedValue(fieldPath));
    }

    public PipelineResult(UserDataWriter userDataWriter, DocumentReference documentReference, Map<String, Value> map, gf4 gf4Var, gf4 gf4Var2) {
        userDataWriter.getClass();
        map.getClass();
        this.userDataWriter = userDataWriter;
        this.fields = map;
        this.createTime = gf4Var;
        this.updateTime = gf4Var2;
        this.ref = documentReference;
    }
}
