package utils;

import com.alibaba.cloud.ai.graph.agent.Builder;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;

import java.util.Collection;

public final class AgentUtils {
    private AgentUtils() {
    }

    /**
     * 创建agent模板
     * @param name
     * @param description
     * @param chatModel
     * @return
     */
    public static Builder reactAgentBuilder(String name, String description, ChatModel chatModel) {
        return ReactAgent.builder()
                .name(name)
                .description(description)
                .model(chatModel)
                .enableLogging(true);
    }

    public static Builder withToolCallbackProviders(Builder builder,
                                                    Collection<ToolCallbackProvider> providers) {
        if (providers == null || providers.isEmpty()) {
            return builder;
        }
        return builder.toolCallbackProviders(providers.toArray(ToolCallbackProvider[]::new));
    }

    /**
     * 返回agent的响应值
     * @param agent
     * @param prompt
     * @return
     */
    public static String callText(ReactAgent agent, String prompt) {
        try {
            AssistantMessage response = agent.call(prompt);
            return response.getText();
        }
        catch (Exception ex) {
            throw new IllegalStateException("Agent execution failed: " + agent.name(), ex);
        }
    }
}
