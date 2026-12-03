package com.onesignal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class JSONUtils {
    JSONUtils() {
        super();
    }

    static boolean compareJSONArrays(org.json.JSONArray p0, org.json.JSONArray p1) {
        if (p0 == 0) {
            if (p1 == 0) {
                return 1;
            }
        }
        if (p0 != 0) {
            if (p1 == 0) {
            } else {
                int v2 = p0.length();
                int v3 = p1.length();
                if (v2 != v3) {
                    return 0;
                }
                try {
                    int v3 = p0.length();
                    if (0 < v3) {
                        int v4 = p1.length();
                        if (0 < v4) {
                            Object v4 = p0.get(0);
                            Object v4 = JSONUtils.normalizeType(v4);
                            Object v5 = p1.get(0);
                            Object v5 = JSONUtils.normalizeType(v5);
                            boolean v4 = v4.equals(v5);
                        }
                        if (v4 != 0) {
                            // loop back -> :goto_18
                        }
                        // loop back -> :goto_1f
                    }
                    return 0;
                }
                return 1;
                catch (JSONException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        }
    }

    private static Object convertNestedJSONType(Object p0) {
        if ((p0 instanceof JSONObject) != 0) {
            Map p0 = JSONUtils.jsonObjectToMapNonNull(((JSONObject) p0));
            return p0;
        }
        if ((p0 instanceof JSONArray) != 0) {
            List p0 = JSONUtils.jsonArrayToListNonNull(((JSONArray) p0));
        }
        return p0;
    }

    // Signature: (Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    static org.json.JSONObject generateJsonDiff(org.json.JSONObject p0, org.json.JSONObject p1, org.json.JSONObject p2, java.util.Set p3) {
        if (p0 == 0) {
            return 0;
        }
        if (p1 == 0) {
            return p2;
        }
        Iterator v1 = p1.keys();
        if (p2 != 0) {
        } else {
            JSONObject v2 = new JSONObject();
        }
        boolean v3 = v1.hasNext();
        if (v3 != 0) {
            try {
                Object v3 = v1.next();
                Object v4 = p1.get(((String) v3));
                boolean v5 = p0.has(((String) v3));
                if (v5 != 0) {
                    if ((v4 instanceof JSONObject) != 0) {
                        JSONObject v5 = p0.getJSONObject(((String) v3));
                        if (p2 != 0) {
                            boolean v6 = p2.has(((String) v3));
                            if (v6 != 0) {
                                JSONObject v6 = p2.getJSONObject(((String) v3));
                            } else {
                            }
                            JSONObject v4 = JSONUtils.generateJsonDiff(v5, ((JSONObject) v4), 0, p3);
                            String v4 = v4.toString();
                            boolean v5 = v4.equals("{}");
                            if (v5 != 0) { /* -> :cond_14 */ }
                            JSONObject v5 = new JSONObject(v4);
                            v2.put(((String) v3), v5);
                            // loop back -> :goto_14
                            if ((v4 instanceof JSONArray) != 0) {
                                JSONArray v5 = p0.getJSONArray(((String) v3));
                                JSONUtils.handleJsonArray(((String) v3), ((JSONArray) v4), v5, v2);
                                // loop back -> :goto_14
                            }
                            if (p3 != 0) {
                                boolean v5 = p3.contains(((String) v3));
                                if (v5 != 0) {
                                v2.put(((String) v3), ((JSONArray) v4));
                                // loop back -> :goto_14
                                }
                            }
                            Object v5 = p0.get(((String) v3));
                            boolean v6 = ((JSONArray) v4).equals(v5);
                            if (v6 != 0) { /* -> :cond_14 */ }
                            if ((v5 instanceof Number) != 0) {
                                if ((((JSONArray) v4) instanceof Number) != 0) {
                                double v5 = ((Number) v5).doubleValue();
                                double v7 = ((Number) ((JSONArray) v4)).doubleValue();
                                if (Double.compare(v5, v7) == 0) { /* -> :cond_14 */ }
                                v2.put(((String) v3), ((JSONArray) v4));
                                // loop back -> :goto_14
                                }
                            }
                            v2.put(((String) v3), ((JSONArray) v4));
                            // loop back -> :goto_14
                            if ((((JSONArray) v4) instanceof JSONObject) != 0) {
                                String v4 = ((JSONArray) v4).toString();
                                JSONObject v5 = new JSONObject(v4);
                                v2.put(((String) v3), v5);
                                // loop back -> :goto_14
                            }
                            if ((v4 instanceof JSONArray) != 0) {
                                JSONUtils.handleJsonArray(((String) v3), ((JSONArray) v4), 0, v2);
                                // loop back -> :goto_14
                            }
                            v2.put(((String) v3), ((JSONArray) v4));
                        }
                        // loop back -> :goto_14
                        catch (JSONException e) {
                            e.printStackTrace();
                            // loop back -> :goto_14
                            return v2;
                        }
                    }
                }
            }
        }
    }

    static org.json.JSONObject getJSONObjectWithoutBlankValues(com.onesignal.ImmutableJSONObject p0, String p1) {
        boolean v0 = p0.has(p1);
        if (v0 == 0) {
            return 0;
        }
        JSONObject v0 = new JSONObject();
        JSONObject p0 = 0.optJSONObject(p1);
        Iterator p1 = p0.keys();
        catch (JSONException e) {
            boolean v1 = p1.hasNext();
            if (v1 != 0) {
                Object v1 = p1.next();
                try {
                    Object v2 = p0.get(((String) v1));
                    boolean v3 = "".equals(v2);
                    if (v3 != 0) { /* -> :cond_15 */ }
                    v0.put(((String) v1), v2);
                }
                // loop back -> :goto_15
            }
            return v0;
        }
    }

    private static void handleJsonArray(String p0, org.json.JSONArray p1, org.json.JSONArray p2, org.json.JSONObject p3) {
        boolean v1 = p0.endsWith("_a");
        if (v1 == 0) {
            boolean v2 = p0.endsWith("_d");
            if (v2 != 0) {
            } else {
                String v2 = JSONUtils.toStringNE(p1);
                JSONArray v3 = new JSONArray();
                JSONArray v4 = new JSONArray();
                if (p2 == 0) {
                } else {
                    String v5 = JSONUtils.toStringNE(p2);
                }
                int v8 = p1.length();
                if (0 < v8) {
                    Object v8 = p1.get(0);
                    if (p2 != 0) {
                        boolean v9 = v5.contains(((String) v8));
                        if (v9 == 0) {
                            v3.put(((String) v8));
                        }
                        // loop back -> :goto_2a
                        if (p2 != 0) {
                            int p1 = p2.length();
                            if (0 < p1) {
                                String p1 = p2.getString(0);
                                boolean v5 = v2.contains(p1);
                                if (v5 == 0) {
                                v4.put(p1);
                                }
                                // loop back -> :goto_46
                            }
                        }
                        String p1 = v3.toString();
                        boolean p1 = p1.equals("[]");
                        if (p1 == 0) {
                            StringBuilder p1 = new StringBuilder();
                            p1.append(p0);
                            p1.append("_a");
                            String p1 = p1.toString();
                            p3.put(p1, v3);
                        }
                        String p1 = v4.toString();
                        boolean p1 = p1.equals("[]");
                        if (p1 == 0) {
                            StringBuilder p1 = new StringBuilder();
                            p1.append(p0);
                            p1.append("_d");
                            String p0 = p1.toString();
                            p3.put(p0, v4);
                        }
                        return;
                        p3.put(p0, p1);
                    }
                }
            }
        }
    }

    // Signature: (Lorg/json/JSONArray;)Ljava/util/List<Ljava/lang/Object;>;
    static java.util.List jsonArrayToList(org.json.JSONArray p0) {
        if (p0 == 0) {
            return 0;
        }
        List p0 = JSONUtils.jsonArrayToListNonNull(0);
        return p0;
    }

    // Signature: (Lorg/json/JSONArray;)Ljava/util/List<Ljava/lang/Object;>;
    private static java.util.List jsonArrayToListNonNull(org.json.JSONArray p0) {
        ArrayList v0 = new ArrayList();
        int v2 = p0.length();
        if (0 < v2) {
            Object v2 = p0.get(0);
            Object v2 = JSONUtils.convertNestedJSONType(v2);
            v0.add(v2);
            // loop back -> :goto_6
        }
        return v0;
    }

    // Signature: (Lorg/json/JSONObject;)Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;
    static java.util.Map jsonObjectToMap(org.json.JSONObject p0) {
        if (p0 != 0) {
            if (p0 == JSONObject.NULL) {
            } else {
                Map p0 = JSONUtils.jsonObjectToMapNonNull(p0);
                return p0;
            }
        }
        return 0;
    }

    // Signature: (Lorg/json/JSONObject;)Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;
    private static java.util.Map jsonObjectToMapNonNull(org.json.JSONObject p0) {
        HashMap v0 = new HashMap();
        Iterator v1 = p0.keys();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            Object v3 = p0.get(((String) v2));
            Object v3 = JSONUtils.convertNestedJSONType(v3);
            v0.put(((String) v2), v3);
            // loop back -> :goto_9
        }
        return v0;
    }

    public static Object normalizeType(Object p0) {
        Class v0 = p0.getClass();
        boolean v1 = v0.equals(Integer.class);
        if (v1 != 0) {
            int p0 = ((Integer) p0).intValue();
            Long p0 = Long.valueOf(((long) p0), v1);
            return p0;
        }
        boolean v0 = ((long) p0).equals(Float.class);
        if (v0 != 0) {
            float p0 = ((Float) p0).floatValue();
            Double p0 = Double.valueOf(((double) p0), Float.class);
        }
        return p0;
    }

    static String toStringNE(org.json.JSONArray p0) {
        try {
            int v3 = p0.length();
            if (0 < v3) {
                StringBuilder v3 = new StringBuilder();
                v3.append("[");
                v3.append("\"");
                String v4 = p0.getString(0);
                v3.append(v4);
                v3.append("\"");
                String v1 = v3.toString();
            }
            // loop back -> :goto_5
        }
        catch (JSONException e) {
            StringBuilder p0 = new StringBuilder();
            p0.append(v1);
            p0.append("]");
            String p0 = p0.toString();
            return p0;
        }
    }

    static String toUnescapedEUIDString(org.json.JSONObject p0) {
        String v0 = p0.toString();
        boolean p0 = p0.has("external_user_id");
        if (p0 != 0) {
            Pattern p0 = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")");
            Matcher p0 = p0.matcher(v0);
            boolean v1 = p0.find();
            if (v1 != 0) {
                String v1 = p0.group(0);
                if (v1 != 0) {
                    String v0 = v1.replace("\\/", "/");
                    String v0 = Matcher.quoteReplacement(v0);
                    String v0 = p0.replaceAll(v0);
                }
            }
        }
        return v0;
    }

}