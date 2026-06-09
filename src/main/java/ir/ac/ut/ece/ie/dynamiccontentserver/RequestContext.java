package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.Map;

public class RequestContext {

    private static final ThreadLocal<Map<String,String[]>> parameters = new ThreadLocal<>();

    public static void setParameters(Map<String,String[]> params) {
        parameters.set(params);
    }

    public static Map<String,String[]> getParameters() {
        return parameters.get();
    }

    public static void clear() {
        parameters.remove();
    }
}
