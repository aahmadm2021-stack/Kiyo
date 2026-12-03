package com.onesignal;

import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
class OSFocusTimeProcessorFactory {
    private final java.util.HashMap focusTimeProcessors;

    public OSFocusTimeProcessorFactory() {
        super();
        HashMap v0 = new HashMap();
        this.focusTimeProcessors = v0;
        String v1 = FocusTimeController$FocusTimeProcessorUnattributed.class.getName();
        FocusTimeController$FocusTimeProcessorUnattributed v2 = new FocusTimeController$FocusTimeProcessorUnattributed();
        v0.put(v1, v2);
        String v1 = FocusTimeController$FocusTimeProcessorAttributed.class.getName();
        FocusTimeController$FocusTimeProcessorAttributed v2 = new FocusTimeController$FocusTimeProcessorAttributed();
        v0.put(v1, v2);
    }

    private com.onesignal.FocusTimeController$FocusTimeProcessorBase getAttributedProcessor() {
        String v1 = FocusTimeController$FocusTimeProcessorAttributed.class.getName();
        Object v0 = this.focusTimeProcessors.get(v1);
        return ((FocusTimeController$FocusTimeProcessorBase) v0);
    }

    private com.onesignal.FocusTimeController$FocusTimeProcessorBase getUnattributedProcessor() {
        String v1 = FocusTimeController$FocusTimeProcessorUnattributed.class.getName();
        Object v0 = this.focusTimeProcessors.get(v1);
        return ((FocusTimeController$FocusTimeProcessorBase) v0);
    }

    com.onesignal.FocusTimeController$FocusTimeProcessorBase getTimeProcessorSaved() {
        FocusTimeController$FocusTimeProcessorBase v0 = this.getAttributedProcessor();
        List v1 = v0.getInfluences();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            OSInfluenceType v2 = ((OSInfluence) v2).getInfluenceType();
            boolean v2 = v2.isAttributed();
            if (v2 == 0) { /* -> :cond_c */ }
            return v0;
        }
        FocusTimeController$FocusTimeProcessorBase v0 = this.getUnattributedProcessor();
        return v0;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Lcom/onesignal/FocusTimeController$FocusTimeProcessorBase;
    com.onesignal.FocusTimeController$FocusTimeProcessorBase getTimeProcessorWithInfluences(java.util.List p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            OSInfluenceType v0 = ((OSInfluence) v0).getInfluenceType();
            boolean v0 = v0.isAttributed();
            if (v0 == 0) { /* -> :cond_4 */ }
        } else {
        }
        if (0 != 0) {
            FocusTimeController$FocusTimeProcessorBase p0 = this.getAttributedProcessor();
        } else {
            FocusTimeController$FocusTimeProcessorBase p0 = this.getUnattributedProcessor();
        }
        return p0;
    }

}