package org.bson.json;

import androidx.appcompat.app.o;
import java.lang.reflect.Constructor;

// Source file: SourceFile
abstract class b {
    static {
        try {
            b.b("org.bson.json.DateTimeFormatter$Java8DateTimeFormatter");
        }
        catch (LinkageError e) {
            b.b("org.bson.json.DateTimeFormatter$JaxbDateTimeFormatter");
        }
    }

    static String a(long p0) {
        throw 0;
    }

    private static org.bson.json.b$a b(String p0) {
        try {
            Class p0 = Class.forName(p0);
            Constructor p0 = p0.getDeclaredConstructor(new Class[][0]);
            Object p0 = p0.newInstance(new Object[][0]);
            o.a(p0);
        }
        return 0;
        catch (InvocationTargetException e) {
            ExceptionInInitializerError v0 = new ExceptionInInitializerError(e);
            throw v0;
            catch (NoSuchMethodException e) {
                ExceptionInInitializerError v0 = new ExceptionInInitializerError(e);
                throw v0;
                catch (IllegalAccessException e) {
                    ExceptionInInitializerError v0 = new ExceptionInInitializerError(e);
                    throw v0;
                    catch (InstantiationException e) {
                        ExceptionInInitializerError v0 = new ExceptionInInitializerError(e);
                        throw v0;
                        catch (ClassNotFoundException e) {
                            ExceptionInInitializerError v0 = new ExceptionInInitializerError(e);
                            throw v0;
                        }
                    }
                }
            }
        }
    }

    static long c(String p0) {
        throw 0;
    }

    // === Inner / Anonymous Class: b$a ===
    // Source file: SourceFile
    abstract interface b$a {
    }
}
