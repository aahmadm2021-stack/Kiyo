package com.linkv.player.annotations;

import dalvik.annotation.AnnotationDefault;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

// Source file: SourceFile
@AnnotationDefault([object Object])
@Retention("RetentionPolicy.CLASS")
@Target({"ElementType.METHOD"})
public abstract interface CalledByNative extends java.lang.annotation.Annotation {
    public abstract String value();

}