package managerAgent.tool;

import com.alibaba.cloud.ai.graph.OverAllState;
import com.alibaba.cloud.ai.graph.agent.a2a.A2aRemoteAgent;
import com.alibaba.cloud.ai.graph.agent.a2a.AgentCardProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class RemoteAgentTool {
    private final AgentCardProvider agentCardProvider;
    public RemoteAgentTool(
            @Qualifier("nacosAgentCardProvider") AgentCardProvider agentCardProvider
    ) {
        this.agentCardProvider = agentCardProvider;
    }

    @Tool(description = "从 Nacos 注册中心发现并调用路线制定智能体，适合处理自驾路线、交通路径、地图距离、路线安排等任务")
    public String callRouteMakingAgent(@ToolParam(description = "需要路线制定智能体处理的具体子任务") String task) {
        return callRemoteAgent(
                "RouteMakingAgent",
                "擅长处理自驾游路线制定、地图距离和交通路径的远程 Agent",
                task
        );
    }

    @Tool(description = "从 Nacos 注册中心发现并调用行程规划智能体，适合处理景点、餐饮、住宿、预算和每日行程安排")
    public String callTripPlannerAgent(@ToolParam(description = "需要行程规划智能体处理的具体子任务") String task) {
        return callRemoteAgent(
                "TripPlannerAgent",
                "擅长处理景点行程规划、住宿餐饮和预算建议的远程 Agent",
                task
        );
    }

    private String callRemoteAgent(String name, String description, String task) {
        try {
            log.info("Calling remote agent {} with task: {}", name, task);
            A2aRemoteAgent remoteAgent = A2aRemoteAgent.builder()
                    .name(name)
                    .description(description)
                    .agentCardProvider(agentCardProvider)
                    .outputKey("output")
                    .build();

            Optional<OverAllState> result = remoteAgent.invoke(task);
            return result
                    .flatMap(state -> state.value("output"))
                    .map(Object::toString)
                    .orElse("远程 Agent 未返回有效结果: " + name);
        }
        catch (Exception ex) {
            log.error("Failed to call remote agent {}", name, ex);
            return "调用远程 Agent 失败: " + name + "，原因: " + ex.getMessage();
        }
    }
}
