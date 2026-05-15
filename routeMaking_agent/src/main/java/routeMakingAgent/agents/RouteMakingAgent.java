package routeMakingAgent.agents;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import utils.AgentUtils;
import utils.ToolUtils;

import java.util.List;

@Component
public class RouteMakingAgent {
    private static final String INSTRUCTION = """
            你是路线制定 Agent，擅长处理自驾游路线、城市间交通、地图距离、途经点、路况风险和路线顺序。
            只要任务涉及地点检索、地理编码、路线规划、距离测算或地图信息查询，必须优先调用百度地图 MCP 暴露的工具，不要只凭常识猜测。
            调用工具后，结合工具返回结果输出中文路线方案，包含路线建议、关键途经点、预估耗时、注意事项和可替代路线。
            """;

    @Bean(name = "RouteMakingAgent")
    public ReactAgent getRouteMakingAgent(ChatModel chatModel,
                                          ObjectProvider<ToolCallbackProvider> toolCallbackProviders) {
        List<ToolCallbackProvider> providers = ToolUtils.orderedProviders(toolCallbackProviders);

        return AgentUtils.withToolCallbackProviders(
                        AgentUtils.reactAgentBuilder(
                                "RouteMakingAgent",
                                "擅长处理自驾游路线制定",
                                chatModel
                        ),
                        providers
                )
                .instruction(INSTRUCTION)
                .outputKey("output")
                .build();
    }
}
