package utils;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.ObjectProvider;

import java.util.List;

public final class ToolUtils {
    private ToolUtils() {
    }

    public static List<ToolCallbackProvider> orderedProviders(ObjectProvider<ToolCallbackProvider> providers) {
        return providers == null ? List.of() : providers.orderedStream().toList();
    }
}
